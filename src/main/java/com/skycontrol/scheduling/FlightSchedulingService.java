package com.skycontrol.scheduling;

import com.skycontrol.flight.Flight;

import java.util.List;

public interface FlightSchedulingService {

    boolean hasScheduleConflict(Flight newFlight, List<Flight> existingFlights);

    List<Flight> getFlightsInTimeRange(
            List<Flight> flights,
            java.time.LocalDateTime start,
            java.time.LocalDateTime end
    );
}