package com.skycontrol.incident;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class IncidentManagementComponentTest {

    @Test
    void shouldStartComponent() {
        IncidentManagementComponent component =
                new IncidentManagementComponent(new IncidentServiceImpl());

        component.start();

        assertTrue(component.isRunning());
    }

    @Test
    void shouldStopComponent() {
        IncidentManagementComponent component =
                new IncidentManagementComponent(new IncidentServiceImpl());

        component.start();
        component.stop();

        assertFalse(component.isRunning());
    }

    @Test
    void shouldReturnIncidentServiceWhenRunning() {
        IncidentService service = new IncidentServiceImpl();

        IncidentManagementComponent component =
                new IncidentManagementComponent(service);

        component.start();

        assertSame(service, component.getIncidentService());
    }

    @Test
    void shouldRejectAccessWhenNotRunning() {
        IncidentManagementComponent component =
                new IncidentManagementComponent(new IncidentServiceImpl());

        assertThrows(
                IllegalStateException.class,
                component::getIncidentService
        );
    }

    @Test
    void shouldRejectNullService() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new IncidentManagementComponent(null)
        );
    }
}