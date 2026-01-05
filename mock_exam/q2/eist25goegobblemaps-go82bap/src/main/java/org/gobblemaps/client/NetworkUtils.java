package org.gobblemaps.client;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import org.gobblemaps.grpc.TrafficServiceGrpc;

import java.util.Optional;

//----------------------------------------------------------------
// Do not modify existing code!
//----------------------------------------------------------------
public class NetworkUtils {

    private static Optional<TrafficServiceGrpc.TrafficServiceBlockingStub> blockingStub = Optional.empty();

    public static void tryConnectToServer()
    {
        if (blockingStub.isEmpty())
        {
            System.out.println("Connecting to network.");
            ManagedChannel channel = ManagedChannelBuilder.forAddress("localhost", 7542).usePlaintext().build();
            blockingStub = Optional.of(TrafficServiceGrpc.newBlockingStub(channel));
        }
        else
        {
            System.out.println("Already connected to network.");
        }
    }

    public static Optional<TrafficServiceGrpc.TrafficServiceBlockingStub> getBlockingStub() {
        return blockingStub;
    }

}
