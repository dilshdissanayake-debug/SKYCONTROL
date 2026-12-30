package com.skycontrol.staff;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StaffServiceTest {

    @Test
    void shouldRegisterStaff() {
        StaffService service = new StaffServiceImpl();

        StaffMember staff = new StaffMember(
                "ST001", "John Smith", StaffRole.PILOT
        );

        service.registerStaff(staff);

        assertTrue(service.findStaff("ST001").isPresent());
        assertEquals(1, service.getAllStaff().size());
    }

    @Test
    void shouldRejectDuplicateStaff() {
        StaffService service = new StaffServiceImpl();

        service.registerStaff(
                new StaffMember("ST001", "John Smith", StaffRole.PILOT)
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> service.registerStaff(
                        new StaffMember(
                                "ST001", "David Brown", StaffRole.SECURITY
                        )
                )
        );
    }

    @Test
    void shouldFindStaffByRole() {
        StaffService service = new StaffServiceImpl();

        service.registerStaff(
                new StaffMember("ST001", "John Smith", StaffRole.PILOT)
        );

        service.registerStaff(
                new StaffMember("ST002", "Emma Wilson", StaffRole.SECURITY)
        );

        assertEquals(
                1,
                service.getStaffByRole(StaffRole.PILOT).size()
        );
    }

    @Test
    void shouldAssignStaffToFlight() {
        StaffService service = new StaffServiceImpl();

        service.registerStaff(
                new StaffMember("ST001", "John Smith", StaffRole.PILOT)
        );

        service.assignStaffToFlight("ST001", "SKY101");

        assertEquals(
                "SKY101",
                service.findStaff("ST001")
                        .orElseThrow()
                        .getAssignedFlightNumber()
        );
    }

    @Test
    void shouldFindStaffAssignedToFlight() {
        StaffService service = new StaffServiceImpl();

        service.registerStaff(
                new StaffMember("ST001", "John Smith", StaffRole.PILOT)
        );

        service.registerStaff(
                new StaffMember("ST002", "Emma Wilson", StaffRole.SECURITY)
        );

        service.assignStaffToFlight("ST001", "SKY101");

        assertEquals(
                1,
                service.getStaffAssignedToFlight("SKY101").size()
        );
    }

    @Test
    void shouldRemoveFlightAssignment() {
        StaffService service = new StaffServiceImpl();

        service.registerStaff(
                new StaffMember("ST001", "John Smith", StaffRole.PILOT)
        );

        service.assignStaffToFlight("ST001", "SKY101");
        service.removeStaffFromFlight("ST001");

        assertNull(
                service.findStaff("ST001")
                        .orElseThrow()
                        .getAssignedFlightNumber()
        );
    }

    @Test
    void shouldRejectInvalidStaff() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new StaffMember("", "John Smith", StaffRole.PILOT)
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> new StaffMember("ST001", "", StaffRole.PILOT)
        );
    }
}