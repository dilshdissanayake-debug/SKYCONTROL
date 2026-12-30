package com.skycontrol.incident;

import com.skycontrol.core.Component;

public class IncidentManagementComponent implements Component {

    private final IncidentService incidentService;
    private boolean running;

    public IncidentManagementComponent(IncidentService incidentService) {
        if (incidentService == null) {
            throw new IllegalArgumentException("Incident service cannot be null.");
        }

        this.incidentService = incidentService;
        this.running = false;
    }

    @Override
    public String getName() {
        return "Incident Management";
    }

    @Override
    public void start() {
        running = true;
        System.out.println("Incident Management component started.");
    }

    @Override
    public void stop() {
        running = false;
        System.out.println("Incident Management component stopped.");
    }

    public IncidentService getIncidentService() {
        if (!running) {
            throw new IllegalStateException(
                    "Incident Management component is not running."
            );
        }

        return incidentService;
    }

    public boolean isRunning() {
        return running;
    }
}