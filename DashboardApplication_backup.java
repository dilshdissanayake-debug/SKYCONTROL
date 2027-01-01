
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
import com.skycontrol.flight.Flight;
import com.skycontrol.flight.FlightStatus;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import java.time.LocalDateTime;
import java.time.LocalTime;

import com.skycontrol.gate.Gate;
import java.time.LocalDate;
import java.util.Optional;

import com.skycontrol.baggage.Baggage;
import com.skycontrol.baggage.BaggageStatus;

import com.skycontrol.staff.StaffMember;
import com.skycontrol.staff.StaffRole;

import com.skycontrol.incident.IncidentSeverity;
import com.skycontrol.incident.IncidentStatus;

import javafx.scene.control.ScrollPane;

import javafx.scene.layout.Region;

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
        root.setLeft(sidebar);

        // createDashboard() sets the scrollable dashboard in the center.
        createDashboard();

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

            Label formTitle = new Label("Register New Flight");
            formTitle.setStyle(
                    "-fx-font-size: 18px;" +
                            "-fx-font-weight: bold;" +
                            "-fx-text-fill: #14213D;"
            );

            TextField flightNumberField = new TextField();
            flightNumberField.setPromptText("Flight Number (e.g. SKY303)");

            TextField airlineField = new TextField();
            airlineField.setPromptText("Airline");

            TextField originField = new TextField();
            originField.setPromptText("Origin");

            TextField destinationField = new TextField();
            destinationField.setPromptText("Destination");

            DatePicker scheduledDatePicker = new DatePicker();
            scheduledDatePicker.setPromptText("Select scheduled date");

            TextField scheduledTimeField = new TextField();
            scheduledTimeField.setPromptText("Time (HH:mm, e.g. 14:30)");

            Button registerButton = new Button("Register Flight");

            registerButton.setStyle(
                    "-fx-background-color: #2563EB;" +
                            "-fx-text-fill: white;" +
                            "-fx-font-weight: bold;" +
                            "-fx-padding: 10 20 10 20;" +
                            "-fx-cursor: hand;"
            );

            Label feedbackLabel = new Label();
            feedbackLabel.setWrapText(true);

            VBox formCard = new VBox(12);
            formCard.setPadding(new Insets(20));
            formCard.setMaxWidth(550);

            formCard.setStyle(
                    "-fx-background-color: white;" +
                            "-fx-background-radius: 10;" +
                            "-fx-border-color: #E2E8F0;" +
                            "-fx-border-radius: 10;"
            );

            formCard.getChildren().addAll(
                    formTitle,
                    flightNumberField,
                    airlineField,
                    originField,
                    destinationField,
                    scheduledDatePicker,
                    scheduledTimeField,
                    registerButton,
                    feedbackLabel
            );

            Label listTitle = new Label("Registered Flights");

            listTitle.setStyle(
                    "-fx-font-size: 18px;" +
                            "-fx-font-weight: bold;" +
                            "-fx-text-fill: #14213D;"
            );

            VBox flightList = new VBox(12);

            final Runnable[] refreshFlightList = new Runnable[1];

            refreshFlightList[0] = () -> {

                flightList.getChildren().clear();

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

                            Label number = new Label(
                                    flight.getFlightNumber()
                            );

                            number.setStyle(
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

                            ComboBox<FlightStatus> statusSelector = new ComboBox<>();

                            statusSelector.getItems().addAll(FlightStatus.values());

                            statusSelector.setValue(flight.getStatus());

                            statusSelector.setPromptText("Select flight status");

                            statusSelector.setOnAction(event -> {

                                try {

                                    airportSystem.getFlightService().updateFlightStatus(
                                            flight.getFlightNumber(),
                                            statusSelector.getValue()
                                    );

                                    feedbackLabel.setText(
                                            "Flight " + flight.getFlightNumber() +
                                                    " status updated to " + statusSelector.getValue()
                                    );

                                    feedbackLabel.setStyle(
                                            "-fx-text-fill: #16803C;" +
                                                    "-fx-font-weight: bold;"
                                    );

                                    refreshFlightList[0].run();

                                } catch (Exception exception) {

                                    feedbackLabel.setText(
                                            "Error: " + exception.getMessage()
                                    );

                                    feedbackLabel.setStyle(
                                            "-fx-text-fill: #DC2626;" +
                                                    "-fx-font-weight: bold;"
                                    );
                                }
                            });


                            Button deleteButton = new Button("Delete Flight");

                            deleteButton.setStyle(
                                    "-fx-background-color: #DC2626;" +
                                            "-fx-text-fill: white;" +
                                            "-fx-font-weight: bold;" +
                                            "-fx-padding: 7 15 7 15;" +
                                            "-fx-cursor: hand;"
                            );

                            deleteButton.setOnAction(event -> {

                                try {

                                    airportSystem.getFlightService()
                                            .removeFlight(flight.getFlightNumber());

                                    feedbackLabel.setText(
                                            "Flight " + flight.getFlightNumber() +
                                                    " deleted successfully."
                                    );

                                    feedbackLabel.setStyle(
                                            "-fx-text-fill: #16803C;" +
                                                    "-fx-font-weight: bold;"
                                    );

                                    refreshFlightList[0].run();

                                } catch (Exception exception) {

                                    feedbackLabel.setText(
                                            "Error: " + exception.getMessage()
                                    );

                                    feedbackLabel.setStyle(
                                            "-fx-text-fill: #DC2626;" +
                                                    "-fx-font-weight: bold;"
                                    );
                                }
                            });

                            flightCard.getChildren().addAll(
                                    number,
                                    airline,
                                    route,
                                    status,
                                    time,
                                    statusSelector,
                                    deleteButton
                            );
                            flightList.getChildren().add(flightCard);

                        });
            };

            registerButton.setOnAction(event -> {

                try {

                    String flightNumber =
                            flightNumberField.getText().trim();

                    String airline =
                            airlineField.getText().trim();

                    String origin =
                            originField.getText().trim();

                    String destination =
                            destinationField.getText().trim();

                    if (scheduledDatePicker.getValue() == null) {
                        throw new IllegalArgumentException(
                                "Please select a scheduled date."
                        );
                    }

                    LocalTime scheduledTime =
                            LocalTime.parse(
                                    scheduledTimeField.getText().trim()
                            );

                    LocalDateTime scheduledDateTime =
                            LocalDateTime.of(
                                    scheduledDatePicker.getValue(),
                                    scheduledTime
                            );

                    Flight newFlight = new Flight(
                            flightNumber,
                            airline,
                            origin,
                            destination,
                            scheduledDateTime
                    );

                    airportSystem.getFlightService()
                            .registerFlight(newFlight);

                    feedbackLabel.setText(
                            "Flight " + flightNumber +
                                    " registered successfully!"
                    );

                    feedbackLabel.setStyle(
                            "-fx-text-fill: #16803C;" +
                                    "-fx-font-weight: bold;"
                    );

                    flightNumberField.clear();
                    airlineField.clear();
                    originField.clear();
                    destinationField.clear();
                    scheduledDatePicker.setValue(null);
                    scheduledTimeField.clear();

                    refreshFlightList[0].run();

                } catch (Exception exception) {

                    feedbackLabel.setText(
                            "Error: " + exception.getMessage()
                    );

                    feedbackLabel.setStyle(
                            "-fx-text-fill: #DC2626;" +
                                    "-fx-font-weight: bold;"
                    );
                }
            });

            refreshFlightList[0].run();

            content.getChildren().addAll(
                    formCard,
                    listTitle,
                    flightList
            );
        }



        if (title.equals("Gate Management")) {

            Label formTitle = new Label("Register New Gate");
            formTitle.setStyle(
                    "-fx-font-size: 18px;" +
                            "-fx-font-weight: bold;" +
                            "-fx-text-fill: #14213D;"
            );

            TextField gateIdField = new TextField();
            gateIdField.setPromptText("Gate ID (e.g. G03)");

            TextField terminalField = new TextField();
            terminalField.setPromptText("Terminal (e.g. Terminal A)");

            TextField capacityField = new TextField();
            capacityField.setPromptText("Passenger Capacity");

            Button registerGateButton = new Button("Register Gate");
            registerGateButton.setStyle(
                    "-fx-background-color: #2563EB;" +
                            "-fx-text-fill: white;" +
                            "-fx-font-weight: bold;" +
                            "-fx-padding: 10 20 10 20;" +
                            "-fx-cursor: hand;"
            );

            Label feedbackLabel = new Label();
            feedbackLabel.setWrapText(true);

            VBox formCard = new VBox(12);
            formCard.setPadding(new Insets(20));
            formCard.setMaxWidth(550);
            formCard.setStyle(
                    "-fx-background-color: white;" +
                            "-fx-background-radius: 10;" +
                            "-fx-border-color: #E2E8F0;" +
                            "-fx-border-radius: 10;"
            );

            formCard.getChildren().addAll(
                    formTitle,
                    gateIdField,
                    terminalField,
                    capacityField,
                    registerGateButton,
                    feedbackLabel
            );

            Label listTitle = new Label("Registered Airport Gates");
            listTitle.setStyle(
                    "-fx-font-size: 18px;" +
                            "-fx-font-weight: bold;" +
                            "-fx-text-fill: #14213D;"
            );


            Label assignmentTitle = new Label("Assign Gate to Flight");
            assignmentTitle.setStyle(
                    "-fx-font-size: 18px;" +
                            "-fx-font-weight: bold;" +
                            "-fx-text-fill: #14213D;"
            );

            ComboBox<String> flightSelector = new ComboBox<>();

            airportSystem.getFlightService()
                    .getAllFlights()
                    .forEach(flight ->
                            flightSelector.getItems().add(flight.getFlightNumber())
                    );

            flightSelector.setPromptText("Select Flight");
            flightSelector.setMaxWidth(550);

            DatePicker assignmentDatePicker = new DatePicker();
            assignmentDatePicker.setPromptText("Assignment Date");

            TextField startTimeField = new TextField();
            startTimeField.setPromptText("Start Time (HH:mm)");

            TextField endTimeField = new TextField();
            endTimeField.setPromptText("End Time (HH:mm)");

            final Runnable[] refreshGateList = new Runnable[1];

            Button assignGateButton = new Button("Assign Available Gate");

            assignGateButton.setStyle(
                    "-fx-background-color: #2563EB;" +
                            "-fx-text-fill: white;" +
                            "-fx-font-weight: bold;" +
                            "-fx-padding: 10 20 10 20;" +
                            "-fx-cursor: hand;"
            );

            assignGateButton.setOnAction(event -> {

                try {

                    if (flightSelector.getValue() == null) {
                        throw new IllegalArgumentException("Please select a flight.");
                    }

                    if (assignmentDatePicker.getValue() == null) {
                        throw new IllegalArgumentException("Please select an assignment date.");
                    }

                    LocalTime startTime = LocalTime.parse(
                            startTimeField.getText().trim()
                    );

                    LocalTime endTime = LocalTime.parse(
                            endTimeField.getText().trim()
                    );

                    LocalDateTime startDateTime = LocalDateTime.of(
                            assignmentDatePicker.getValue(),
                            startTime
                    );

                    LocalDateTime endDateTime = LocalDateTime.of(
                            assignmentDatePicker.getValue(),
                            endTime
                    );

                    Optional<Gate> assignedGate =
                            airportSystem.getGateService().assignGate(
                                    flightSelector.getValue(),
                                    startDateTime,
                                    endDateTime
                            );

                    if (assignedGate.isPresent()) {

                        feedbackLabel.setText(
                                "Gate " + assignedGate.get().getGateId() +
                                        " assigned successfully to " + flightSelector.getValue()
                        );

                        feedbackLabel.setStyle(
                                "-fx-text-fill: #16803C;" +
                                        "-fx-font-weight: bold;"
                        );

                        refreshGateList[0].run();

                    } else {

                        feedbackLabel.setText(
                                "No available gate for the selected time period."
                        );

                        feedbackLabel.setStyle(
                                "-fx-text-fill: #DC2626;" +
                                        "-fx-font-weight: bold;"
                        );
                    }

                } catch (Exception exception) {

                    feedbackLabel.setText(
                            "Error: " + exception.getMessage()
                    );

                    feedbackLabel.setStyle(
                            "-fx-text-fill: #DC2626;" +
                                    "-fx-font-weight: bold;"
                    );
                }
            });

            VBox assignmentCard = new VBox(12);

            assignmentCard.setPadding(new Insets(20));
            assignmentCard.setMaxWidth(550);

            assignmentCard.setStyle(
                    "-fx-background-color: white;" +
                            "-fx-background-radius: 10;" +
                            "-fx-border-color: #E2E8F0;" +
                            "-fx-border-radius: 10;"
            );

            assignmentCard.getChildren().addAll(
                    assignmentTitle,
                    flightSelector,
                    assignmentDatePicker,
                    startTimeField,
                    endTimeField,
                    assignGateButton
            );


            VBox gateList = new VBox(12);

            refreshGateList[0] = () -> {

                gateList.getChildren().clear();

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
                                                    .map(Flight::getFlightNumber)
                                                    .findFirst()
                                                    .orElse("No flight assigned")
                            );

                            Button releaseGateButton = new Button("Release Gate");

                            releaseGateButton.setStyle(
                                    "-fx-background-color: #DC2626;" +
                                            "-fx-text-fill: white;" +
                                            "-fx-font-weight: bold;" +
                                            "-fx-padding: 7 15 7 15;" +
                                            "-fx-cursor: hand;"
                            );

                            String assignedFlightNumber =
                                    airportSystem.getFlightService()
                                            .getAllFlights()
                                            .stream()
                                            .filter(flight ->
                                                    airportSystem.getGateService()
                                                            .getAssignedGate(flight.getFlightNumber())
                                                            .map(assignedGate ->
                                                                    assignedGate.getGateId()
                                                                            .equals(gate.getGateId())
                                                            )
                                                            .orElse(false)
                                            )
                                            .map(Flight::getFlightNumber)
                                            .findFirst()
                                            .orElse(null);

                            releaseGateButton.setDisable(assignedFlightNumber == null);

                            releaseGateButton.setOnAction(event -> {

                                try {

                                    if (assignedFlightNumber == null) {
                                        throw new IllegalStateException("No flight is assigned to this gate.");
                                    }

                                    airportSystem.getGateService()
                                            .releaseGate(assignedFlightNumber);

                                    feedbackLabel.setText(
                                            "Gate " + gate.getGateId() +
                                                    " released from flight " + assignedFlightNumber
                                    );

                                    feedbackLabel.setStyle(
                                            "-fx-text-fill: #16803C;" +
                                                    "-fx-font-weight: bold;"
                                    );

                                    refreshGateList[0].run();

                                } catch (Exception exception) {

                                    feedbackLabel.setText(
                                            "Error: " + exception.getMessage()
                                    );

                                    feedbackLabel.setStyle(
                                            "-fx-text-fill: #DC2626;" +
                                                    "-fx-font-weight: bold;"
                                    );
                                }
                            });

                            gateCard.getChildren().addAll(
                                    gateName,
                                    terminal,
                                    capacity,
                                    assignedFlight,
                                    releaseGateButton
                            );
                            gateList.getChildren().add(gateCard);
                        });
            };

            registerGateButton.setOnAction(event -> {

                try {

                    String gateId = gateIdField.getText().trim();
                    String terminal = terminalField.getText().trim();

                    int capacity = Integer.parseInt(
                            capacityField.getText().trim()
                    );

                    Gate newGate = new Gate(
                            gateId,
                            terminal,
                            capacity
                    );

                    airportSystem.getGateService().registerGate(newGate);

                    feedbackLabel.setText(
                            "Gate " + gateId + " registered successfully!"
                    );

                    feedbackLabel.setStyle(
                            "-fx-text-fill: #16803C;" +
                                    "-fx-font-weight: bold;"
                    );

                    gateIdField.clear();
                    terminalField.clear();
                    capacityField.clear();

                    refreshGateList[0].run();

                } catch (Exception exception) {

                    feedbackLabel.setText(
                            "Error: " + exception.getMessage()
                    );

                    feedbackLabel.setStyle(
                            "-fx-text-fill: #DC2626;" +
                                    "-fx-font-weight: bold;"
                    );
                }
            });

            refreshGateList[0].run();

            content.getChildren().addAll(
                    formCard,
                    assignmentCard,
                    listTitle,
                    gateList
            );
        }



        if (title.equals("Baggage Management")) {

            Label formTitle = new Label("Register New Baggage");
            formTitle.setStyle(
                    "-fx-font-size: 18px;" +
                            "-fx-font-weight: bold;" +
                            "-fx-text-fill: #14213D;"
            );

            TextField baggageIdField = new TextField();
            baggageIdField.setPromptText("Baggage ID (e.g. BAG004)");

            TextField flightNumberField = new TextField();
            flightNumberField.setPromptText("Flight Number (e.g. SKY101)");

            TextField passengerNameField = new TextField();
            passengerNameField.setPromptText("Passenger Name");

            TextField weightField = new TextField();
            weightField.setPromptText("Weight in kg (e.g. 20.5)");

            Label feedbackLabel = new Label();
            feedbackLabel.setWrapText(true);

            Button registerButton = new Button("Register Baggage");

            registerButton.setStyle(
                    "-fx-background-color: #2563EB;" +
                            "-fx-text-fill: white;" +
                            "-fx-font-weight: bold;" +
                            "-fx-padding: 10 20 10 20;" +
                            "-fx-cursor: hand;"
            );

            VBox formCard = new VBox(12);
            formCard.setPadding(new Insets(20));
            formCard.setMaxWidth(550);

            formCard.setStyle(
                    "-fx-background-color: white;" +
                            "-fx-background-radius: 10;" +
                            "-fx-border-color: #E2E8F0;" +
                            "-fx-border-radius: 10;"
            );

            formCard.getChildren().addAll(
                    formTitle,
                    baggageIdField,
                    flightNumberField,
                    passengerNameField,
                    weightField,
                    registerButton,
                    feedbackLabel
            );

            Label listTitle = new Label("Registered Baggage");
            listTitle.setStyle(
                    "-fx-font-size: 18px;" +
                            "-fx-font-weight: bold;" +
                            "-fx-text-fill: #14213D;"
            );

            VBox baggageList = new VBox(12);

            final Runnable[] refreshBaggageList = new Runnable[1];

            refreshBaggageList[0] = () -> {

                baggageList.getChildren().clear();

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
                                    "Current Status: " + baggage.getStatus()
                            );

                            ComboBox<BaggageStatus> statusSelector =
                                    new ComboBox<>();

                            statusSelector.getItems().addAll(
                                    BaggageStatus.values()
                            );

                            statusSelector.setValue(baggage.getStatus());
                            statusSelector.setPromptText("Update baggage status");

                            statusSelector.setOnAction(event -> {

                                try {

                                    airportSystem.getBaggageService()
                                            .updateBaggageStatus(
                                                    baggage.getBaggageId(),
                                                    statusSelector.getValue()
                                            );

                                    feedbackLabel.setText(
                                            "Baggage " + baggage.getBaggageId() +
                                                    " status updated successfully."
                                    );

                                    feedbackLabel.setStyle(
                                            "-fx-text-fill: #16803C;" +
                                                    "-fx-font-weight: bold;"
                                    );

                                    refreshBaggageList[0].run();

                                } catch (Exception exception) {

                                    feedbackLabel.setText(
                                            "Error: " + exception.getMessage()
                                    );

                                    feedbackLabel.setStyle(
                                            "-fx-text-fill: #DC2626;" +
                                                    "-fx-font-weight: bold;"
                                    );
                                }
                            });

                            baggageCard.getChildren().addAll(
                                    baggageId,
                                    passenger,
                                    flight,
                                    weight,
                                    status,
                                    statusSelector
                            );

                            baggageList.getChildren().add(baggageCard);
                        });
            };

            registerButton.setOnAction(event -> {

                try {

                    String baggageId = baggageIdField.getText().trim();
                    String flightNumber = flightNumberField.getText().trim();
                    String passengerName = passengerNameField.getText().trim();

                    double weight = Double.parseDouble(
                            weightField.getText().trim()
                    );

                    Baggage newBaggage = new Baggage(
                            baggageId,
                            flightNumber,
                            passengerName,
                            weight
                    );

                    airportSystem.getBaggageService()
                            .registerBaggage(newBaggage);

                    feedbackLabel.setText(
                            "Baggage " + baggageId +
                                    " registered successfully!"
                    );

                    feedbackLabel.setStyle(
                            "-fx-text-fill: #16803C;" +
                                    "-fx-font-weight: bold;"
                    );

                    baggageIdField.clear();
                    flightNumberField.clear();
                    passengerNameField.clear();
                    weightField.clear();

                    refreshBaggageList[0].run();

                } catch (Exception exception) {

                    feedbackLabel.setText(
                            "Error: " + exception.getMessage()
                    );

                    feedbackLabel.setStyle(
                            "-fx-text-fill: #DC2626;" +
                                    "-fx-font-weight: bold;"
                    );
                }
            });

            refreshBaggageList[0].run();

            content.getChildren().addAll(
                    formCard,
                    listTitle,
                    baggageList
            );
        }

        if (title.equals("Staff Management")) {

            Label formTitle = new Label("Register New Staff Member");
            formTitle.setStyle(
                    "-fx-font-size: 18px;" +
                            "-fx-font-weight: bold;" +
                            "-fx-text-fill: #14213D;"
            );

            TextField staffIdField = new TextField();
            staffIdField.setPromptText("Staff ID (e.g. ST005)");

            TextField nameField = new TextField();
            nameField.setPromptText("Staff Full Name");

            ComboBox<StaffRole> roleSelector = new ComboBox<>();
            roleSelector.getItems().addAll(StaffRole.values());
            roleSelector.setPromptText("Select Staff Role");
            roleSelector.setMaxWidth(550);

            Label feedbackLabel = new Label();
            feedbackLabel.setWrapText(true);

            Button registerButton = new Button("Register Staff");

            registerButton.setStyle(
                    "-fx-background-color: #2563EB;" +
                            "-fx-text-fill: white;" +
                            "-fx-font-weight: bold;" +
                            "-fx-padding: 10 20 10 20;" +
                            "-fx-cursor: hand;"
            );

            VBox formCard = new VBox(12);
            formCard.setPadding(new Insets(20));
            formCard.setMaxWidth(550);

            formCard.setStyle(
                    "-fx-background-color: white;" +
                            "-fx-background-radius: 10;" +
                            "-fx-border-color: #E2E8F0;" +
                            "-fx-border-radius: 10;"
            );

            formCard.getChildren().addAll(
                    formTitle,
                    staffIdField,
                    nameField,
                    roleSelector,
                    registerButton,
                    feedbackLabel
            );

            Label listTitle = new Label("Registered Airport Staff");
            listTitle.setStyle(
                    "-fx-font-size: 18px;" +
                            "-fx-font-weight: bold;" +
                            "-fx-text-fill: #14213D;"
            );

            VBox staffList = new VBox(12);

            final Runnable[] refreshStaffList = new Runnable[1];

            refreshStaffList[0] = () -> {

                staffList.getChildren().clear();

                airportSystem.getStaffService()
                        .getAllStaff()
                        .forEach(staff -> {

                            VBox staffCard = new VBox(8);
                            staffCard.setPadding(new Insets(18));

                            staffCard.setStyle(
                                    "-fx-background-color: white;" +
                                            "-fx-background-radius: 10;" +
                                            "-fx-border-color: #E2E8F0;" +
                                            "-fx-border-radius: 10;"
                            );

                            Label staffId = new Label(
                                    "Staff ID: " + staff.getStaffId()
                            );

                            staffId.setStyle(
                                    "-fx-font-size: 17px;" +
                                            "-fx-font-weight: bold;" +
                                            "-fx-text-fill: #14213D;"
                            );

                            Label name = new Label(
                                    "Name: " + staff.getName()
                            );

                            Label role = new Label(
                                    "Role: " + staff.getRole()
                            );

                            String assignedFlight =
                                    staff.getAssignedFlightNumber() == null
                                            ? "Not assigned"
                                            : staff.getAssignedFlightNumber();

                            Label assignment = new Label(
                                    "Assigned Flight: " + assignedFlight
                            );

                            ComboBox<String> flightSelector = new ComboBox<>();

                            airportSystem.getFlightService()
                                    .getAllFlights()
                                    .forEach(flight ->
                                            flightSelector.getItems().add(
                                                    flight.getFlightNumber()
                                            )
                                    );

                            flightSelector.setPromptText("Select Flight");

                            Button assignButton = new Button("Assign to Flight");

                            assignButton.setOnAction(event -> {

                                try {

                                    if (flightSelector.getValue() == null) {
                                        throw new IllegalArgumentException(
                                                "Please select a flight."
                                        );
                                    }

                                    airportSystem.getStaffService()
                                            .assignStaffToFlight(
                                                    staff.getStaffId(),
                                                    flightSelector.getValue()
                                            );

                                    feedbackLabel.setText(
                                            staff.getName() +
                                                    " assigned to flight " +
                                                    flightSelector.getValue()
                                    );

                                    feedbackLabel.setStyle(
                                            "-fx-text-fill: #16803C;" +
                                                    "-fx-font-weight: bold;"
                                    );

                                    refreshStaffList[0].run();

                                } catch (Exception exception) {

                                    feedbackLabel.setText(
                                            "Error: " + exception.getMessage()
                                    );

                                    feedbackLabel.setStyle(
                                            "-fx-text-fill: #DC2626;" +
                                                    "-fx-font-weight: bold;"
                                    );
                                }
                            });

                            Button removeAssignmentButton =
                                    new Button("Remove Flight Assignment");

                            removeAssignmentButton.setDisable(
                                    staff.getAssignedFlightNumber() == null
                            );

                            removeAssignmentButton.setOnAction(event -> {

                                try {

                                    airportSystem.getStaffService()
                                            .removeStaffFromFlight(
                                                    staff.getStaffId()
                                            );

                                    feedbackLabel.setText(
                                            "Flight assignment removed for " +
                                                    staff.getName()
                                    );

                                    feedbackLabel.setStyle(
                                            "-fx-text-fill: #16803C;" +
                                                    "-fx-font-weight: bold;"
                                    );

                                    refreshStaffList[0].run();

                                } catch (Exception exception) {

                                    feedbackLabel.setText(
                                            "Error: " + exception.getMessage()
                                    );

                                    feedbackLabel.setStyle(
                                            "-fx-text-fill: #DC2626;" +
                                                    "-fx-font-weight: bold;"
                                    );
                                }
                            });

                            staffCard.getChildren().addAll(
                                    staffId,
                                    name,
                                    role,
                                    assignment,
                                    flightSelector,
                                    assignButton,
                                    removeAssignmentButton
                            );

                            staffList.getChildren().add(staffCard);
                        });
            };

            registerButton.setOnAction(event -> {

                try {

                    String staffId = staffIdField.getText().trim();
                    String name = nameField.getText().trim();

                    if (roleSelector.getValue() == null) {
                        throw new IllegalArgumentException(
                                "Please select a staff role."
                        );
                    }

                    StaffMember newStaff = new StaffMember(
                            staffId,
                            name,
                            roleSelector.getValue()
                    );

                    airportSystem.getStaffService()
                            .registerStaff(newStaff);

                    feedbackLabel.setText(
                            "Staff member " + name +
                                    " registered successfully!"
                    );

                    feedbackLabel.setStyle(
                            "-fx-text-fill: #16803C;" +
                                    "-fx-font-weight: bold;"
                    );

                    staffIdField.clear();
                    nameField.clear();
                    roleSelector.setValue(null);

                    refreshStaffList[0].run();

                } catch (Exception exception) {

                    feedbackLabel.setText(
                            "Error: " + exception.getMessage()
                    );

                    feedbackLabel.setStyle(
                            "-fx-text-fill: #DC2626;" +
                                    "-fx-font-weight: bold;"
                    );
                }
            });

            refreshStaffList[0].run();

            content.getChildren().addAll(
                    formCard,
                    listTitle,
                    staffList
            );
        }


        if (title.equals("Incident Management")) {

            Label formTitle = new Label("Report New Incident");
            formTitle.setStyle(
                    "-fx-font-size: 18px;" +
                            "-fx-font-weight: bold;" +
                            "-fx-text-fill: #14213D;"
            );

            TextField incidentIdField = new TextField();
            incidentIdField.setPromptText("Incident ID (e.g. INC002)");

            TextField titleField = new TextField();
            titleField.setPromptText("Incident Title");

            TextField descriptionField = new TextField();
            descriptionField.setPromptText("Incident Description");

            TextField locationField = new TextField();
            locationField.setPromptText("Incident Location");

            ComboBox<IncidentSeverity> severitySelector =
                    new ComboBox<>();

            severitySelector.getItems().addAll(
                    IncidentSeverity.values()
            );

            severitySelector.setPromptText("Select Severity");

            Label feedbackLabel = new Label();
            feedbackLabel.setWrapText(true);

            Button reportButton = new Button("Report Incident");

            reportButton.setStyle(
                    "-fx-background-color: #2563EB;" +
                            "-fx-text-fill: white;" +
                            "-fx-font-weight: bold;" +
                            "-fx-padding: 10 20 10 20;" +
                            "-fx-cursor: hand;"
            );

            VBox formCard = new VBox(12);
            formCard.setPadding(new Insets(20));
            formCard.setMaxWidth(550);

            formCard.setStyle(
                    "-fx-background-color: white;" +
                            "-fx-background-radius: 10;" +
                            "-fx-border-color: #E2E8F0;" +
                            "-fx-border-radius: 10;"
            );

            formCard.getChildren().addAll(
                    formTitle,
                    incidentIdField,
                    titleField,
                    descriptionField,
                    locationField,
                    severitySelector,
                    reportButton,
                    feedbackLabel
            );

            Label listTitle = new Label("Airport Incident Records");
            listTitle.setStyle(
                    "-fx-font-size: 18px;" +
                            "-fx-font-weight: bold;" +
                            "-fx-text-fill: #14213D;"
            );

            VBox incidentList = new VBox(12);

            final Runnable[] refreshIncidentList = new Runnable[1];

            refreshIncidentList[0] = () -> {

                incidentList.getChildren().clear();

                airportSystem.getIncidentService()
                        .getAllIncidents()
                        .forEach(incident -> {

                            VBox incidentCard = new VBox(8);
                            incidentCard.setPadding(new Insets(18));

                            incidentCard.setStyle(
                                    "-fx-background-color: white;" +
                                            "-fx-background-radius: 10;" +
                                            "-fx-border-color: #E2E8F0;" +
                                            "-fx-border-radius: 10;"
                            );

                            Label incidentName = new Label(
                                    incident.getIncidentId() +
                                            " - " + incident.getTitle()
                            );

                            incidentName.setStyle(
                                    "-fx-font-size: 17px;" +
                                            "-fx-font-weight: bold;" +
                                            "-fx-text-fill: #14213D;"
                            );

                            Label incidentDescription = new Label(
                                    "Description: " + incident.getDescription()
                            );
                            incidentDescription.setWrapText(true);

                            Label location = new Label(
                                    "Location: " + incident.getLocation()
                            );

                            Label severity = new Label(
                                    "Severity: " + incident.getSeverity()
                            );

                            Label status = new Label(
                                    "Status: " + incident.getStatus()
                            );

                            Label reportedAt = new Label(
                                    "Reported At: " + incident.getReportedAt()
                            );

                            ComboBox<IncidentStatus> statusSelector =
                                    new ComboBox<>();

                            statusSelector.getItems().addAll(
                                    IncidentStatus.values()
                            );

                            statusSelector.setValue(incident.getStatus());
                            statusSelector.setPromptText("Update Incident Status");

                            statusSelector.setOnAction(event -> {

                                try {

                                    airportSystem.getIncidentService()
                                            .updateIncidentStatus(
                                                    incident.getIncidentId(),
                                                    statusSelector.getValue()
                                            );

                                    feedbackLabel.setText(
                                            "Incident " +
                                                    incident.getIncidentId() +
                                                    " status updated successfully."
                                    );

                                    feedbackLabel.setStyle(
                                            "-fx-text-fill: #16803C;" +
                                                    "-fx-font-weight: bold;"
                                    );

                                    refreshIncidentList[0].run();

                                } catch (Exception exception) {

                                    feedbackLabel.setText(
                                            "Error: " + exception.getMessage()
                                    );

                                    feedbackLabel.setStyle(
                                            "-fx-text-fill: #DC2626;" +
                                                    "-fx-font-weight: bold;"
                                    );
                                }
                            });

                            incidentCard.getChildren().addAll(
                                    incidentName,
                                    incidentDescription,
                                    location,
                                    severity,
                                    status,
                                    reportedAt,
                                    statusSelector
                            );

                            incidentList.getChildren().add(incidentCard);
                        });
            };

            reportButton.setOnAction(event -> {

                try {

                    String incidentId =
                            incidentIdField.getText().trim();

                    String incidentTitle =
                            titleField.getText().trim();

                    String incidentDescriptionText =
                            descriptionField.getText().trim();

                    String location =
                            locationField.getText().trim();

                    if (severitySelector.getValue() == null) {
                        throw new IllegalArgumentException(
                                "Please select an incident severity."
                        );
                    }

                    Incident newIncident = new Incident(
                            incidentId,
                            incidentTitle,
                            incidentDescriptionText,
                            location,
                            severitySelector.getValue(),
                            LocalDateTime.now()
                    );

                    airportSystem.getIncidentService()
                            .reportIncident(newIncident);

                    feedbackLabel.setText(
                            "Incident " + incidentId +
                                    " reported successfully!"
                    );

                    feedbackLabel.setStyle(
                            "-fx-text-fill: #16803C;" +
                                    "-fx-font-weight: bold;"
                    );

                    incidentIdField.clear();
                    titleField.clear();
                    descriptionField.clear();
                    locationField.clear();
                    severitySelector.setValue(null);

                    refreshIncidentList[0].run();

                } catch (Exception exception) {

                    feedbackLabel.setText(
                            "Error: " + exception.getMessage()
                    );

                    feedbackLabel.setStyle(
                            "-fx-text-fill: #DC2626;" +
                                    "-fx-font-weight: bold;"
                    );
                }
            });

            refreshIncidentList[0].run();

            content.getChildren().addAll(
                    formCard,
                    listTitle,
                    incidentList
            );
        }


        content.setMinHeight(Region.USE_PREF_SIZE);

        ScrollPane scrollPane = new ScrollPane(content);

        scrollPane.setFitToWidth(true);
        scrollPane.setFitToHeight(false);
        scrollPane.setPannable(true);

        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);

        scrollPane.setStyle(
                "-fx-background: #F3F6FA;" +
                        "-fx-background-color: #F3F6FA;"
        );

        root.setCenter(scrollPane);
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

        Label dashboardIncidentDescription = new Label(
                "Live overview from the SKYCONTROL component services"
        );
        dashboardIncidentDescription.setStyle(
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
                dashboardIncidentDescription,
                statsGrid,
                incidentSection,
                componentStatus
        );

        content.setMinHeight(Region.USE_PREF_SIZE);

        ScrollPane scrollPane = new ScrollPane();
        scrollPane.setContent(content);

        scrollPane.setFitToWidth(true);
        scrollPane.setFitToHeight(false);
        scrollPane.setPannable(true);

        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);

        scrollPane.setStyle(
                "-fx-background: #F3F6FA;" +
                        "-fx-background-color: #F3F6FA;"
        );

        root.setCenter(scrollPane);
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
