package eist24l03pb01.loginmicroservice.Controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import eist24l03pb01.loginmicroservice.User;

@RestController
@RequestMapping(value = "/login")
public class LoginController {
    @PostMapping("/performLogin")
    public String authenticateUser(@RequestBody User user) {
        if ("user".equals(user.getUserName()) && "passw".equals(user.getPassword())) {
            return "Login was successful!";
        } else {
            return "Login unsuccessful! Invalid credentials.";
        }
    }
    //TODO: Move the functionalities to their respective Microservices.
    

   

    

    
}
