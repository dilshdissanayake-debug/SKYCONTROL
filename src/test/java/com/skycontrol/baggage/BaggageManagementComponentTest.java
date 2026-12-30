package com.skycontrol.baggage;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BaggageManagementComponentTest {

    @Test
    void shouldStartComponent() {
        BaggageManagementComponent component =
                new BaggageManagementComponent(new BaggageServiceImpl());

        component.start();

        assertTrue(component.isRunning());
    }

    @Test
    void shouldStopComponent() {
        BaggageManagementComponent component =
                new BaggageManagementComponent(new BaggageServiceImpl());

        component.start();
        component.stop();

        assertFalse(component.isRunning());
    }

    @Test
    void shouldProvideServiceWhenRunning() {
        BaggageService service = new BaggageServiceImpl();

        BaggageManagementComponent component =
                new BaggageManagementComponent(service);

        component.start();

        assertSame(service, component.getBaggageService());
    }

    @Test
    void shouldRejectServiceAccessBeforeStarting() {
        BaggageManagementComponent component =
                new BaggageManagementComponent(new BaggageServiceImpl());

        assertThrows(
                IllegalStateException.class,
                component::getBaggageService
        );
    }

    @Test
    void shouldRejectNullService() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new BaggageManagementComponent(null)
        );
    }
}