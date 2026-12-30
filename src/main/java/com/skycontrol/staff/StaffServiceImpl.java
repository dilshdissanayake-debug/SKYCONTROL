package com.skycontrol.staff;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class StaffServiceImpl implements StaffService {

    private final Map<String, StaffMember> staffMembers =
            new LinkedHashMap<>();

    @Override
    public void registerStaff(StaffMember staff) {

        if (staff == null) {
            throw new IllegalArgumentException(
                    "Staff member cannot be null."
            );
        }

        if (staffMembers.containsKey(staff.getStaffId())) {
            throw new IllegalArgumentException(
                    "Staff member already exists: " + staff.getStaffId()
            );
        }

        staffMembers.put(staff.getStaffId(), staff);

        System.out.println("Staff registered: " + staff.getStaffId());
    }

    @Override
    public Optional<StaffMember> findStaff(String staffId) {
        return Optional.ofNullable(staffMembers.get(staffId));
    }

    @Override
    public List<StaffMember> getAllStaff() {
        return new ArrayList<>(staffMembers.values());
    }

    @Override
    public List<StaffMember> getStaffByRole(StaffRole role) {

        if (role == null) {
            throw new IllegalArgumentException("Staff role cannot be null.");
        }

        return staffMembers.values()
                .stream()
                .filter(staff -> staff.getRole() == role)
                .toList();
    }

    @Override
    public void assignStaffToFlight(String staffId, String flightNumber) {

        StaffMember staff = staffMembers.get(staffId);

        if (staff == null) {
            throw new IllegalArgumentException(
                    "Staff member not found: " + staffId
            );
        }

        staff.assignToFlight(flightNumber);
    }

    @Override
    public void removeStaffFromFlight(String staffId) {

        StaffMember staff = staffMembers.get(staffId);

        if (staff == null) {
            throw new IllegalArgumentException(
                    "Staff member not found: " + staffId
            );
        }

        staff.removeFlightAssignment();
    }

    @Override
    public List<StaffMember> getStaffAssignedToFlight(String flightNumber) {

        if (flightNumber == null || flightNumber.isBlank()) {
            throw new IllegalArgumentException(
                    "Flight number cannot be empty."
            );
        }

        return staffMembers.values()
                .stream()
                .filter(staff ->
                        flightNumber.equalsIgnoreCase(
                                staff.getAssignedFlightNumber()
                        )
                )
                .toList();
    }
}