package org.gobblemaps.server.db;

import java.util.Optional;

import org.gobblemaps.grpc.RouteRequest;
import org.gobblemaps.grpc.TrafficReponse;

public interface TrafficModel {
  public Optional<TrafficReponse> query(RouteRequest request);
}
