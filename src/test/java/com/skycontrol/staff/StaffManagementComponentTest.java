package com.skycontrol.staff;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StaffManagementComponentTest {

    @Test
    void shouldStartComponent() {
        StaffManagementComponent component =
                new StaffManagementComponent(new StaffServiceImpl());

        component.start();

        assertTrue(component.isRunning());
    }

    @Test
    void shouldStopComponent() {
        StaffManagementComponent component =
                new StaffManagementComponent(new StaffServiceImpl());

        component.start();
        component.stop();

        assertFalse(component.isRunning());
    }

    @Test
    void shouldProvideServiceWhenRunning() {
        StaffService service = new StaffServiceImpl();

        StaffManagementComponent component =
                new StaffManagementComponent(service);

        component.start();

        assertSame(service, component.getStaffService());
    }

    @Test
    void shouldRejectServiceAccessBeforeStarting() {
        StaffManagementComponent component =
                new StaffManagementComponent(new StaffServiceImpl());

        assertThrows(
                IllegalStateException.class,
                component::getStaffService
        );
    }

    @Test
    void shouldRejectNullService() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new StaffManagementComponent(null)
        );
    }
}