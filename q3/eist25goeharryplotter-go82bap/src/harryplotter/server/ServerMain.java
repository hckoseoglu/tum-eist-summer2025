package server;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Collections;

@SpringBootApplication
public class ServerMain {
    public static final String port = "8080"; // only change this if 8080 is taken!

    public static void main(String[] args) {
        SpringApplication app = new SpringApplication(ServerMain.class);
        app.setDefaultProperties(Collections.singletonMap("server.port", port));
        app.run(args);
    }

}