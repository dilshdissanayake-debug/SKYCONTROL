package com.skycontrol.baggage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class BaggageServiceImpl implements BaggageService {

    private final Map<String, Baggage> baggageItems =
            new LinkedHashMap<>();

    @Override
    public void registerBaggage(Baggage baggage) {

        if (baggage == null) {
            throw new IllegalArgumentException("Baggage cannot be null.");
        }

        if (baggageItems.containsKey(baggage.getBaggageId())) {
            throw new IllegalArgumentException(
                    "Baggage already registered: " + baggage.getBaggageId()
            );
        }

        baggageItems.put(baggage.getBaggageId(), baggage);

        System.out.println(
                "Baggage registered: " + baggage.getBaggageId()
        );
    }

    @Override
    public Optional<Baggage> findBaggage(String baggageId) {
        return Optional.ofNullable(baggageItems.get(baggageId));
    }

    @Override
    public List<Baggage> getAllBaggage() {
        return new ArrayList<>(baggageItems.values());
    }

    @Override
    public List<Baggage> getBaggageByFlight(String flightNumber) {

        return baggageItems.values()
                .stream()
                .filter(item ->
                        item.getFlightNumber().equalsIgnoreCase(flightNumber))
                .toList();
    }

    @Override
    public void updateBaggageStatus(
            String baggageId,
            BaggageStatus status) {

        Baggage baggage = baggageItems.get(baggageId);

        if (baggage == null) {
            throw new IllegalArgumentException(
                    "Baggage not found: " + baggageId
            );
        }

        baggage.updateStatus(status);

        System.out.println(
                "Baggage " + baggageId + " updated to " + status
        );
    }
}