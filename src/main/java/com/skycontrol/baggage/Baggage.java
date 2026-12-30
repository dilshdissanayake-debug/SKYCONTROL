package com.skycontrol.baggage;

import java.util.Objects;

public class Baggage {

    private final String baggageId;
    private final String flightNumber;
    private final String passengerName;
    private final double weight;
    private BaggageStatus status;

    public Baggage(
            String baggageId,
            String flightNumber,
            String passengerName,
            double weight) {

        if (baggageId == null || baggageId.isBlank()) {
            throw new IllegalArgumentException("Baggage ID is required.");
        }

        if (flightNumber == null || flightNumber.isBlank()) {
            throw new IllegalArgumentException("Flight number is required.");
        }

        if (passengerName == null || passengerName.isBlank()) {
            throw new IllegalArgumentException("Passenger name is required.");
        }

        if (!Double.isFinite(weight) || weight <= 0) {
            throw new IllegalArgumentException("Invalid baggage weight.");
        }

        this.baggageId = baggageId;
        this.flightNumber = flightNumber;
        this.passengerName = passengerName;
        this.weight = weight;
        this.status = BaggageStatus.REGISTERED;
    }

    public String getBaggageId() {
        return baggageId;
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public String getPassengerName() {
        return passengerName;
    }

    public double getWeight() {
        return weight;
    }

    public BaggageStatus getStatus() {
        return status;
    }

    public void updateStatus(BaggageStatus status) {
        this.status = Objects.requireNonNull(status, "Status is required.");
    }

    @Override
    public String toString() {
        return "Baggage{" +
                "baggageId='" + baggageId + '\'' +
                ", flightNumber='" + flightNumber + '\'' +
                ", passengerName='" + passengerName + '\'' +
                ", weight=" + weight +
                ", status=" + status +
                '}';
    }
}