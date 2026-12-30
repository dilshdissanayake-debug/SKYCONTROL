package com.skycontrol.gate;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class GateAssignmentServiceTest {

    private GateAssignmentService gateService;

    private final LocalDateTime baseTime =
            LocalDateTime.of(2027, 1, 15, 10, 0);

    @BeforeEach
    void setUp() {

        gateService = new GateAssignmentServiceImpl();

        gateService.registerGate(new Gate("A01", "Terminal A", 180));
        gateService.registerGate(new Gate("A02", "Terminal A", 150));
    }

    @Test
    void shouldRegisterGate() {
        assertEquals(2, gateService.getAllGates().size());
    }

    @Test
    void shouldAssignAvailableGate() {

        Gate gate = gateService.assignGate(
                "RO101",
                baseTime,
                baseTime.plusHours(2)
        ).orElseThrow();

        assertEquals("A01", gate.getGateId());
    }

    @Test
    void shouldAssignAnotherGateWhenTimeOverlaps() {

        gateService.assignGate(
                "RO101",
                baseTime,
                baseTime.plusHours(2)
        );

        Gate secondGate = gateService.assignGate(
                "RO102",
                baseTime.plusMinutes(30),
                baseTime.plusHours(2)
        ).orElseThrow();

        assertEquals("A02", secondGate.getGateId());
    }

    @Test
    void shouldReuseGateAfterPreviousTimePeriod() {

        gateService.assignGate(
                "RO101",
                baseTime,
                baseTime.plusHours(2)
        );

        Gate secondGate = gateService.assignGate(
                "RO102",
                baseTime.plusHours(2),
                baseTime.plusHours(4)
        ).orElseThrow();

        assertEquals("A01", secondGate.getGateId());
    }

    @Test
    void shouldReleaseGate() {

        gateService.assignGate(
                "RO101",
                baseTime,
                baseTime.plusHours(2)
        );

        gateService.releaseGate("RO101");

        assertTrue(gateService.getAssignedGate("RO101").isEmpty());
    }

    @Test
    void shouldRejectDuplicateGate() {

        assertThrows(
                IllegalArgumentException.class,
                () -> gateService.registerGate(
                        new Gate("A01", "Terminal A", 180)
                )
        );
    }

    @Test
    void shouldRejectInvalidTimeRange() {

        assertThrows(
                IllegalArgumentException.class,
                () -> gateService.assignGate(
                        "RO103",
                        baseTime,
                        baseTime
                )
        );
    }
}