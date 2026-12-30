package com.skycontrol.gate;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class GateAssignmentServiceImpl implements GateAssignmentService {

    private final Map<String, Gate> gates = new LinkedHashMap<>();

    private final Map<String, Assignment> assignments =
            new LinkedHashMap<>();

    @Override
    public void registerGate(Gate gate) {

        if (gate == null) {
            throw new IllegalArgumentException("Gate cannot be null.");
        }

        if (gates.containsKey(gate.getGateId())) {
            throw new IllegalArgumentException(
                    "Gate already registered: " + gate.getGateId()
            );
        }

        gates.put(gate.getGateId(), gate);
    }

    @Override
    public Optional<Gate> assignGate(
            String flightNumber,
            LocalDateTime startTime,
            LocalDateTime endTime) {

        if (flightNumber == null || flightNumber.isBlank()) {
            throw new IllegalArgumentException("Flight number is required.");
        }

        if (startTime == null || endTime == null ||
                !startTime.isBefore(endTime)) {
            throw new IllegalArgumentException("Invalid occupancy period.");
        }

        if (assignments.containsKey(flightNumber)) {
            throw new IllegalStateException(
                    "Flight already has a gate assignment."
            );
        }

        for (Gate gate : gates.values()) {

            boolean conflict = assignments.values().stream()
                    .anyMatch(assignment ->
                            assignment.gateId.equals(gate.getGateId())
                                    && startTime.isBefore(assignment.endTime)
                                    && assignment.startTime.isBefore(endTime)
                    );

            if (!conflict) {

                Assignment assignment = new Assignment(
                        flightNumber,
                        gate.getGateId(),
                        startTime,
                        endTime
                );

                assignments.put(flightNumber, assignment);

                System.out.println(
                        "Gate " + gate.getGateId() +
                                " assigned to flight " + flightNumber
                );

                return Optional.of(gate);
            }
        }

        System.out.println(
                "No suitable gate available for " + flightNumber
        );

        return Optional.empty();
    }

    @Override
    public void releaseGate(String flightNumber) {

        if (assignments.remove(flightNumber) == null) {
            throw new IllegalArgumentException(
                    "No gate assignment found for flight " + flightNumber
            );
        }
    }

    @Override
    public List<Gate> getAllGates() {
        return new ArrayList<>(gates.values());
    }

    @Override
    public Optional<Gate> getAssignedGate(String flightNumber) {

        Assignment assignment = assignments.get(flightNumber);

        if (assignment == null) {
            return Optional.empty();
        }

        return Optional.ofNullable(gates.get(assignment.gateId));
    }

    private static class Assignment {

        private final String flightNumber;
        private final String gateId;
        private final LocalDateTime startTime;
        private final LocalDateTime endTime;

        private Assignment(
                String flightNumber,
                String gateId,
                LocalDateTime startTime,
                LocalDateTime endTime) {

            this.flightNumber = flightNumber;
            this.gateId = gateId;
            this.startTime = startTime;
            this.endTime = endTime;
        }
    }
}