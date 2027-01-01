
package com.skycontrol.flight;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface FlightService {

    void registerFlight(Flight flight);

    Optional<Flight> findFlight(String flightNumber);

    List<Flight> getAllFlights();

    void updateFlightStatus(String flightNumber, FlightStatus status);

    void rescheduleFlight(String flightNumber, LocalDateTime newScheduledTime);

    void removeFlight(String flightNumber);
}
