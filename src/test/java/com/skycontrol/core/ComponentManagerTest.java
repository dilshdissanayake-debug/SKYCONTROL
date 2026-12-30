package com.skycontrol.core;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ComponentManagerTest {

    static class TestComponent implements Component {

        private final String name;
        private final List<String> events;

        TestComponent(String name, List<String> events) {
            this.name = name;
            this.events = events;
        }

        @Override
        public String getName() {
            return name;
        }

        @Override
        public void start() {
            events.add("START-" + name);
        }

        @Override
        public void stop() {
            events.add("STOP-" + name);
        }
    }

    @Test
    void shouldStartAndStopComponentsInCorrectOrder() {
        ComponentRegistry registry = new ComponentRegistry();
        List<String> events = new ArrayList<>();

        registry.register(new TestComponent("Flight", events));
        registry.register(new TestComponent("Baggage", events));

        ComponentManager manager = new ComponentManager(registry);

        manager.startAll();
        manager.stopAll();

        assertEquals(
                List.of(
                        "START-Flight",
                        "START-Baggage",
                        "STOP-Baggage",
                        "STOP-Flight"
                ),
                events
        );
    }

    @Test
    void shouldRejectNullRegistry() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new ComponentManager(null)
        );
    }
}