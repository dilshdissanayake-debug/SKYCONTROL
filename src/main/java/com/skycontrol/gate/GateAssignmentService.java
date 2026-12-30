package com.skycontrol.gate;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface GateAssignmentService {

    void registerGate(Gate gate);

    Optional<Gate> assignGate(
            String flightNumber,
            LocalDateTime startTime,
            LocalDateTime endTime
    );

    void releaseGate(String flightNumber);

    List<Gate> getAllGates();

    Optional<Gate> getAssignedGate(String flightNumber);
}