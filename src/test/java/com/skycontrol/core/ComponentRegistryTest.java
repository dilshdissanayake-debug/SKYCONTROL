package com.skycontrol.core;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ComponentRegistryTest {

    static class TestComponent implements Component {

        private final String name;

        TestComponent(String name) {
            this.name = name;
        }

        @Override
        public String getName() {
            return name;
        }

        @Override
        public void start() {
        }

        @Override
        public void stop() {
        }
    }

    @Test
    void shouldRegisterComponent() {
        ComponentRegistry registry = new ComponentRegistry();

        registry.register(new TestComponent("Flight"));

        assertEquals(1, registry.size());
        assertTrue(registry.find("Flight").isPresent());
    }

    @Test
    void shouldRejectDuplicateComponent() {
        ComponentRegistry registry = new ComponentRegistry();

        registry.register(new TestComponent("Flight"));

        assertThrows(
                IllegalArgumentException.class,
                () -> registry.register(new TestComponent("Flight"))
        );
    }

    @Test
    void shouldUnregisterComponent() {
        ComponentRegistry registry = new ComponentRegistry();

        registry.register(new TestComponent("Flight"));
        registry.unregister("Flight");

        assertEquals(0, registry.size());
        assertTrue(registry.find("Flight").isEmpty());
    }

    @Test
    void shouldRejectNullComponent() {
        ComponentRegistry registry = new ComponentRegistry();

        assertThrows(
                IllegalArgumentException.class,
                () -> registry.register(null)
        );
    }
}