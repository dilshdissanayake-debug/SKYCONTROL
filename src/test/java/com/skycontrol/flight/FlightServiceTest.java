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

    @Test
    void shouldRescheduleFlightWhenNoConflictExists() {

        flightService.registerFlight(createFlight("RO101"));

        LocalDateTime newTime =
                LocalDateTime.of(2027, 1, 15, 15, 0);

        flightService.rescheduleFlight("RO101", newTime);

        assertEquals(
                newTime,
                flightService.findFlight("RO101")
                        .orElseThrow()
                        .getScheduledTime()
        );
    }

    @Test
    void shouldRejectReschedulingWhenConflictExists() {

        flightService.registerFlight(createFlight("RO101"));

        flightService.registerFlight(
                new Flight(
                        "RO202",
                        "Lufthansa",
                        "Frankfurt",
                        "Timisoara",
                        LocalDateTime.of(2027, 1, 15, 12, 0)
                )
        );

        LocalDateTime conflictingTime =
                LocalDateTime.of(2027, 1, 15, 11, 0);

        assertThrows(
                IllegalStateException.class,
                () -> flightService.rescheduleFlight(
                        "RO101",
                        conflictingTime
                )
        );
    }

    @Test
    void shouldKeepOriginalTimeWhenReschedulingIsRejected() {

        Flight flight = createFlight("RO101");

        LocalDateTime originalTime = flight.getScheduledTime();

        flightService.registerFlight(flight);

        flightService.registerFlight(
                new Flight(
                        "RO202",
                        "Lufthansa",
                        "Frankfurt",
                        "Timisoara",
                        LocalDateTime.of(2027, 1, 15, 12, 0)
                )
        );

        assertThrows(
                IllegalStateException.class,
                () -> flightService.rescheduleFlight(
                        "RO101",
                        LocalDateTime.of(2027, 1, 15, 11, 0)
                )
        );

        assertEquals(originalTime, flight.getScheduledTime());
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