
package com.skycontrol;

import com.skycontrol.baggage.*;
import com.skycontrol.core.ComponentManager;
import com.skycontrol.core.ComponentRegistry;
import com.skycontrol.flight.*;
import com.skycontrol.gate.*;
import com.skycontrol.scheduling.*;
import com.skycontrol.staff.*;
import com.skycontrol.incident.*;

import java.time.LocalDateTime;

public class AirportSystem {

    private final ComponentRegistry registry;
    private final ComponentManager manager;

    private final FlightManagementComponent flightComponent;
    private final GateManagementComponent gateComponent;
    private final BaggageManagementComponent baggageComponent;
    private final FlightSchedulingComponent schedulingComponent;
    private final StaffManagementComponent staffComponent;
    private final IncidentManagementComponent incidentComponent;

    private boolean started;

    public AirportSystem() {

        registry = new ComponentRegistry();



        gateComponent =
                new GateManagementComponent(new GateAssignmentServiceImpl());

        baggageComponent =
                new BaggageManagementComponent(new BaggageServiceImpl());

        FlightSchedulingService scheduler =
                new StandardFlightScheduler();

        schedulingComponent =
                new FlightSchedulingComponent(scheduler);

        flightComponent =
                new FlightManagementComponent(
                        new FlightServiceImpl(scheduler)
                );

        staffComponent =
                new StaffManagementComponent(new StaffServiceImpl());

        incidentComponent =
                new IncidentManagementComponent(new IncidentServiceImpl());

        registry.register(flightComponent);
        registry.register(gateComponent);
        registry.register(baggageComponent);
        registry.register(schedulingComponent);
        registry.register(staffComponent);
        registry.register(incidentComponent);

        manager = new ComponentManager(registry);
        started = false;
    }

    public void start() {

        if (started) {
            throw new IllegalStateException(
                    "SKYCONTROL is already running."
            );
        }

        manager.startAll();
        started = true;

        loadDemoData();
    }

    private void loadDemoData() {

        LocalDateTime baseTime = LocalDateTime.now().plusHours(2);

        // Flight records
        FlightService flightService = getFlightService();

        Flight flight1 = new Flight(
                "SKY101",
                "SriLankan Airlines",
                "Colombo",
                "Timisoara",
                baseTime
        );

        Flight flight2 = new Flight(
                "SKY202",
                "Lufthansa",
                "Frankfurt",
                "Timisoara",
                baseTime.plusHours(1)
        );

        flightService.registerFlight(flight1);
        flightService.registerFlight(flight2);

        // Gate records
        GateAssignmentService gateService = getGateService();

        gateService.registerGate(
                new Gate("G01", "Terminal A", 180)
        );

        gateService.registerGate(
                new Gate("G02", "Terminal B", 150)
        );

        gateService.assignGate(
                "SKY101",
                baseTime,
                baseTime.plusHours(2)
        );

        gateService.assignGate(
                "SKY202",
                baseTime.plusHours(1),
                baseTime.plusHours(3)
        );

        // Baggage records
        BaggageService baggageService = getBaggageService();

        baggageService.registerBaggage(
                new Baggage("BAG001", "SKY101", "John Smith", 18.5)
        );

        baggageService.registerBaggage(
                new Baggage("BAG002", "SKY101", "Emma Wilson", 22.0)
        );

        baggageService.registerBaggage(
                new Baggage("BAG003", "SKY202", "David Brown", 16.0)
        );

        // Staff records
        StaffService staffService = getStaffService();

        staffService.registerStaff(
                new StaffMember("ST001", "Michael Perera", StaffRole.PILOT)
        );

        staffService.registerStaff(
                new StaffMember("ST002", "Sarah Wilson", StaffRole.CABIN_CREW)
        );

        staffService.registerStaff(
                new StaffMember("ST003", "David Fernando", StaffRole.BAGGAGE_HANDLER)
        );

        staffService.registerStaff(
                new StaffMember("ST004", "Emma Brown", StaffRole.SECURITY)
        );

        staffService.assignStaffToFlight("ST001", "SKY101");
        staffService.assignStaffToFlight("ST002", "SKY101");
        staffService.assignStaffToFlight("ST003", "SKY202");

        // Incident records
        IncidentService incidentService = getIncidentService();

        Incident incident = new Incident(
                "INC001",
                "Unattended Baggage",
                "Suspicious unattended baggage reported near the departure area.",
                "Terminal A - Gate G01",
                IncidentSeverity.HIGH,
                LocalDateTime.now()
        );

        incidentService.reportIncident(incident);

        incidentService.updateIncidentStatus(
                "INC001",
                IncidentStatus.INVESTIGATING
        );
    }

    public FlightService getFlightService() {
        ensureStarted();
        return flightComponent.getFlightService();
    }

    public GateAssignmentService getGateService() {
        ensureStarted();
        return gateComponent.getGateAssignmentService();
    }

    public BaggageService getBaggageService() {
        ensureStarted();
        return baggageComponent.getBaggageService();
    }

    public FlightSchedulingService getSchedulingService() {
        ensureStarted();
        return schedulingComponent.getSchedulingService();
    }

    public StaffService getStaffService() {
        ensureStarted();
        return staffComponent.getStaffService();
    }

    public IncidentService getIncidentService() {
        ensureStarted();
        return incidentComponent.getIncidentService();
    }

    public int getComponentCount() {
        return registry.size();
    }

    public void stop() {

        if (started) {
            manager.stopAll();
            started = false;
        }
    }

    private void ensureStarted() {

        if (!started) {
            throw new IllegalStateException(
                    "Start SKYCONTROL before accessing its services."
            );
        }
    }
}
