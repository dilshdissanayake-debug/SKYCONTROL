package com.skycontrol.baggage;

import java.util.List;
import java.util.Optional;

public interface BaggageService {

    void registerBaggage(Baggage baggage);

    Optional<Baggage> findBaggage(String baggageId);

    List<Baggage> getAllBaggage();

    List<Baggage> getBaggageByFlight(String flightNumber);

    void updateBaggageStatus(String baggageId, BaggageStatus status);
}