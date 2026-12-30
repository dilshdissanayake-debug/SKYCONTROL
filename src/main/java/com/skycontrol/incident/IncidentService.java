package com.skycontrol.incident;

import java.util.List;
import java.util.Optional;

public interface IncidentService {

    void reportIncident(Incident incident);

    Optional<Incident> findIncident(String incidentId);

    List<Incident> getAllIncidents();

    List<Incident> getUnresolvedIncidents();

    void updateIncidentStatus(String incidentId, IncidentStatus status);

    void resolveIncident(String incidentId);
}