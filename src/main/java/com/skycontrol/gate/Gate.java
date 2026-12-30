package com.skycontrol.gate;

public class Gate {

    private final String gateId;
    private final String terminal;
    private final int capacity;
    private boolean available;

    public Gate(String gateId, String terminal, int capacity) {

        if (gateId == null || gateId.isBlank()) {
            throw new IllegalArgumentException("Gate ID is required.");
        }

        if (terminal == null || terminal.isBlank()) {
            throw new IllegalArgumentException("Terminal is required.");
        }

        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive.");
        }

        this.gateId = gateId;
        this.terminal = terminal;
        this.capacity = capacity;
        this.available = true;
    }

    public String getGateId() {
        return gateId;
    }

    public String getTerminal() {
        return terminal;
    }

    public int getCapacity() {
        return capacity;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    @Override
    public String toString() {
        return "Gate{" +
                "gateId='" + gateId + '\'' +
                ", terminal='" + terminal + '\'' +
                ", capacity=" + capacity +
                ", available=" + available +
                '}';
    }
}