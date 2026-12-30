
package com.skycontrol.ui;

import com.skycontrol.AirportSystem;
import com.skycontrol.incident.Incident;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

import java.util.List;

public class DashboardApplication extends Application {

    private AirportSystem airportSystem;

    private BorderPane root;
    private VBox sidebar;
    private VBox content;

    @Override
    public void start(Stage stage) {

        airportSystem = new AirportSystem();
        airportSystem.start();

        root = new BorderPane();
        root.setStyle("-fx-background-color: #F3F6FA;");

        createSidebar();
        createDashboard();

        root.setLeft(sidebar);
        root.setCenter(content);

        Scene scene = new Scene(root, 1200, 750);

        stage.setTitle("SKYCONTROL - Airport Operations System");
        stage.setScene(scene);
        stage.setMinWidth(1000);
        stage.setMinHeight(650);

        stage.setOnCloseRequest(event -> airportSystem.stop());

        stage.show();
    }

    private void createSidebar() {

        sidebar = new VBox(18);
        sidebar.setPadding(new Insets(30, 20, 30, 20));
        sidebar.setPrefWidth(230);
        sidebar.setStyle("-fx-background-color: #14213D;");

        Label logo = new Label("SKYCONTROL");
        logo.setStyle(
                "-fx-text-fill: white;" +
                        "-fx-font-size: 23px;" +
                        "-fx-font-weight: bold;"
        );

        Label subtitle = new Label("AIRPORT MANAGEMENT");
        subtitle.setStyle(
                "-fx-text-fill: #AAB7CF;" +
                        "-fx-font-size: 10px;"
        );

        sidebar.getChildren().addAll(
                logo,
                subtitle,
                createMenuButton("Dashboard"),
                createMenuButton("Flight Management"),
                createMenuButton("Gate Management"),
                createMenuButton("Baggage Management"),
                createMenuButton("Staff Management"),
                createMenuButton("Incident Management")
        );
    }


    private Button createMenuButton(String text) {

        Button button = new Button(text);
        button.setMaxWidth(Double.MAX_VALUE);
        button.setAlignment(Pos.CENTER_LEFT);
        button.setPadding(new Insets(12, 10, 12, 10));

        button.setStyle(
                "-fx-background-color: transparent;" +
                        "-fx-text-fill: #E8EDF5;" +
                        "-fx-font-size: 13px;" +
                        "-fx-cursor: hand;"
        );

        button.setOnAction(event -> {

            switch (text) {

                case "Dashboard":
                    createDashboard();
                    break;

                case "Flight Management":
                    showModulePage(
                            "Flight Management",
                            "Manage airport flights and flight information."
                    );
                    break;

                case "Gate Management":
                    showModulePage(
                            "Gate Management",
                            "Manage airport gates and flight gate assignments."
                    );
                    break;

                case "Baggage Management":
                    showModulePage(
                            "Baggage Management",
                            "Monitor and manage passenger baggage."
                    );
                    break;

                case "Staff Management":
                    showModulePage(
                            "Staff Management",
                            "Manage airport staff and flight assignments."
                    );
                    break;

                case "Incident Management":
                    showModulePage(
                            "Incident Management",
                            "Monitor and manage airport incidents."
                    );
                    break;
            }
        });

        return button;
    }


