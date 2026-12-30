package com.skycontrol.scheduling;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FlightSchedulingComponentTest {

    @Test
    void shouldStartComponent() {
        FlightSchedulingComponent component =
                new FlightSchedulingComponent(new StandardFlightScheduler());

        component.start();

        assertTrue(component.isRunning());
    }

    @Test
    void shouldStopComponent() {
        FlightSchedulingComponent component =
                new FlightSchedulingComponent(new StandardFlightScheduler());

        component.start();
        component.stop();

        assertFalse(component.isRunning());
    }

    @Test
    void shouldProvideServiceWhenRunning() {
        FlightSchedulingService service = new StandardFlightScheduler();

        FlightSchedulingComponent component =
                new FlightSchedulingComponent(service);

        component.start();

        assertSame(service, component.getSchedulingService());
    }

    @Test
    void shouldRejectServiceAccessBeforeStarting() {
        FlightSchedulingComponent component =
                new FlightSchedulingComponent(new StandardFlightScheduler());

        assertThrows(
                IllegalStateException.class,
                component::getSchedulingService
        );
    }

    @Test
    void shouldRejectNullService() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new FlightSchedulingComponent(null)
        );
    }
}