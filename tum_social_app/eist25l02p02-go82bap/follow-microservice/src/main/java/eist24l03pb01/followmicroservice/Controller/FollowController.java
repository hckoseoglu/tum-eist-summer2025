package eist24l03pb01.followmicroservice.Controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import eist24l03pb01.followmicroservice.User;

@RestController
@RequestMapping(value = "/follow")
public class FollowController {

    @PostMapping("/follow")
    public String follow(@RequestBody User user) {
        return user.getUserName() + " is followed!";
    }

    @DeleteMapping("/unfollow")
    public String unfollow(@RequestBody User user) {
        return user.getUserName() + " is unfollowed!";
    }
}