    private void showModulePage(String title, String description) {

        content = new VBox(20);
        content.setPadding(new Insets(35));

        Label heading = new Label(title);
        heading.setStyle(
                "-fx-font-size: 27px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-text-fill: #14213D;"
        );

        Label details = new Label(description);
        details.setStyle(
                "-fx-font-size: 14px;" +
                        "-fx-text-fill: #64748B;"
        );

        content.getChildren().addAll(heading, details);

        if (title.equals("Flight Management")) {

            Label sectionTitle = new Label("Registered Flights");
            sectionTitle.setStyle(
                    "-fx-font-size: 18px;" +
                            "-fx-font-weight: bold;" +
                            "-fx-text-fill: #14213D;"
            );

            content.getChildren().add(sectionTitle);

            airportSystem.getFlightService()
                    .getAllFlights()
                    .forEach(flight -> {

                        VBox flightCard = new VBox(8);
                        flightCard.setPadding(new Insets(18));

                        flightCard.setStyle(
                                "-fx-background-color: white;" +
                                        "-fx-background-radius: 10;" +
                                        "-fx-border-color: #E2E8F0;" +
                                        "-fx-border-radius: 10;"
                        );

                        Label flightNumber = new Label(
                                flight.getFlightNumber()
                        );

                        flightNumber.setStyle(
                                "-fx-font-size: 17px;" +
                                        "-fx-font-weight: bold;" +
                                        "-fx-text-fill: #14213D;"
                        );

                        Label airline = new Label(
                                "Airline: " + flight.getAirline()
                        );

                        Label route = new Label(
                                "Route: " + flight.getOrigin() +
                                        " → " + flight.getDestination()
                        );

                        Label status = new Label(
                                "Status: " + flight.getStatus()
                        );

                        Label time = new Label(
                                "Scheduled: " + flight.getScheduledTime()
                        );

                        flightCard.getChildren().addAll(
                                flightNumber,
                                airline,
                                route,
                                status,
                                time
                        );

                        content.getChildren().add(flightCard);
                    });
        }

        if (title.equals("Gate Management")) {

            Label sectionTitle = new Label("Registered Airport Gates");
            sectionTitle.setStyle(
                    "-fx-font-size: 18px;" +
                            "-fx-font-weight: bold;" +
                            "-fx-text-fill: #14213D;"
            );

            content.getChildren().add(sectionTitle);

            airportSystem.getGateService()
                    .getAllGates()
                    .forEach(gate -> {

                        VBox gateCard = new VBox(8);
                        gateCard.setPadding(new Insets(18));

                        gateCard.setStyle(
                                "-fx-background-color: white;" +
                                        "-fx-background-radius: 10;" +
                                        "-fx-border-color: #E2E8F0;" +
                                        "-fx-border-radius: 10;"
                        );

                        Label gateName = new Label(
                                "Gate " + gate.getGateId()
                        );

                        gateName.setStyle(
                                "-fx-font-size: 17px;" +
                                        "-fx-font-weight: bold;" +
                                        "-fx-text-fill: #14213D;"
                        );

                        Label terminal = new Label(
                                "Terminal: " + gate.getTerminal()
                        );

                        Label capacity = new Label(
                                "Capacity: " + gate.getCapacity()
                        );

                        Label assignedFlight = new Label(
                                "Assigned Flight: " +
                                        airportSystem.getFlightService()
                                                .getAllFlights()
                                                .stream()
                                                .filter(flight ->
                                                        airportSystem.getGateService()
                                                                .getAssignedGate(
                                                                        flight.getFlightNumber()
                                                                )
                                                                .map(assignedGate ->
                                                                        assignedGate.getGateId()
                                                                                .equals(gate.getGateId())
                                                                )
                                                                .orElse(false)
                                                )
                                                .map(flight -> flight.getFlightNumber())
                                                .findFirst()
                                                .orElse("No flight assigned")
                        );

                        gateCard.getChildren().addAll(
                                gateName,
                                terminal,
                                capacity,
                                assignedFlight
                        );

                        content.getChildren().add(gateCard);
                    });
        }


        if (title.equals("Baggage Management")) {

            Label sectionTitle = new Label("Registered Baggage");
            sectionTitle.setStyle(
                    "-fx-font-size: 18px;" +
                            "-fx-font-weight: bold;" +
                            "-fx-text-fill: #14213D;"
            );

            content.getChildren().add(sectionTitle);

            airportSystem.getBaggageService()
                    .getAllBaggage()
                    .forEach(baggage -> {

                        VBox baggageCard = new VBox(8);
                        baggageCard.setPadding(new Insets(18));

                        baggageCard.setStyle(
                                "-fx-background-color: white;" +
                                        "-fx-background-radius: 10;" +
                                        "-fx-border-color: #E2E8F0;" +
                                        "-fx-border-radius: 10;"
                        );

                        Label baggageId = new Label(
                                "Baggage ID: " + baggage.getBaggageId()
                        );

                        baggageId.setStyle(
                                "-fx-font-size: 17px;" +
                                        "-fx-font-weight: bold;" +
                                        "-fx-text-fill: #14213D;"
                        );

                        Label passenger = new Label(
                                "Passenger: " + baggage.getPassengerName()
                        );

                        Label flight = new Label(
                                "Flight: " + baggage.getFlightNumber()
                        );

                        Label weight = new Label(
                                "Weight: " + baggage.getWeight() + " kg"
                        );

                        Label status = new Label(
                                "Status: " + baggage.getStatus()
                        );

                        baggageCard.getChildren().addAll(
                                baggageId,
                                passenger,
                                flight,
                                weight,
                                status
                        );

                        content.getChildren().add(baggageCard);
                    });
        }


        root.setCenter(content);
    }



