package com.skycontrol.flight;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FlightManagementComponentTest {

    @Test
    void shouldStartComponent() {
        FlightManagementComponent component =
                new FlightManagementComponent(new FlightServiceImpl());

        component.start();

        assertTrue(component.isRunning());
    }

    @Test
    void shouldStopComponent() {
        FlightManagementComponent component =
                new FlightManagementComponent(new FlightServiceImpl());

        component.start();
        component.stop();

        assertFalse(component.isRunning());
    }

    @Test
    void shouldProvideFlightServiceWhenRunning() {
        FlightService service = new FlightServiceImpl();

        FlightManagementComponent component =
                new FlightManagementComponent(service);

        component.start();

        assertSame(service, component.getFlightService());
    }

    @Test
    void shouldRejectServiceAccessBeforeStarting() {
        FlightManagementComponent component =
                new FlightManagementComponent(new FlightServiceImpl());

        assertThrows(
                IllegalStateException.class,
                component::getFlightService
        );
    }

    @Test
    void shouldRejectNullService() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new FlightManagementComponent(null)
        );
    }
}