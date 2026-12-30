package com.skycontrol.incident;

import java.time.LocalDateTime;

public class Incident {

    private final String incidentId;
    private final String title;
    private final String description;
    private final String location;
    private final IncidentSeverity severity;
    private final LocalDateTime reportedAt;

    private IncidentStatus status;
    private LocalDateTime resolvedAt;

    public Incident(
            String incidentId,
            String title,
            String description,
            String location,
            IncidentSeverity severity,
            LocalDateTime reportedAt) {

        if (incidentId == null || incidentId.isBlank()) {
            throw new IllegalArgumentException("Incident ID cannot be empty.");
        }
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Incident title cannot be empty.");
        }
        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("Incident description cannot be empty.");
        }
        if (location == null || location.isBlank()) {
            throw new IllegalArgumentException("Incident location cannot be empty.");
        }
        if (severity == null) {
            throw new IllegalArgumentException("Incident severity cannot be null.");
        }
        if (reportedAt == null) {
            throw new IllegalArgumentException("Reported time cannot be null.");
        }

        this.incidentId = incidentId;
        this.title = title;
        this.description = description;
        this.location = location;
        this.severity = severity;
        this.reportedAt = reportedAt;
        this.status = IncidentStatus.REPORTED;
    }

    public String getIncidentId() {
        return incidentId;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getLocation() {
        return location;
    }

    public IncidentSeverity getSeverity() {
        return severity;
    }

    public LocalDateTime getReportedAt() {
        return reportedAt;
    }

    public IncidentStatus getStatus() {
        return status;
    }

    public LocalDateTime getResolvedAt() {
        return resolvedAt;
    }

    public void updateStatus(IncidentStatus status) {
        if (status == null) {
            throw new IllegalArgumentException("Incident status cannot be null.");
        }

        this.status = status;

        if (status == IncidentStatus.RESOLVED) {
            this.resolvedAt = LocalDateTime.now();
        } else {
            this.resolvedAt = null;
        }
    }

    @Override
    public String toString() {
        return "Incident{" +
                "incidentId='" + incidentId + '\'' +
                ", title='" + title + '\'' +
                ", location='" + location + '\'' +
                ", severity=" + severity +
                ", status=" + status +
                '}';
    }
}