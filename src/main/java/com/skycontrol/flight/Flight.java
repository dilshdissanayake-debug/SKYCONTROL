package com.skycontrol.flight;

import java.time.LocalDateTime;
import java.util.Objects;

public class Flight {

    private final String flightNumber;
    private final String airline;
    private final String origin;
    private final String destination;
    private LocalDateTime scheduledTime;
    private FlightStatus status;

    public Flight(String flightNumber,
                  String airline,
                  String origin,
                  String destination,
                  LocalDateTime scheduledTime) {

        if (flightNumber == null || flightNumber.isBlank()) {
            throw new IllegalArgumentException("Flight number is required.");
        }

        if (airline == null || airline.isBlank()) {
            throw new IllegalArgumentException("Airline is required.");
        }

        if (origin == null || origin.isBlank()
                || destination == null || destination.isBlank()) {
            throw new IllegalArgumentException("Origin and destination are required.");
        }

        if (origin.equalsIgnoreCase(destination)) {
            throw new IllegalArgumentException("Origin and destination cannot be the same.");
        }

        this.flightNumber = flightNumber;
        this.airline = airline;
        this.origin = origin;
        this.destination = destination;
        this.scheduledTime = Objects.requireNonNull(
                scheduledTime, "Scheduled time is required."
        );
        this.status = FlightStatus.SCHEDULED;
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public String getAirline() {
        return airline;
    }

    public String getOrigin() {
        return origin;
    }

    public String getDestination() {
        return destination;
    }

    public LocalDateTime getScheduledTime() {
        return scheduledTime;
    }

    public FlightStatus getStatus() {
        return status;
    }

    public void updateStatus(FlightStatus status) {
        this.status = Objects.requireNonNull(status, "Status is required.");
    }

    public void reschedule(LocalDateTime newTime) {
        this.scheduledTime = Objects.requireNonNull(
                newTime, "New scheduled time is required."
        );
    }

    @Override
    public String toString() {
        return "Flight{" +
                "flightNumber='" + flightNumber + '\'' +
                ", airline='" + airline + '\'' +
                ", origin='" + origin + '\'' +
                ", destination='" + destination + '\'' +
                ", scheduledTime=" + scheduledTime +
                ", status=" + status +
                '}';
    }
}