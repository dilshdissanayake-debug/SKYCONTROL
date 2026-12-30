package com.skycontrol.staff;

import com.skycontrol.core.Component;

public class StaffManagementComponent implements Component {

    private final StaffService staffService;
    private boolean running;

    public StaffManagementComponent(StaffService staffService) {
        if (staffService == null) {
            throw new IllegalArgumentException(
                    "Staff service cannot be null."
            );
        }

        this.staffService = staffService;
    }

    @Override
    public String getName() {
        return "StaffManagement";
    }

    @Override
    public void start() {
        if (running) {
            throw new IllegalStateException(
                    "Staff Management is already running."
            );
        }

        running = true;
        System.out.println("Staff Management component started.");
    }

    @Override
    public void stop() {
        if (!running) {
            return;
        }

        running = false;
        System.out.println("Staff Management component stopped.");
    }

    public StaffService getStaffService() {
        if (!running) {
            throw new IllegalStateException(
                    "Staff Management component is not running."
            );
        }

        return staffService;
    }

    public boolean isRunning() {
        return running;
    }
}