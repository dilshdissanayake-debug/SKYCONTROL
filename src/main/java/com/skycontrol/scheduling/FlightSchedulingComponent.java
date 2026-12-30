package com.skycontrol.scheduling;

import com.skycontrol.core.Component;

public class FlightSchedulingComponent implements Component {

    private final FlightSchedulingService schedulingService;
    private boolean running;

    public FlightSchedulingComponent(FlightSchedulingService schedulingService) {
        if (schedulingService == null) {
            throw new IllegalArgumentException(
                    "Scheduling service cannot be null."
            );
        }

        this.schedulingService = schedulingService;
    }

    @Override
    public String getName() {
        return "FlightScheduling";
    }

    @Override
    public void start() {
        if (running) {
            throw new IllegalStateException(
                    "Flight Scheduling is already running."
            );
        }

        running = true;
        System.out.println("Flight Scheduling component started.");
    }

    @Override
    public void stop() {
        if (!running) {
            return;
        }

        running = false;
        System.out.println("Flight Scheduling component stopped.");
    }

    public FlightSchedulingService getSchedulingService() {
        if (!running) {
            throw new IllegalStateException(
                    "Flight Scheduling component is not running."
            );
        }

        return schedulingService;
    }

    public boolean isRunning() {
        return running;
    }
}