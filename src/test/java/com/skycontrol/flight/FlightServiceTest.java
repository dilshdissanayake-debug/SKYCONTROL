package com.skycontrol.flight;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class FlightServiceTest {

    private FlightService flightService;

    @BeforeEach
    void setUp() {
        flightService = new FlightServiceImpl();
    }

    @Test
    void shouldRegisterFlight() {

        Flight flight = createFlight("RO101");

        flightService.registerFlight(flight);

        assertTrue(flightService.findFlight("RO101").isPresent());
    }

    @Test
    void shouldRejectDuplicateFlight() {

        flightService.registerFlight(createFlight("RO101"));

        assertThrows(
                IllegalArgumentException.class,
                () -> flightService.registerFlight(createFlight("RO101"))
        );
    }

    @Test
    void shouldUpdateFlightStatus() {

        flightService.registerFlight(createFlight("RO101"));

        flightService.updateFlightStatus(
                "RO101",
                FlightStatus.DELAYED
        );

        assertEquals(
                FlightStatus.DELAYED,
                flightService.findFlight("RO101").orElseThrow().getStatus()
        );
    }

    @Test
    void shouldRemoveFlight() {

        flightService.registerFlight(createFlight("RO101"));

        flightService.removeFlight("RO101");

        assertFalse(flightService.findFlight("RO101").isPresent());
    }

    @Test
    void shouldRejectInvalidFlight() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new Flight(
                        "",
                        "TAROM",
                        "Timisoara",
                        "Bucharest",
                        LocalDateTime.now()
                )
        );
    }

    private Flight createFlight(String flightNumber) {
        return new Flight(
                flightNumber,
                "TAROM",
                "Timisoara",
                "Bucharest",
                LocalDateTime.of(2027, 1, 15, 10, 30)
        );
    }
}