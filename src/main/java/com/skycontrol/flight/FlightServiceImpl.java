package com.skycontrol.flight;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class FlightServiceImpl implements FlightService {

    private final Map<String, Flight> flights = new LinkedHashMap<>();

    @Override
    public void registerFlight(Flight flight) {

        if (flight == null) {
            throw new IllegalArgumentException("Flight cannot be null.");
        }

        String flightNumber = flight.getFlightNumber();

        if (flights.containsKey(flightNumber)) {
            throw new IllegalArgumentException(
                    "Flight already registered: " + flightNumber
            );
        }

        flights.put(flightNumber, flight);

        System.out.println("Flight registered: " + flightNumber);
    }

    @Override
    public Optional<Flight> findFlight(String flightNumber) {
        return Optional.ofNullable(flights.get(flightNumber));
    }

    @Override
    public List<Flight> getAllFlights() {
        return new ArrayList<>(flights.values());
    }

    @Override
    public void updateFlightStatus(
            String flightNumber,
            FlightStatus status) {

        Flight flight = flights.get(flightNumber);

        if (flight == null) {
            throw new IllegalArgumentException(
                    "Flight not found: " + flightNumber
            );
        }

        flight.updateStatus(status);

        System.out.println(
                "Flight " + flightNumber + " status updated to " + status
        );
    }

    @Override
    public void removeFlight(String flightNumber) {

        if (flights.remove(flightNumber) == null) {
            throw new IllegalArgumentException(
                    "Flight not found: " + flightNumber
            );
        }

        System.out.println("Flight removed: " + flightNumber);
    }
}