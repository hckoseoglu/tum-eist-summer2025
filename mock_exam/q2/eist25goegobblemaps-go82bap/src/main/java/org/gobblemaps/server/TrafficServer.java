package org.gobblemaps.server;

import io.grpc.Server;
import io.grpc.ServerBuilder;

import java.io.IOException;

public class TrafficServer {

    public static void main(String[] args) throws IOException, InterruptedException
    {
        Server server = ServerBuilder
                .forPort(7542).addService(new TrafficServiceImpl()).build();

        server.start();
        System.out.println("Started Traffic Estimation Service on port 7542.");
        server.awaitTermination();
    }
}
