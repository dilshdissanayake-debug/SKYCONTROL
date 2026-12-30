package com.skycontrol.incident;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class IncidentServiceImpl implements IncidentService {

    private final Map<String, Incident> incidents = new LinkedHashMap<>();

    @Override
    public void reportIncident(Incident incident) {
        if (incident == null) {
            throw new IllegalArgumentException("Incident cannot be null.");
        }

        if (incidents.containsKey(incident.getIncidentId())) {
            throw new IllegalArgumentException(
                    "Incident already exists: " + incident.getIncidentId());
        }

        incidents.put(incident.getIncidentId(), incident);
    }

    @Override
    public Optional<Incident> findIncident(String incidentId) {
        return Optional.ofNullable(incidents.get(incidentId));
    }

    @Override
    public List<Incident> getAllIncidents() {
        return new ArrayList<>(incidents.values());
    }

    @Override
    public List<Incident> getUnresolvedIncidents() {
        return incidents.values()
                .stream()
                .filter(incident ->
                        incident.getStatus() != IncidentStatus.RESOLVED)
                .toList();
    }

    @Override
    public void updateIncidentStatus(String incidentId, IncidentStatus status) {
        Incident incident = incidents.get(incidentId);

        if (incident == null) {
            throw new IllegalArgumentException(
                    "Incident not found: " + incidentId);
        }

        incident.updateStatus(status);
    }

    @Override
    public void resolveIncident(String incidentId) {
        updateIncidentStatus(incidentId, IncidentStatus.RESOLVED);
    }
}