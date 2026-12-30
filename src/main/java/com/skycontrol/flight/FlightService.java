package com.skycontrol.flight;

import java.util.List;
import java.util.Optional;

public interface FlightService {

    void registerFlight(Flight flight);

    Optional<Flight> findFlight(String flightNumber);

    List<Flight> getAllFlights();

    void updateFlightStatus(String flightNumber, FlightStatus status);

    void removeFlight(String flightNumber);
}