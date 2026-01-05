package eist24l03p03.pagemicroservice.Controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import eist24l03p03.pagemicroservice.Tweet;
import eist24l03p03.pagemicroservice.User;

@RestController
@RequestMapping("/page")
public class PageController {

    private static final String getActivityURL = "http://localhost:8084/activity/getActivity/";
    private static final String getFollowedListURL = "http://localhost:8084/activity/getFollowedList/";
    HttpHeaders headers = new HttpHeaders();
    // TODO: implement the methods of this class. Make a use of the provided data structures
    private final RestTemplate restTemplate = new RestTemplate();

    // page of one user
    @GetMapping("/getTimeLine/{id}")
    public List<Tweet> getTimeLine(@PathVariable("id") int userID) {
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<Void> requestEntity = new HttpEntity<>(headers);

        try {
            // Make API call to Activity Microservice using exchange method with headers
            ResponseEntity<Tweet[]> responseEntity = restTemplate.exchange(
                    getActivityURL + userID,
                    HttpMethod.GET,
                    requestEntity,
                    Tweet[].class
            );

            Tweet[] tweetsArray = responseEntity.getBody();
            if (tweetsArray != null) {
                return List.of(tweetsArray);
            }
            return new ArrayList<>();
        } catch (Exception e) {
            System.err.println("Error calling Activity Microservice getActivity: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    // pages of the followed users, i.g. feed
    @GetMapping("/getHomePage/{id}")
    public List<Tweet> getHomePage(@PathVariable("id") int userID) {
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<Void> requestEntity = new HttpEntity<>(headers);

        try {
            // Get followed users from Activity Microservice using exchange method with headers
            ResponseEntity<User[]> responseEntity = restTemplate.exchange(
                    getFollowedListURL + userID,
                    HttpMethod.GET,
                    requestEntity,
                    User[].class
            );

            User[] users = responseEntity.getBody();
            ArrayList<Tweet> allTweets = new ArrayList<>();

            if (users == null) {
                return new ArrayList<>();
            }

            for (User user : users) {
                List<Tweet> ts = getTimeLine(user.getUserID());
                for (Tweet t : ts) {
                    allTweets.add(t);
                }
            }
            return allTweets;
        } catch (Exception e) {
            System.err.println("Error calling Activity Microservice getFollowedList: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}
