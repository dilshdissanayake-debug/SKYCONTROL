package com.skycontrol.incident;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class IncidentServiceTest {

    private IncidentService incidentService;

    @BeforeEach
    void setUp() {
        incidentService = new IncidentServiceImpl();
    }

    private Incident createIncident(String id) {
        return new Incident(
                id,
                "Baggage conveyor failure",
                "The baggage conveyor has stopped working.",
                "Terminal 1",
                IncidentSeverity.HIGH,
                LocalDateTime.now()
        );
    }

    @Test
    void shouldReportIncident() {
        Incident incident = createIncident("INC001");

        incidentService.reportIncident(incident);

        assertTrue(incidentService.findIncident("INC001").isPresent());
    }

    @Test
    void shouldRejectDuplicateIncident() {
        incidentService.reportIncident(createIncident("INC001"));

        assertThrows(IllegalArgumentException.class,
                () -> incidentService.reportIncident(createIncident("INC001")));
    }

    @Test
    void shouldUpdateIncidentStatus() {
        incidentService.reportIncident(createIncident("INC001"));

        incidentService.updateIncidentStatus(
                "INC001", IncidentStatus.INVESTIGATING);

        assertEquals(
                IncidentStatus.INVESTIGATING,
                incidentService.findIncident("INC001").orElseThrow().getStatus()
        );
    }

    @Test
    void shouldResolveIncident() {
        incidentService.reportIncident(createIncident("INC001"));

        incidentService.resolveIncident("INC001");

        Incident incident = incidentService.findIncident("INC001").orElseThrow();

        assertEquals(IncidentStatus.RESOLVED, incident.getStatus());
        assertNotNull(incident.getResolvedAt());
    }

    @Test
    void shouldReturnOnlyUnresolvedIncidents() {
        incidentService.reportIncident(createIncident("INC001"));
        incidentService.reportIncident(createIncident("INC002"));

        incidentService.resolveIncident("INC001");

        List<Incident> unresolved = incidentService.getUnresolvedIncidents();

        assertEquals(1, unresolved.size());
        assertEquals("INC002", unresolved.get(0).getIncidentId());
    }

    @Test
    void shouldRejectIncidentWithBlankTitle() {
        assertThrows(IllegalArgumentException.class, () ->
                new Incident(
                        "INC003",
                        " ",
                        "Test description",
                        "Terminal 2",
                        IncidentSeverity.MEDIUM,
                        LocalDateTime.now()
                )
        );
    }

    @Test
    void shouldRejectNullIncidentStatus() {
        Incident incident = createIncident("INC004");

        assertThrows(IllegalArgumentException.class,
                () -> incident.updateStatus(null));
    }
}