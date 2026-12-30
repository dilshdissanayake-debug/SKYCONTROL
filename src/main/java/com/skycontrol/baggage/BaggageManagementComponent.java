package com.skycontrol.baggage;

import com.skycontrol.core.Component;

public class BaggageManagementComponent implements Component {

    private final BaggageService baggageService;
    private boolean running;

    public BaggageManagementComponent(BaggageService baggageService) {
        if (baggageService == null) {
            throw new IllegalArgumentException(
                    "Baggage service cannot be null."
            );
        }

        this.baggageService = baggageService;
    }

    @Override
    public String getName() {
        return "BaggageManagement";
    }

    @Override
    public void start() {
        if (running) {
            throw new IllegalStateException(
                    "Baggage Management is already running."
            );
        }

        running = true;
        System.out.println("Baggage Management component started.");
    }

    @Override
    public void stop() {
        if (!running) {
            return;
        }

        running = false;
        System.out.println("Baggage Management component stopped.");
    }

    public BaggageService getBaggageService() {
        if (!running) {
            throw new IllegalStateException(
                    "Baggage Management component is not running."
            );
        }

        return baggageService;
    }

    public boolean isRunning() {
        return running;
    }
}