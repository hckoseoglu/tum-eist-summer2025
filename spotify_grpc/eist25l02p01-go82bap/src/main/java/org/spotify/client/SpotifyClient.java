package org.spotify.client;

import org.spotify.grpc.Album;
import org.spotify.grpc.Albums;
import org.spotify.grpc.EntitiesRequest;
import org.spotify.grpc.Track;
import org.spotify.grpc.Tracks;

import io.grpc.Channel;

public class SpotifyClient {

    @SuppressWarnings("unused")
    private final SpotifyConnection spotifyConnection;

    @SuppressWarnings("unused")
    public SpotifyClient(Channel channel) {
        this.spotifyConnection = new SpotifyConnection(channel);
    }

    public SpotifyClient() throws SpotifyClientException {
        this.spotifyConnection = new SpotifyConnection();
    }

    public String displayPlaylist(int[] playlist) throws SpotifyClientException {

        EntitiesRequest.Builder requestBuilder = EntitiesRequest.newBuilder();
        for (int id : playlist) {
            requestBuilder.addId(id);
        }
        EntitiesRequest request = requestBuilder.build();
        Album.Builder builder = Album.newBuilder();


        Tracks tracks = spotifyConnection.getStub().getTrackMetadata(request);

        // Check if the response is null or empty and playlist is not empty
        if (tracks == null || tracks.getTrackCount() != playlist.length) {
            throw new SpotifyClientException("Failed to get track metadata");
        }

        // Iterate over the tracks and build a formatted string representation
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < tracks.getTrackCount(); i++) {
            Track track = tracks.getTrack(i);
            // Calculate minutes and seconds from total duration in seconds
            int totalSeconds = track.getDuration();
            int minutes = totalSeconds / 60;
            int seconds = totalSeconds % 60;

            // Format as required: n. Track Name - Artist (Duration)
            // With padding for seconds less than 10
            String formattedDuration = String.format("%d:%02d", minutes, seconds);

            result.append(String.format("%d. %s - %s (%s)\n",
                    i + 1,
                    track.getName(),
                    track.getArtist(),
                    formattedDuration));
        }
        return result.toString();

    }

    public String displayAlbum(int id) throws SpotifyClientException {
        // First get the album metadata
        // Then get the tracks in the album
        // Then display the tracks in the same format as displayPlaylist

        EntitiesRequest request = EntitiesRequest.newBuilder().addId(id).build();
        Albums albums = spotifyConnection.getStub().getAlbumMetadata(request);

        if (albums == null || albums.getAlbumCount() == 0) {
            throw new SpotifyClientException("Failed to get album metadata");
        }

        Album album = albums.getAlbum(0);
        
        EntitiesRequest.Builder requestBuilder = EntitiesRequest.newBuilder();

        for (int i = 0; i < album.getTracksCount(); i++) {
            requestBuilder.addId(album.getTracks(i));
        }

        EntitiesRequest tracksRequest = requestBuilder.build();
        Tracks tracks = spotifyConnection.getStub().getTrackMetadata(tracksRequest);

        if (tracks == null || tracks.getTrackCount() != album.getTracksCount()) {
            throw new SpotifyClientException("Failed to get track metadata");
        }

        int totalDuration = 0;
        for (int i = 0; i < tracks.getTrackCount(); i++) {
            totalDuration += tracks.getTrack(i).getDuration();
        }

        int totalMinutes = totalDuration / 60;
        int totalSeconds = totalDuration % 60;
        String formattedTotalDuration = String.format("%d:%02d", totalMinutes, totalSeconds);


        StringBuilder result = new StringBuilder();
        result.append(String.format("%s (%s)\n", album.getName(), formattedTotalDuration));
        
        for (int i = 0; i < tracks.getTrackCount(); i++) {
            Track track = tracks.getTrack(i);
            
            int minutes = track.getDuration() / 60;
            int seconds = track.getDuration() % 60;
            String formattedDuration = String.format("%d:%02d", minutes, seconds);
            
            result.append(String.format("\t%d. %s - %s (%s)\n", 
                    i + 1, 
                    track.getName(), 
                    track.getArtist(), 
                    formattedDuration));
        }
        
        return result.toString();
    }

    public static void main(String[] args) throws SpotifyClientException {
        System.out.println("Spotify Client");
        SpotifyClient client = new SpotifyClient();

        // Examples from Artemis
        System.out.println(client.displayPlaylist(new int[]{}));
        // System.out.println(client.displayAlbum(24534));
    }
}
