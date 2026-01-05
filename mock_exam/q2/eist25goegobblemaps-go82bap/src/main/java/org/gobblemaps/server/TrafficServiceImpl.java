package org.gobblemaps.server;

import java.util.Optional;

import org.gobblemaps.grpc.RouteRequest;
import org.gobblemaps.grpc.TrafficReponse;
import org.gobblemaps.grpc.TrafficServiceGrpc;
import org.gobblemaps.server.db.Database;

import io.grpc.stub.StreamObserver;

//----------------------------------------------------------------
// Do not modify existing code! Only add new one!
//----------------------------------------------------------------
public class TrafficServiceImpl extends TrafficServiceGrpc.TrafficServiceImplBase {

    Database db = new Database();

    //TODO: See Task 3.1 of the description.
    @Override
    public void getTrafficData(RouteRequest request, StreamObserver<TrafficReponse> responseObserver) {
        Optional<TrafficReponse> res = db.getTrafficModel(request).query(request);
        if (res.isEmpty()) {
            responseObserver.onError(new Error("No data available."));
        }else {
            responseObserver.onNext(res.get());
            responseObserver.onCompleted();
        }
    }
}
