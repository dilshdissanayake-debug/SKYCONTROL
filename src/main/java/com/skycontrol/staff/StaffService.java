package com.skycontrol.staff;

import java.util.List;
import java.util.Optional;

public interface StaffService {

    void registerStaff(StaffMember staff);

    Optional<StaffMember> findStaff(String staffId);

    List<StaffMember> getAllStaff();

    List<StaffMember> getStaffByRole(StaffRole role);

    void assignStaffToFlight(String staffId, String flightNumber);

    void removeStaffFromFlight(String staffId);

    List<StaffMember> getStaffAssignedToFlight(String flightNumber);
}