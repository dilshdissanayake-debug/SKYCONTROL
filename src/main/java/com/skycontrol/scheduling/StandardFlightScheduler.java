package com.skycontrol.scheduling;

import com.skycontrol.flight.Flight;

import java.time.LocalDateTime;
import java.util.List;

public class StandardFlightScheduler implements FlightSchedulingService {

    @Override
    public boolean hasScheduleConflict(
            Flight newFlight,
            List<Flight> existingFlights) {

        if (newFlight == null || existingFlights == null) {
            throw new IllegalArgumentException(
                    "Flight information cannot be null."
            );
        }

        LocalDateTime newStart = newFlight.getScheduledTime();
        LocalDateTime newEnd = newStart.plusHours(2);

        return existingFlights.stream()
                .filter(flight ->
                        !flight.getFlightNumber()
                                .equals(newFlight.getFlightNumber()))
                .anyMatch(existingFlight -> {

                    LocalDateTime existingStart =
                            existingFlight.getScheduledTime();

                    LocalDateTime existingEnd =
                            existingStart.plusHours(2);

                    return newStart.isBefore(existingEnd)
                            && existingStart.isBefore(newEnd);
                });
    }

    @Override
    public List<Flight> getFlightsInTimeRange(
            List<Flight> flights,
            LocalDateTime start,
            LocalDateTime end) {

        if (flights == null || start == null || end == null) {
            throw new IllegalArgumentException(
                    "Scheduling parameters cannot be null."
            );
        }

        if (!start.isBefore(end)) {
            throw new IllegalArgumentException(
                    "Start time must be before end time."
            );
        }

        return flights.stream()
                .filter(flight ->
                        !flight.getScheduledTime().isBefore(start)
                                && flight.getScheduledTime().isBefore(end))
                .toList();
    }
}