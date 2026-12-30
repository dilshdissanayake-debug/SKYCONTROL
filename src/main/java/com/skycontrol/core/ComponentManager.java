package com.skycontrol.core;

import java.util.ArrayList;
import java.util.List;

public class ComponentManager {

    private final ComponentRegistry registry;
    private final List<Component> startedComponents = new ArrayList<>();

    public ComponentManager(ComponentRegistry registry) {
        if (registry == null) {
            throw new IllegalArgumentException(
                    "Component registry cannot be null."
            );
        }

        this.registry = registry;
    }

    public void startAll() {
        if (!startedComponents.isEmpty()) {
            throw new IllegalStateException(
                    "Components have already been started."
            );
        }

        try {
            for (Component component : registry.getAllComponents()) {
                component.start();
                startedComponents.add(component);
            }
        } catch (RuntimeException exception) {
            stopStartedComponents();
            throw exception;
        }
    }

    public void stopAll() {
        stopStartedComponents();
    }

    private void stopStartedComponents() {
        for (int i = startedComponents.size() - 1; i >= 0; i--) {
            startedComponents.get(i).stop();
        }

        startedComponents.clear();
    }
}