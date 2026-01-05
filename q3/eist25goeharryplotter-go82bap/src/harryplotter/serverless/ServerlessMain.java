package serverless;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Collections;

@SpringBootApplication
public class ServerlessMain {
    public static final String port = "8082"; // only change this if 8082 is taken!

    public static void main(String[] args) {
        SpringApplication app = new SpringApplication(ServerlessMain.class);
        app.setDefaultProperties(Collections.singletonMap("server.port", port));
        app.run(args);
    }

}

// How to test your code?
// 1. Run this file
// 2. Adjust in TestClients.java in the constructor the method you want to test.
// 3. Run "ClientMain.java"
// 4. Type for example "0.2 0 -2"
