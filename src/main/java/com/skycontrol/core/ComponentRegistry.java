package com.skycontrol.core;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;

public class ComponentRegistry {

    private final Map<String, Component> components = new LinkedHashMap<>();

    public void register(Component component) {
        if (component == null) {
            throw new IllegalArgumentException("Component cannot be null.");
        }

        String name = component.getName();

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Component name cannot be empty.");
        }

        if (components.containsKey(name)) {
            throw new IllegalArgumentException(
                    "Component already registered: " + name
            );
        }

        components.put(name, component);
    }

    public Optional<Component> find(String name) {
        return Optional.ofNullable(components.get(name));
    }

    public Collection<Component> getAllComponents() {
        return java.util.Collections.unmodifiableCollection(
                components.values()
        );
    }

    public void unregister(String name) {
        components.remove(name);
    }

    public int size() {
        return components.size();
    }
}