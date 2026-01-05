package org.gobblemaps.client;

import org.gobblemaps.grpc.*;

public class NavigationClient {

    //Uncomment these functions, if you want to test your implementation.
    //Note: This will only compile if the respective pieces of your proto file are correct.
    /*
    public static void main(String[] args)
    {
        System.out.println("Starting navigation client.");

        // Connect to server.
        NetworkUtils.tryConnectToServer();

        Position src = createPosition(Integer.parseInt(args[0]), Integer.parseInt(args[1]));
        Position dest = createPosition(Integer.parseInt(args[2]), Integer.parseInt(args[3]));

        RouteRequest request = createRequest(src, dest, args[4]);

        NetworkUtils.getBlockingStub().ifPresentOrElse(stub ->
        {
            try
            {
                System.out.println(stub.getTrafficData(request).toString());
            } catch (Exception e)
            {
                System.out.println("No data available.");
            }
        }
        , () -> System.out.println("Could not connect to server."));
    }

    static Position createPosition(int x, int y)
    {
        return Position.newBuilder().setX(x).setY(y).build();
    }
    static RouteRequest createRequest(Position source, Position destination, String date)
    {
        return RouteRequest.newBuilder().setSource(source).setDestination(destination).setDate(date).build();
    }*/
}
