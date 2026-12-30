package com.skycontrol.scheduling;

import com.skycontrol.flight.Flight;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class StandardFlightSchedulerTest {

    private FlightSchedulingService scheduler;

    @BeforeEach
    void setUp() {
        scheduler = new StandardFlightScheduler();
    }

    @Test
    void shouldDetectOverlappingFlights() {

        Flight first = createFlight("RO101", 10, 0);
        Flight second = createFlight("RO102", 11, 0);

        assertTrue(
                scheduler.hasScheduleConflict(second, List.of(first))
        );
    }

    @Test
    void shouldAllowNonOverlappingFlights() {

        Flight first = createFlight("RO101", 10, 0);
        Flight second = createFlight("RO102", 12, 0);

        assertFalse(
                scheduler.hasScheduleConflict(second, List.of(first))
        );
    }

    @Test
    void shouldIgnoreSameFlightNumber() {

        Flight first = createFlight("RO101", 10, 0);
        Flight second = createFlight("RO101", 10, 30);

        assertFalse(
                scheduler.hasScheduleConflict(second, List.of(first))
        );
    }

    @Test
    void shouldFindFlightsWithinTimeRange() {

        Flight first = createFlight("RO101", 10, 0);
        Flight second = createFlight("RO102", 12, 0);
        Flight third = createFlight("RO103", 14, 0);

        List<Flight> result = scheduler.getFlightsInTimeRange(
                List.of(first, second, third),
                LocalDateTime.of(2027, 1, 15, 11, 0),
                LocalDateTime.of(2027, 1, 15, 14, 0)
        );

        assertEquals(1, result.size());
        assertEquals("RO102", result.get(0).getFlightNumber());
    }

    private Flight createFlight(String number, int hour, int minute) {

        return new Flight(
                number,
                "TAROM",
                "Timisoara",
                "Bucharest",
                LocalDateTime.of(2027, 1, 15, hour, minute)
        );
    }
}