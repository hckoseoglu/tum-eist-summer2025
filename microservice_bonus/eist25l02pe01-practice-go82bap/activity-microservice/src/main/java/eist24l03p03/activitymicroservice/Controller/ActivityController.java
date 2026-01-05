package eist24l03p03.activitymicroservice.Controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import eist24l03p03.activitymicroservice.FollowRequest;
import eist24l03p03.activitymicroservice.Tweet;
import eist24l03p03.activitymicroservice.User;

@RestController
@RequestMapping("/activity")
public class ActivityController {

    // TODO: implement the methods of this class. Make a use of the provided data structures
    private Map<Integer, List<Tweet>> userActivityMap = new HashMap<>();
    private Map<Integer, List<User>> userFollowedMap = new HashMap<>();

    @GetMapping("/getActivity/{id}")
    public List<Tweet> getActivity(@PathVariable("id") int userID) {
        if (userActivityMap.get(userID) == null) {
            return new ArrayList<>();
        }
        return userActivityMap.get(userID);
    }

    @PostMapping("/addActivity")
    public void addActivity(@RequestBody Tweet tweet) {
        int userId = tweet.getUser().getUserID();
        if (userActivityMap.get(userId) == null) {
            userActivityMap.put(userId, new ArrayList<>());
        }
        userActivityMap.get(userId).add(tweet);
    }

    @PostMapping("/addFollower")
    public void addFollower(@RequestBody FollowRequest followRequest) {
        int followerId = followRequest.getFollower().getUserID();
        if (userFollowedMap.get(followerId) == null) {
            userFollowedMap.put(followerId, new ArrayList<>());
        }
        userFollowedMap.get(followerId).add(followRequest.getFollowed());
    }

    @PostMapping("/deleteActivity")
    public void deleteActivity(@RequestBody Tweet tweet) {
        int userId = tweet.getUser().getUserID();
        List<Tweet> userTweets = userActivityMap.get(userId);
        if (userTweets != null) {
            userTweets.removeIf(t -> t.getTweetID() == tweet.getTweetID());
        }
        userActivityMap.put(userId, userTweets);
    }

    @PostMapping("/deleteFollower")
    public void deleteFollower(@RequestBody FollowRequest followRequest) {
        int followerId = followRequest.getFollower().getUserID();
        List<User> followedUsers = userFollowedMap.get(followerId);
        if (followedUsers != null) {
            followedUsers.removeIf(f -> f.getUserID() == followRequest.getFollowed().getUserID());
        }
    }

    @GetMapping("/getFollowedList/{id}")
    public List<User> getFollowedList(@PathVariable("id") int userID) {
        if (userFollowedMap.get(userID) == null) {
            return new ArrayList<>();
        }
        return userFollowedMap.get(userID);
    }
}
