package com.skycontrol.flight;

import com.skycontrol.core.Component;

public class FlightManagementComponent implements Component {

    private final FlightService flightService;
    private boolean running;

    public FlightManagementComponent(FlightService flightService) {
        if (flightService == null) {
            throw new IllegalArgumentException(
                    "Flight service cannot be null."
            );
        }

        this.flightService = flightService;
    }

    @Override
    public String getName() {
        return "FlightManagement";
    }

    @Override
    public void start() {
        if (running) {
            throw new IllegalStateException(
                    "Flight Management is already running."
            );
        }

        running = true;
        System.out.println("Flight Management component started.");
    }

    @Override
    public void stop() {
        if (!running) {
            return;
        }

        running = false;
        System.out.println("Flight Management component stopped.");
    }

    public FlightService getFlightService() {
        if (!running) {
            throw new IllegalStateException(
                    "Flight Management component is not running."
            );
        }

        return flightService;
    }

    public boolean isRunning() {
        return running;
    }
}