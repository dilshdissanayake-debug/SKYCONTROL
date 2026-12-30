package com.skycontrol.gate;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GateManagementComponentTest {

    @Test
    void shouldStartComponent() {
        GateManagementComponent component =
                new GateManagementComponent(new GateAssignmentServiceImpl());

        component.start();

        assertTrue(component.isRunning());
    }

    @Test
    void shouldStopComponent() {
        GateManagementComponent component =
                new GateManagementComponent(new GateAssignmentServiceImpl());

        component.start();
        component.stop();

        assertFalse(component.isRunning());
    }

    @Test
    void shouldProvideServiceWhenRunning() {
        GateAssignmentService service = new GateAssignmentServiceImpl();

        GateManagementComponent component =
                new GateManagementComponent(service);

        component.start();

        assertSame(service, component.getGateAssignmentService());
    }

    @Test
    void shouldRejectServiceAccessBeforeStarting() {
        GateManagementComponent component =
                new GateManagementComponent(new GateAssignmentServiceImpl());

        assertThrows(
                IllegalStateException.class,
                component::getGateAssignmentService
        );
    }

    @Test
    void shouldRejectNullService() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new GateManagementComponent(null)
        );
    }
}