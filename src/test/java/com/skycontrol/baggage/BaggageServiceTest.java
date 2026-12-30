package com.skycontrol.baggage;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BaggageServiceTest {

    private BaggageService baggageService;

    @BeforeEach
    void setUp() {
        baggageService = new BaggageServiceImpl();
    }

    @Test
    void shouldRegisterBaggage() {

        baggageService.registerBaggage(createBaggage("BG001"));

        assertTrue(baggageService.findBaggage("BG001").isPresent());
    }

    @Test
    void shouldRejectDuplicateBaggage() {

        baggageService.registerBaggage(createBaggage("BG001"));

        assertThrows(
                IllegalArgumentException.class,
                () -> baggageService.registerBaggage(createBaggage("BG001"))
        );
    }

    @Test
    void shouldUpdateBaggageStatus() {

        baggageService.registerBaggage(createBaggage("BG001"));

        baggageService.updateBaggageStatus(
                "BG001",
                BaggageStatus.CHECKED_IN
        );

        assertEquals(
                BaggageStatus.CHECKED_IN,
                baggageService.findBaggage("BG001").orElseThrow().getStatus()
        );
    }

    @Test
    void shouldFindBaggageByFlight() {

        baggageService.registerBaggage(createBaggage("BG001"));
        baggageService.registerBaggage(createBaggage("BG002"));

        assertEquals(
                2,
                baggageService.getBaggageByFlight("RO101").size()
        );
    }

    @Test
    void shouldRejectInvalidWeight() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new Baggage(
                        "BG003",
                        "RO101",
                        "John Smith",
                        -5
                )
        );
    }

    private Baggage createBaggage(String id) {

        return new Baggage(
                id,
                "RO101",
                "John Smith",
                18.5
        );
    }
}