    private void createDashboard() {

        content = new VBox(25);
        content.setPadding(new Insets(35));

        Label heading = new Label("Airport Operations Dashboard");
        heading.setStyle(
                "-fx-font-size: 27px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-text-fill: #14213D;"
        );

        Label description = new Label(
                "Live overview from the SKYCONTROL component services"
        );
        description.setStyle(
                "-fx-font-size: 13px;" +
                        "-fx-text-fill: #64748B;"
        );

        GridPane statsGrid = new GridPane();
        statsGrid.setHgap(18);
        statsGrid.setVgap(18);

        int flightCount =
                airportSystem.getFlightService().getAllFlights().size();

        int gateCount =
                airportSystem.getGateService().getAllGates().size();

        int baggageCount =
                airportSystem.getBaggageService().getAllBaggage().size();

        int staffCount =
                airportSystem.getStaffService().getAllStaff().size();

        statsGrid.add(createStatCard(
                "TOTAL FLIGHTS",
                String.valueOf(flightCount),
                "Registered flights"
        ), 0, 0);

        statsGrid.add(createStatCard(
                "REGISTERED GATES",
                String.valueOf(gateCount),
                "Airport gates"
        ), 1, 0);

        statsGrid.add(createStatCard(
                "BAGGAGE ITEMS",
                String.valueOf(baggageCount),
                "Registered baggage"
        ), 0, 1);

        statsGrid.add(createStatCard(
                "STAFF MEMBERS",
                String.valueOf(staffCount),
                "Registered employees"
        ), 1, 1);

        VBox incidentSection = createIncidentSection();

        Label componentStatus = new Label(
                "System components running: " +
                        airportSystem.getComponentCount()
        );

        componentStatus.setStyle(
                "-fx-font-size: 13px;" +
                        "-fx-text-fill: #16803C;" +
                        "-fx-font-weight: bold;"
        );

        content.getChildren().addAll(
                heading,
                description,
                statsGrid,
                incidentSection,
                componentStatus
        );
        root.setCenter(content);
    }

    private VBox createStatCard(
            String title,
            String value,
            String description
    ) {

        VBox card = new VBox(12);
        card.setPadding(new Insets(22));
        card.setPrefWidth(400);
        card.setPrefHeight(135);

        card.setStyle(
                "-fx-background-color: white;" +
                        "-fx-background-radius: 12;" +
                        "-fx-border-color: #E2E8F0;" +
                        "-fx-border-radius: 12;"
        );

        Label titleLabel = new Label(title);
        titleLabel.setStyle(
                "-fx-font-size: 12px;" +
                        "-fx-text-fill: #64748B;" +
                        "-fx-font-weight: bold;"
        );

        Label valueLabel = new Label(value);
        valueLabel.setStyle(
                "-fx-font-size: 30px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-text-fill: #14213D;"
        );

        Label descriptionLabel = new Label(description);
        descriptionLabel.setStyle(
                "-fx-font-size: 11px;" +
                        "-fx-text-fill: #94A3B8;"
        );

        card.getChildren().addAll(
                titleLabel,
                valueLabel,
                descriptionLabel
        );

        return card;
    }

    private VBox createIncidentSection() {

        VBox section = new VBox(12);
        section.setPadding(new Insets(22));

        section.setStyle(
                "-fx-background-color: white;" +
                        "-fx-background-radius: 12;" +
                        "-fx-border-color: #E2E8F0;" +
                        "-fx-border-radius: 12;"
        );

        Label heading = new Label("Unresolved Incidents");
        heading.setStyle(
                "-fx-font-size: 17px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-text-fill: #14213D;"
        );

        List<Incident> incidents =
                airportSystem.getIncidentService().getUnresolvedIncidents();

        section.getChildren().add(heading);

        if (incidents.isEmpty()) {

            Label emptyMessage = new Label("No unresolved incidents.");
            emptyMessage.setStyle("-fx-text-fill: #64748B;");

            section.getChildren().add(emptyMessage);

        } else {

            for (Incident incident : incidents) {

                Label incidentTitle = new Label(
                        incident.getIncidentId() + " - " +
                                incident.getTitle()
                );

                incidentTitle.setStyle(
                        "-fx-font-size: 14px;" +
                                "-fx-font-weight: bold;" +
                                "-fx-text-fill: #14213D;"
                );

                Label location = new Label(
                        "Location: " + incident.getLocation()
                );

                Label details = new Label(
                        "Severity: " + incident.getSeverity() +
                                "    Status: " + incident.getStatus()
                );

                location.setStyle("-fx-text-fill: #64748B;");
                details.setStyle("-fx-text-fill: #64748B;");

                VBox incidentCard = new VBox(
                        7,
                        incidentTitle,
                        location,
                        details
                );

                section.getChildren().add(incidentCard);
            }
        }

        return section;
    }

    @Override
    public void stop() {

        if (airportSystem != null) {
            airportSystem.stop();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
