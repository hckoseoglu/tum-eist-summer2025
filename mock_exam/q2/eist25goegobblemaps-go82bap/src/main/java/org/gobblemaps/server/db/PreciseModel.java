package org.gobblemaps.server.db;

import java.util.Optional;

import org.gobblemaps.grpc.RouteRequest;
import org.gobblemaps.grpc.TrafficReponse;

public class PreciseModel implements TrafficModel{

  @Override
  public Optional<TrafficReponse> query(RouteRequest request) {
    // TODO Auto-generated method stub
   return Optional.empty();
  }
}
