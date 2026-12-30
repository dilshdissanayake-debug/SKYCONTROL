package com.skycontrol.gate;

import com.skycontrol.core.Component;

public class GateManagementComponent implements Component {

    private final GateAssignmentService gateAssignmentService;
    private boolean running;

    public GateManagementComponent(GateAssignmentService gateAssignmentService) {
        if (gateAssignmentService == null) {
            throw new IllegalArgumentException(
                    "Gate assignment service cannot be null."
            );
        }

        this.gateAssignmentService = gateAssignmentService;
    }

    @Override
    public String getName() {
        return "GateManagement";
    }

    @Override
    public void start() {
        if (running) {
            throw new IllegalStateException(
                    "Gate Management is already running."
            );
        }

        running = true;
        System.out.println("Gate Management component started.");
    }

    @Override
    public void stop() {
        if (!running) {
            return;
        }

        running = false;
        System.out.println("Gate Management component stopped.");
    }

    public GateAssignmentService getGateAssignmentService() {
        if (!running) {
            throw new IllegalStateException(
                    "Gate Management component is not running."
            );
        }

        return gateAssignmentService;
    }

    public boolean isRunning() {
        return running;
    }
}