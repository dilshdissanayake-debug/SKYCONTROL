package com.skycontrol.staff;

public class StaffMember {

    private final String staffId;
    private final String name;
    private final StaffRole role;
    private String assignedFlightNumber;

    public StaffMember(String staffId, String name, StaffRole role) {

        if (staffId == null || staffId.isBlank()) {
            throw new IllegalArgumentException("Staff ID cannot be empty.");
        }

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Staff name cannot be empty.");
        }

        if (role == null) {
            throw new IllegalArgumentException("Staff role cannot be null.");
        }

        this.staffId = staffId;
        this.name = name;
        this.role = role;
    }

    public String getStaffId() {
        return staffId;
    }

    public String getName() {
        return name;
    }

    public StaffRole getRole() {
        return role;
    }

    public String getAssignedFlightNumber() {
        return assignedFlightNumber;
    }

    public void assignToFlight(String flightNumber) {
        if (flightNumber == null || flightNumber.isBlank()) {
            throw new IllegalArgumentException(
                    "Flight number cannot be empty."
            );
        }

        this.assignedFlightNumber = flightNumber;
    }

    public void removeFlightAssignment() {
        this.assignedFlightNumber = null;
    }

    @Override
    public String toString() {
        return "StaffMember{" +
                "staffId='" + staffId + '\'' +
                ", name='" + name + '\'' +
                ", role=" + role +
                ", assignedFlightNumber='" +
                assignedFlightNumber + '\'' +
                '}';
    }
}