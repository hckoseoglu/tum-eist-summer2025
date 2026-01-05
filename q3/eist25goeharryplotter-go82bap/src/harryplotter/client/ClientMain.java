package client;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Collections;

@SpringBootApplication
public class ClientMain {
    private static final String port = "8084"; //only change this if 8084 is taken!

    public static void main(String[] args) {
        SpringApplication app = new SpringApplication(ClientMain.class);
        app.setDefaultProperties(Collections.singletonMap("server.port", port));
        app.run(args);
    }

}
