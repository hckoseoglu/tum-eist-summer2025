package eist24l03pb01.tweetmicroservice.Controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import eist24l03pb01.tweetmicroservice.Tweet;

@RestController
@RequestMapping(value = "/tweet")
public class TweetController {

    @PostMapping(value = "/send")
    public String sendTweet(@RequestBody Tweet tweet) {
        return "The tweet is sent";
    }

     @DeleteMapping("/delete")
    public String deleteTweet(@RequestBody Tweet tweet) {
        return "The tweet: \n'''" + tweet.getBody() + "'''\nis deleted";
    }
}
