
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

public class SkyControlApplication {

    public static void main(String[] args) {

        System.out.println("======================================");
        System.out.println("       SKYCONTROL AIRPORT SYSTEM");
        System.out.println("======================================");

        ComponentRegistry registry = new ComponentRegistry();

        // Create six management components
        FlightManagementComponent flightComponent =
                new FlightManagementComponent(new FlightServiceImpl());

        GateManagementComponent gateComponent =
                new GateManagementComponent(new GateAssignmentServiceImpl());

        BaggageManagementComponent baggageComponent =
                new BaggageManagementComponent(new BaggageServiceImpl());

        FlightSchedulingComponent schedulingComponent =
                new FlightSchedulingComponent(new StandardFlightScheduler());

        StaffManagementComponent staffComponent =
                new StaffManagementComponent(new StaffServiceImpl());

        IncidentManagementComponent incidentComponent =
                new IncidentManagementComponent(new IncidentServiceImpl());

        // Register components
        registry.register(flightComponent);
        registry.register(gateComponent);
        registry.register(baggageComponent);
        registry.register(schedulingComponent);
        registry.register(staffComponent);
        registry.register(incidentComponent);

        ComponentManager manager = new ComponentManager(registry);
        manager.startAll();

        System.out.println("\n========== AIRPORT OPERATIONS ==========");

        // 1. Flight Management
        FlightService flightService = flightComponent.getFlightService();

        LocalDateTime baseTime = LocalDateTime.now().plusHours(2);

        Flight flight1 = new Flight(
                "SKY101", "SriLankan Airlines",
                "Colombo", "Timisoara", baseTime
        );

        Flight flight2 = new Flight(
                "SKY202", "Lufthansa",
                "Frankfurt", "Timisoara", baseTime.plusHours(1)
        );

        flightService.registerFlight(flight1);
        flightService.registerFlight(flight2);

        System.out.println("\n--- Registered Flights ---");
        flightService.getAllFlights().forEach(System.out::println);

        // 2. Gate Management
        GateAssignmentService gateService =
                gateComponent.getGateAssignmentService();

        gateService.registerGate(new Gate("G01", "Terminal A", 180));
        gateService.registerGate(new Gate("G02", "Terminal B", 150));

        gateService.assignGate(
                "SKY101", baseTime, baseTime.plusHours(2)
        );

        gateService.assignGate(
                "SKY202", baseTime.plusHours(1),
                baseTime.plusHours(3)
        );

        System.out.println("\n--- Gate Assignments ---");

        System.out.println("SKY101 -> " +
                gateService.getAssignedGate("SKY101")
                        .map(Gate::getGateId).orElse("Not assigned"));

        System.out.println("SKY202 -> " +
                gateService.getAssignedGate("SKY202")
                        .map(Gate::getGateId).orElse("Not assigned"));

        // 3. Baggage Management
        BaggageService baggageService =
                baggageComponent.getBaggageService();

        baggageService.registerBaggage(
                new Baggage("BAG001", "SKY101", "John Smith", 18.5)
        );

        baggageService.registerBaggage(
                new Baggage("BAG002", "SKY101", "Emma Wilson", 22.0)
        );

        baggageService.registerBaggage(
                new Baggage("BAG003", "SKY202", "David Brown", 16.0)
        );

        System.out.println("\n--- Registered Baggage ---");
        baggageService.getAllBaggage().forEach(System.out::println);

        // 4. Flight Scheduling
        FlightSchedulingService schedulingService =
                schedulingComponent.getSchedulingService();

        Flight conflictingFlight = new Flight(
                "SKY303", "Qatar Airways",
                "Doha", "Timisoara", baseTime.plusHours(1)
        );

        boolean conflict = schedulingService.hasScheduleConflict(
                conflictingFlight,
                flightService.getAllFlights()
        );

        System.out.println("\n--- Scheduling Analysis ---");
        System.out.println("Proposed flight: " +
                conflictingFlight.getFlightNumber());
        System.out.println("Schedule conflict detected: " + conflict);

        // 5. Staff Management
        StaffService staffService = staffComponent.getStaffService();

        staffService.registerStaff(
                new StaffMember("ST001", "Michael Perera", StaffRole.PILOT)
        );

        staffService.registerStaff(
                new StaffMember("ST002", "Sarah Wilson", StaffRole.CABIN_CREW)
        );

        staffService.registerStaff(
                new StaffMember("ST003", "David Fernando",
                        StaffRole.BAGGAGE_HANDLER)
        );

        staffService.registerStaff(
                new StaffMember("ST004", "Emma Brown", StaffRole.SECURITY)
        );

        staffService.assignStaffToFlight("ST001", "SKY101");
        staffService.assignStaffToFlight("ST002", "SKY101");
        staffService.assignStaffToFlight("ST003", "SKY202");

        System.out.println("\n--- Staff Management ---");
        staffService.getAllStaff().forEach(System.out::println);

        System.out.println("\nStaff assigned to SKY101:");

        staffService.getStaffAssignedToFlight("SKY101")
                .forEach(staff ->
                        System.out.println(
                                staff.getName() + " - " + staff.getRole()
                        )
                );

        // 6. Incident Management
        IncidentService incidentService =
                incidentComponent.getIncidentService();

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

        System.out.println("\n--- INCIDENT MANAGEMENT ---");

        System.out.println("Reported Incident:");
        System.out.println(
                incidentService.findIncident("INC001").orElseThrow()
        );

        System.out.println("Incident ID: " + incident.getIncidentId());
        System.out.println("Title: " + incident.getTitle());
        System.out.println("Location: " + incident.getLocation());
        System.out.println("Severity: " + incident.getSeverity());
        System.out.println("Status: " + incident.getStatus());

        System.out.println("\nUnresolved Incidents:");
        incidentService.getUnresolvedIncidents()
                .forEach(System.out::println);

        // Final summary
        System.out.println("\n======================================");
        System.out.println("SKYCONTROL DEMONSTRATION COMPLETED");
        System.out.println("Registered components: " + registry.size());
        System.out.println("Registered flights: " +
                flightService.getAllFlights().size());
        System.out.println("Registered baggage items: " +
                baggageService.getAllBaggage().size());
        System.out.println("Registered staff: " +
                staffService.getAllStaff().size());
        System.out.println("======================================");

        // Shutdown handling
        Runtime.getRuntime().addShutdownHook(
                new Thread(() -> {
                    System.out.println("\nShutting down SKYCONTROL...");
                    manager.stopAll();
                    System.out.println("SKYCONTROL stopped successfully.");
                })
        );
    }
}
