package org.gobblemaps.server.db;

//----------------------------------------------------------------

import org.gobblemaps.grpc.RouteRequest;

// Do not modify existing code! Only add new one!
//----------------------------------------------------------------
public class Database {


    public double getTrafficEstimateByDate(String date)
    {
        return 0.0;
    }

    // TODO: See Task 2.x of the description.
    public TrafficModel getTrafficModel(RouteRequest request) {
        int x1 = request.getSource().getX();
        int x2 = request.getDestination().getX();

        int y1 = request.getSource().getY();
        int y2 = request.getSource().getY();

        double dist = Math.sqrt(Math.pow((x1 - x2), 2) + Math.pow((y1-y2), y2));
        if (dist * getTrafficEstimateByDate(request.getDate()) < 25) {
            return new PreciseModel();
        }
        return new ImpreciseModel();
    }
}