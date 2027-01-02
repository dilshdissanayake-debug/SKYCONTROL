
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

import javafx.scene.control.Alert;

import javafx.stage.FileChooser;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

import com.skycontrol.baggage.Baggage;
import com.skycontrol.baggage.BaggageStatus;

import com.skycontrol.staff.StaffMember;
import com.skycontrol.staff.StaffRole;

import com.skycontrol.incident.IncidentSeverity;
import com.skycontrol.incident.IncidentStatus;

import javafx.scene.control.ScrollPane;

import javafx.scene.layout.Region;

import javafx.scene.chart.PieChart;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts;

import org.apache.pdfbox.pdmodel.common.PDRectangle;
import java.util.ArrayList;

import java.io.IOException;

import javafx.scene.layout.ColumnConstraints;

import java.util.List;

public class DashboardApplication extends Application {

    private AirportSystem airportSystem;

    private BorderPane root;
    private VBox sidebar;
    private VBox content;

    private Button activeMenuButton;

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
        sidebar.setPadding(new Insets(30, 18, 25, 18));
        sidebar.setPrefWidth(265);
        sidebar.setMinWidth(265);

        sidebar.setStyle(
                "-fx-background-color: linear-gradient(to bottom, #0B1730, #142747);"
        );

        // BRANDING SECTION

        VBox branding = new VBox(7);
        branding.setPadding(new Insets(10, 8, 22, 8));

        Label logo = new Label("✦ SKYCONTROL");
        logo.setStyle(
                "-fx-text-fill: white;" +
                        "-fx-font-size: 23px;" +
                        "-fx-font-weight: bold;"
        );

        Label subtitle = new Label("INTELLIGENT AIRPORT OPERATIONS");
        subtitle.setStyle(
                "-fx-text-fill: #91A4C4;" +
                        "-fx-font-size: 9px;" +
                        "-fx-font-weight: bold;"
        );

        Label systemStatus = new Label("●  SYSTEM ONLINE");
        systemStatus.setStyle(
                "-fx-text-fill: #4ADE80;" +
                        "-fx-font-size: 10px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-padding: 9 0 0 0;"
        );

        branding.getChildren().addAll(
                logo,
                subtitle,
                systemStatus
        );

        // NAVIGATION SECTION

        Label menuLabel = new Label("WORKSPACE");
        menuLabel.setPadding(new Insets(12, 0, 5, 10));
        menuLabel.setStyle(
                "-fx-text-fill: #7185A8;" +
                        "-fx-font-size: 10px;" +
                        "-fx-font-weight: bold;"
        );

        Button dashboardButton = createMenuButton("▦   Dashboard");

        activeMenuButton = dashboardButton;
        dashboardButton.setStyle(
                "-fx-background-color: #2563EB;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 13px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 9;"
        );


        Button flightButton = createMenuButton("✈   Flight Management");
        Button gateButton = createMenuButton("▣   Gate Management");
        Button baggageButton = createMenuButton("▤   Baggage Management");
        Button staffButton = createMenuButton("♙   Staff Management");
        Button incidentButton = createMenuButton("⚠   Incident Management");

        // SIDEBAR FOOTER

        Label footer = new Label(
                "SKYCONTROL v1.0\nJava 17  |  JavaFX 21"
        );

        footer.setStyle(
                "-fx-text-fill: #8295B5;" +
                        "-fx-font-size: 10px;" +
                        "-fx-padding: 25 8 5 8;"
        );

        sidebar.getChildren().addAll(
                branding,
                menuLabel,
                dashboardButton,
                flightButton,
                gateButton,
                baggageButton,
                staffButton,
                incidentButton,
                footer
        );
    }


    private Button createMenuButton(String text) {

        Button button = new Button(text);

        button.setMaxWidth(Double.MAX_VALUE);
        button.setMinHeight(48);
        button.setAlignment(Pos.CENTER_LEFT);
        button.setPadding(new Insets(10, 14, 10, 14));

        String normalStyle =
                "-fx-background-color: transparent;" +
                        "-fx-text-fill: #C5D0E2;" +
                        "-fx-font-size: 13px;" +
                        "-fx-font-weight: normal;" +
                        "-fx-background-radius: 9;" +
                        "-fx-cursor: hand;";

        String hoverStyle =
                "-fx-background-color: #243958;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 13px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 9;" +
                        "-fx-cursor: hand;";

        String activeStyle =
                "-fx-background-color: #2563EB;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 13px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 9;" +
                        "-fx-cursor: hand;" +
                        "-fx-effect: dropshadow(gaussian, rgba(37,99,235,0.35), 8, 0.2, 0, 2);";

        button.setStyle(normalStyle);

        button.setOnMouseEntered(event -> {
            if (button != activeMenuButton) {
                button.setStyle(hoverStyle);
            }
        });

        button.setOnMouseExited(event -> {
            if (button != activeMenuButton) {
                button.setStyle(normalStyle);
            }
        });

        button.setOnAction(event -> {

            if (activeMenuButton != null) {
                activeMenuButton.setStyle(normalStyle);
            }

            activeMenuButton = button;
            button.setStyle(activeStyle);

            String page = text.substring(text.indexOf("  ") + 2).trim();

            switch (page) {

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
                            "Report and monitor airport incidents."
                    );
                    break;

                default:
                    break;
            }
        });

        return button;
    }


    private void showModulePage(String title, String description) {

        content = new VBox(24);
        content.setPadding(new Insets(38, 42, 38, 42));

        content.setStyle(
                "-fx-background-color: #F3F6FA;"
        );

        content.setFillWidth(true);

        Label heading = new Label(title);
        heading.setStyle(
                "-fx-font-size: 28px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-text-fill: #0F172A;"
        );

        Label details = new Label(description);
        details.setWrapText(true);
        details.setMaxWidth(900);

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

            registerButton.setPrefHeight(40);
            registerButton.setStyle(
                    "-fx-background-color: #2563EB;" +
                            "-fx-text-fill: white;" +
                            "-fx-font-weight: bold;" +
                            "-fx-font-size: 13px;" +
                            "-fx-background-radius: 8;" +
                            "-fx-cursor: hand;"
            );

            registerButton.setOnMouseEntered(event ->
                    registerButton.setStyle(
                            "-fx-background-color: #1D4ED8;" +
                                    "-fx-text-fill: white;" +
                                    "-fx-font-weight: bold;" +
                                    "-fx-padding: 10 20 10 20;" +
                                    "-fx-background-radius: 8;" +
                                    "-fx-cursor: hand;"
                    )
            );

            registerButton.setOnMouseExited(event ->
                    registerButton.setStyle(
                            "-fx-background-color: #2563EB;" +
                                    "-fx-text-fill: white;" +
                                    "-fx-font-weight: bold;" +
                                    "-fx-padding: 10 20 10 20;" +
                                    "-fx-background-radius: 8;" +
                                    "-fx-cursor: hand;"
                    )
            );



            Label feedbackLabel = new Label();
            feedbackLabel.setWrapText(true);

            VBox formCard = new VBox(16);

            formCard.setPadding(new Insets(25));
            formCard.setMaxWidth(650);
            formCard.setFillWidth(true);

            formCard.setStyle(
                    "-fx-background-color: white;" +
                            "-fx-background-radius: 14;" +
                            "-fx-border-color: #E2E8F0;" +
                            "-fx-border-radius: 14;" +
                            "-fx-effect: dropshadow(gaussian, rgba(15,23,42,0.06), 12, 0, 0, 3);"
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

            // Flight search and filtering controls
            TextField searchField = new TextField();

            searchField.setPrefHeight(40);
            searchField.setStyle(
                    "-fx-background-color: white;" +
                            "-fx-background-radius: 8;" +
                            "-fx-border-color: #CBD5E1;" +
                            "-fx-border-radius: 8;" +
                            "-fx-font-size: 13px;"
            );


            searchField.setPromptText("Search by flight number, airline or destination...");
            searchField.setPrefWidth(350);

            ComboBox<FlightStatus> flightStatusFilter = new ComboBox<>();

            flightStatusFilter.setPrefHeight(40);
            flightStatusFilter.setStyle(
                    "-fx-background-color: white;" +
                            "-fx-background-radius: 8;" +
                            "-fx-border-color: #CBD5E1;" +
                            "-fx-border-radius: 8;" +
                            "-fx-font-size: 13px;"
            );
            flightStatusFilter.getItems().add(null);
            flightStatusFilter.getItems().addAll(FlightStatus.values());
            flightStatusFilter.setPromptText("Filter by status");
            flightStatusFilter.setPrefWidth(180);

            Label flightCountLabel = new Label();
            flightCountLabel.setStyle(
                    "-fx-text-fill: #64748B;" +
                            "-fx-font-weight: bold;"
            );

            HBox filterBar = new HBox(12);
            filterBar.setAlignment(Pos.CENTER_LEFT);
            filterBar.getChildren().addAll(
                    searchField,
                    flightStatusFilter,
                    flightCountLabel
            );

            listTitle.setStyle(
                    "-fx-font-size: 18px;" +
                            "-fx-font-weight: bold;" +
                            "-fx-text-fill: #14213D;"
            );



            VBox flightList = new VBox(12);



            final Runnable[] refreshFlightList = new Runnable[1];

            refreshFlightList[0] = () -> {

                flightList.getChildren().clear();

                String searchText = searchField.getText()
                        .trim()
                        .toLowerCase();

                FlightStatus selectedStatus = flightStatusFilter.getValue();

                List<Flight> allFlights = airportSystem.getFlightService()
                        .getAllFlights();

                List<Flight> filteredFlights = allFlights.stream()
                        .filter(flight ->
                                flight.getFlightNumber().toLowerCase().contains(searchText)
                                        || flight.getAirline().toLowerCase().contains(searchText)
                                        || flight.getOrigin().toLowerCase().contains(searchText)
                                        || flight.getDestination().toLowerCase().contains(searchText)
                        )
                        .filter(flight ->
                                selectedStatus == null || flight.getStatus() == selectedStatus
                        )
                        .toList();

                flightCountLabel.setText(
                        "Showing " + filteredFlights.size() +
                                " of " + allFlights.size() + " flights"
                );

                filteredFlights.forEach(flight -> {

                    VBox flightCard = new VBox(8);
                    flightCard.setPadding(new Insets(18));

                    flightCard.setStyle(
                            "-fx-background-color: white;" +
                                    "-fx-background-radius: 12;" +
                                    "-fx-border-color: #E2E8F0;" +
                                    "-fx-border-radius: 12;" +
                                    "-fx-border-width: 1;" +
                                    "-fx-effect: dropshadow(gaussian, rgba(15,23,42,0.05), 8, 0, 0, 2);"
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

                    DatePicker rescheduleDatePicker = new DatePicker(
                            flight.getScheduledTime().toLocalDate()
                    );

                    TextField rescheduleTimeField = new TextField(
                            flight.getScheduledTime().toLocalTime().toString()
                    );
                    rescheduleTimeField.setPromptText("HH:mm");
                    rescheduleTimeField.setMaxWidth(100);

                    Button rescheduleButton = new Button("Reschedule");

                    rescheduleButton.setStyle(
                            "-fx-background-color: #2563EB;" +
                                    "-fx-text-fill: white;" +
                                    "-fx-background-radius: 6;" +
                                    "-fx-cursor: hand;"
                    );

                    rescheduleButton.setOnAction(event -> {
                        try {
                            LocalDate newDate = rescheduleDatePicker.getValue();
                            LocalTime newTime = LocalTime.parse(
                                    rescheduleTimeField.getText().trim()
                            );

                            if (newDate == null) {
                                throw new IllegalArgumentException(
                                        "Please select a new date."
                                );
                            }

                            LocalDateTime newScheduledTime =
                                    LocalDateTime.of(newDate, newTime);

                            airportSystem.getFlightService().rescheduleFlight(
                                    flight.getFlightNumber(),
                                    newScheduledTime
                            );

                            refreshFlightList[0].run();

                        } catch (Exception ex) {
                            feedbackLabel.setText(
                                    "Rescheduling failed: " + ex.getMessage()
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
                            rescheduleDatePicker,
                            rescheduleTimeField,
                            rescheduleButton,
                            deleteButton
                    );
                    flightList.getChildren().add(flightCard);

                });
            };

            searchField.textProperty().addListener(
                    (observable, oldValue, newValue) ->
                            refreshFlightList[0].run()
            );

            flightStatusFilter.setOnAction(event ->
                    refreshFlightList[0].run()
            );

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
                    filterBar,
                    flightList
            );

            refreshFlightList[0].run();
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

            assignGateButton.setOnMouseEntered(event ->
                    assignGateButton.setStyle(
                            "-fx-background-color: #1D4ED8;" +
                                    "-fx-text-fill: white;" +
                                    "-fx-font-weight: bold;" +
                                    "-fx-padding: 10 20 10 20;" +
                                    "-fx-background-radius: 8;" +
                                    "-fx-cursor: hand;"
                    )
            );

            assignGateButton.setOnMouseExited(event ->
                    assignGateButton.setStyle(
                            "-fx-background-color: #2563EB;" +
                                    "-fx-text-fill: white;" +
                                    "-fx-font-weight: bold;" +
                                    "-fx-padding: 10 20 10 20;" +
                                    "-fx-background-radius: 8;" +
                                    "-fx-cursor: hand;"
                    )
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

            VBox assignmentCard = new VBox(16);

            assignmentCard.setPadding(new Insets(25));
            assignmentCard.setMaxWidth(650);
            assignmentCard.setFillWidth(true);

            assignmentCard.setStyle(
                    "-fx-background-color: white;" +
                            "-fx-background-radius: 14;" +
                            "-fx-border-color: #E2E8F0;" +
                            "-fx-border-radius: 14;" +
                            "-fx-effect: dropshadow(gaussian, rgba(15,23,42,0.06), 12, 0, 0, 3);"
            );

            assignmentCard.getChildren().addAll(
                    assignmentTitle,
                    flightSelector,
                    assignmentDatePicker,
                    startTimeField,
                    endTimeField,
                    assignGateButton
            );


            // Gate search and availability filters
            TextField gateSearchField = new TextField();
            gateSearchField.setPromptText("Search by gate ID or terminal...");
            gateSearchField.setPrefWidth(300);

            ComboBox<String> gateAvailabilityFilter = new ComboBox<>();
            gateAvailabilityFilter.getItems().addAll(
                    "All Gates",
                    "Available",
                    "Assigned"
            );
            gateAvailabilityFilter.setValue("All Gates");
            gateAvailabilityFilter.setPrefWidth(160);

            Label gateCountLabel = new Label();
            gateCountLabel.setStyle(
                    "-fx-text-fill: #64748B;" +
                            "-fx-font-weight: bold;"
            );

            HBox gateFilterBar = new HBox(
                    12,
                    gateSearchField,
                    gateAvailabilityFilter,
                    gateCountLabel
            );
            gateFilterBar.setAlignment(Pos.CENTER_LEFT);

            VBox gateList = new VBox(12);



            refreshGateList[0] = () -> {

                gateList.getChildren().clear();

                List<Gate> allGates = airportSystem.getGateService()
                        .getAllGates();

                String searchText = gateSearchField.getText()
                        .trim()
                        .toLowerCase();

                String selectedAvailability = gateAvailabilityFilter.getValue();

                List<Gate> filteredGates = allGates.stream()
                        .filter(gate ->
                                gate.getGateId().toLowerCase().contains(searchText)
                                        || gate.getTerminal().toLowerCase().contains(searchText)
                        )
                        .filter(gate -> {
                            boolean assigned = airportSystem.getFlightService()
                                    .getAllFlights()
                                    .stream()
                                    .anyMatch(flight ->
                                            airportSystem.getGateService()
                                                    .getAssignedGate(flight.getFlightNumber())
                                                    .map(assignedGate ->
                                                            assignedGate.getGateId().equals(gate.getGateId())
                                                    )
                                                    .orElse(false)
                                    );

                            if ("Available".equals(selectedAvailability)) {
                                return !assigned;
                            }

                            if ("Assigned".equals(selectedAvailability)) {
                                return assigned;
                            }

                            return true;
                        })
                        .toList();

                gateCountLabel.setText(
                        "Showing " + filteredGates.size() +
                                " of " + allGates.size() + " gates"
                );

                filteredGates.forEach(gate -> {

                    VBox gateCard = new VBox(8);
                    gateCard.setPadding(new Insets(18));
                    gateCard.setStyle(
                            "-fx-background-color: white;" +
                                    "-fx-background-radius: 12;" +
                                    "-fx-border-color: #E2E8F0;" +
                                    "-fx-border-radius: 12;" +
                                    "-fx-border-width: 1;" +
                                    "-fx-effect: dropshadow(gaussian, rgba(15,23,42,0.05), 8, 0, 0, 2);"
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

            gateSearchField.textProperty().addListener(
                    (observable, oldValue, newValue) ->
                            refreshGateList[0].run()
            );

            gateAvailabilityFilter.setOnAction(event ->
                    refreshGateList[0].run()
            );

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
                    gateFilterBar,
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

            registerButton.setOnMouseEntered(event ->
                    registerButton.setStyle(
                            "-fx-background-color: #1D4ED8;" +
                                    "-fx-text-fill: white;" +
                                    "-fx-font-weight: bold;" +
                                    "-fx-padding: 10 20 10 20;" +
                                    "-fx-background-radius: 8;" +
                                    "-fx-cursor: hand;"
                    )
            );

            registerButton.setOnMouseExited(event ->
                    registerButton.setStyle(
                            "-fx-background-color: #2563EB;" +
                                    "-fx-text-fill: white;" +
                                    "-fx-font-weight: bold;" +
                                    "-fx-padding: 10 20 10 20;" +
                                    "-fx-background-radius: 8;" +
                                    "-fx-cursor: hand;"
                    )
            );

            VBox formCard = new VBox(16);

            formCard.setPadding(new Insets(25));
            formCard.setMaxWidth(650);
            formCard.setFillWidth(true);

            formCard.setStyle(
                    "-fx-background-color: white;" +
                            "-fx-background-radius: 14;" +
                            "-fx-border-color: #E2E8F0;" +
                            "-fx-border-radius: 14;" +
                            "-fx-effect: dropshadow(gaussian, rgba(15,23,42,0.06), 12, 0, 0, 3);"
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

            TextField baggageSearchField = new TextField();
            baggageSearchField.setPromptText("Search by baggage ID, passenger, or flight...");
            baggageSearchField.setMaxWidth(350);

            ComboBox<BaggageStatus> baggageStatusFilter = new ComboBox<>();
            baggageStatusFilter.getItems().add(null);
            baggageStatusFilter.getItems().addAll(BaggageStatus.values());
            baggageStatusFilter.setPromptText("All Statuses");
            baggageStatusFilter.setValue(null);
            baggageStatusFilter.setMaxWidth(200);

            Label baggageCountLabel = new Label();

            HBox baggageFilterBar = new HBox(
                    12,
                    baggageSearchField,
                    baggageStatusFilter,
                    baggageCountLabel
            );
            baggageFilterBar.setAlignment(Pos.CENTER_LEFT);

            VBox baggageList = new VBox(12);

            final Runnable[] refreshBaggageList = new Runnable[1];

            refreshBaggageList[0] = () -> {

                baggageList.getChildren().clear();

                List<Baggage> allBaggage = airportSystem.getBaggageService()
                        .getAllBaggage();

                String searchText = baggageSearchField.getText()
                        .trim()
                        .toLowerCase();

                BaggageStatus selectedStatus = baggageStatusFilter.getValue();

                List<Baggage> filteredBaggage = allBaggage.stream()
                        .filter(baggage ->
                                baggage.getBaggageId().toLowerCase().contains(searchText)
                                        || baggage.getPassengerName().toLowerCase().contains(searchText)
                                        || baggage.getFlightNumber().toLowerCase().contains(searchText)
                        )
                        .filter(baggage ->
                                selectedStatus == null || baggage.getStatus() == selectedStatus
                        )
                        .toList();

                baggageCountLabel.setText(
                        "Showing " + filteredBaggage.size() +
                                " of " + allBaggage.size() + " records"
                );

                filteredBaggage.forEach(baggage -> {

                    VBox baggageCard = new VBox(8);
                    baggageCard.setPadding(new Insets(18));

                    baggageCard.setStyle(
                            "-fx-background-color: white;" +
                                    "-fx-background-radius: 12;" +
                                    "-fx-border-color: #E2E8F0;" +
                                    "-fx-border-radius: 12;" +
                                    "-fx-border-width: 1;" +
                                    "-fx-effect: dropshadow(gaussian, rgba(15,23,42,0.05), 8, 0, 0, 2);"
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

            baggageSearchField.textProperty().addListener(
                    (observable, oldValue, newValue) ->
                            refreshBaggageList[0].run()
            );

            baggageStatusFilter.setOnAction(
                    event -> refreshBaggageList[0].run()
            );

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
                    baggageFilterBar,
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

            registerButton.setOnMouseEntered(event ->
                    registerButton.setStyle(
                            "-fx-background-color: #1D4ED8;" +
                                    "-fx-text-fill: white;" +
                                    "-fx-font-weight: bold;" +
                                    "-fx-padding: 10 20 10 20;" +
                                    "-fx-background-radius: 8;" +
                                    "-fx-cursor: hand;"
                    )
            );

            registerButton.setOnMouseExited(event ->
                    registerButton.setStyle(
                            "-fx-background-color: #2563EB;" +
                                    "-fx-text-fill: white;" +
                                    "-fx-font-weight: bold;" +
                                    "-fx-padding: 10 20 10 20;" +
                                    "-fx-background-radius: 8;" +
                                    "-fx-cursor: hand;"
                    )
            );

            VBox formCard = new VBox(16);

            formCard.setPadding(new Insets(25));
            formCard.setMaxWidth(650);
            formCard.setFillWidth(true);

            formCard.setStyle(
                    "-fx-background-color: white;" +
                            "-fx-background-radius: 14;" +
                            "-fx-border-color: #E2E8F0;" +
                            "-fx-border-radius: 14;" +
                            "-fx-effect: dropshadow(gaussian, rgba(15,23,42,0.06), 12, 0, 0, 3);"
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

            TextField staffSearchField = new TextField();
            staffSearchField.setPromptText("Search by staff ID, name, or flight...");
            staffSearchField.setMaxWidth(350);

            ComboBox<StaffRole> staffRoleFilter = new ComboBox<>();
            staffRoleFilter.getItems().add(null);
            staffRoleFilter.getItems().addAll(StaffRole.values());
            staffRoleFilter.setPromptText("All Roles");
            staffRoleFilter.setValue(null);
            staffRoleFilter.setMaxWidth(220);

            Label staffCountLabel = new Label();

            HBox staffFilterBar = new HBox(
                    12,
                    staffSearchField,
                    staffRoleFilter,
                    staffCountLabel
            );
            staffFilterBar.setAlignment(Pos.CENTER_LEFT);

            VBox staffList = new VBox(12);

            final Runnable[] refreshStaffList = new Runnable[1];

            refreshStaffList[0] = () -> {

                staffList.getChildren().clear();

                List<StaffMember> allStaff = airportSystem.getStaffService()
                        .getAllStaff();

                String searchText = staffSearchField.getText()
                        .trim()
                        .toLowerCase();

                StaffRole selectedRole = staffRoleFilter.getValue();

                List<StaffMember> filteredStaff = allStaff.stream()
                        .filter(staff ->
                                staff.getStaffId().toLowerCase().contains(searchText)
                                        || staff.getName().toLowerCase().contains(searchText)
                                        || (staff.getAssignedFlightNumber() != null
                                        && staff.getAssignedFlightNumber()
                                        .toLowerCase().contains(searchText))
                        )
                        .filter(staff ->
                                selectedRole == null || staff.getRole() == selectedRole
                        )
                        .toList();

                staffCountLabel.setText(
                        "Showing " + filteredStaff.size() +
                                " of " + allStaff.size() + " staff members"
                );

                filteredStaff.forEach(staff -> {

                    VBox staffCard = new VBox(8);
                    staffCard.setPadding(new Insets(18));

                    staffCard.setStyle(
                            "-fx-background-color: white;" +
                                    "-fx-background-radius: 12;" +
                                    "-fx-border-color: #E2E8F0;" +
                                    "-fx-border-radius: 12;" +
                                    "-fx-border-width: 1;" +
                                    "-fx-effect: dropshadow(gaussian, rgba(15,23,42,0.05), 8, 0, 0, 2);"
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

            staffSearchField.textProperty().addListener(
                    (observable, oldValue, newValue) ->
                            refreshStaffList[0].run()
            );

            staffRoleFilter.setOnAction(
                    event -> refreshStaffList[0].run()
            );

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
                    staffFilterBar,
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

            reportButton.setOnMouseEntered(event ->
                    reportButton.setStyle(
                            "-fx-background-color: #1D4ED8;" +
                                    "-fx-text-fill: white;" +
                                    "-fx-font-weight: bold;" +
                                    "-fx-padding: 10 20 10 20;" +
                                    "-fx-background-radius: 8;" +
                                    "-fx-cursor: hand;"
                    )
            );

            reportButton.setOnMouseExited(event ->
                    reportButton.setStyle(
                            "-fx-background-color: #2563EB;" +
                                    "-fx-text-fill: white;" +
                                    "-fx-font-weight: bold;" +
                                    "-fx-padding: 10 20 10 20;" +
                                    "-fx-background-radius: 8;" +
                                    "-fx-cursor: hand;"
                    )
            );

            VBox formCard = new VBox(16);

            formCard.setPadding(new Insets(25));
            formCard.setMaxWidth(650);
            formCard.setFillWidth(true);

            formCard.setStyle(
                    "-fx-background-color: white;" +
                            "-fx-background-radius: 14;" +
                            "-fx-border-color: #E2E8F0;" +
                            "-fx-border-radius: 14;" +
                            "-fx-effect: dropshadow(gaussian, rgba(15,23,42,0.06), 12, 0, 0, 3);"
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

            TextField incidentSearchField = new TextField();
            incidentSearchField.setPromptText("Search by ID, title, description, or location...");
            incidentSearchField.setMaxWidth(350);

            ComboBox<IncidentSeverity> severityFilter = new ComboBox<>();
            severityFilter.getItems().add(null);
            severityFilter.getItems().addAll(IncidentSeverity.values());
            severityFilter.setPromptText("All Severities");
            severityFilter.setValue(null);
            severityFilter.setMaxWidth(180);

            ComboBox<IncidentStatus> incidentStatusFilter = new ComboBox<>();
            incidentStatusFilter.getItems().add(null);
            incidentStatusFilter.getItems().addAll(IncidentStatus.values());
            incidentStatusFilter.setPromptText("All Statuses");
            incidentStatusFilter.setValue(null);
            incidentStatusFilter.setMaxWidth(180);

            Label incidentCountLabel = new Label();

            HBox incidentFilterBar = new HBox(
                    12,
                    incidentSearchField,
                    severityFilter,
                    incidentStatusFilter,
                    incidentCountLabel
            );
            incidentFilterBar.setAlignment(Pos.CENTER_LEFT);

            VBox incidentList = new VBox(12);

            final Runnable[] refreshIncidentList = new Runnable[1];

            refreshIncidentList[0] = () -> {

                incidentList.getChildren().clear();

                List<Incident> allIncidents = airportSystem.getIncidentService()
                        .getAllIncidents();

                String searchText = incidentSearchField.getText()
                        .trim()
                        .toLowerCase();

                IncidentSeverity selectedSeverity = severityFilter.getValue();
                IncidentStatus selectedStatus = incidentStatusFilter.getValue();

                List<Incident> filteredIncidents = allIncidents.stream()
                        .filter(incident ->
                                incident.getIncidentId().toLowerCase().contains(searchText)
                                        || incident.getTitle().toLowerCase().contains(searchText)
                                        || incident.getDescription().toLowerCase().contains(searchText)
                                        || incident.getLocation().toLowerCase().contains(searchText)
                        )
                        .filter(incident ->
                                selectedSeverity == null
                                        || incident.getSeverity() == selectedSeverity
                        )
                        .filter(incident ->
                                selectedStatus == null
                                        || incident.getStatus() == selectedStatus
                        )
                        .toList();

                incidentCountLabel.setText(
                        "Showing " + filteredIncidents.size() +
                                " of " + allIncidents.size() + " incidents"
                );

                filteredIncidents.forEach(incident -> {

                    VBox incidentCard = new VBox(8);
                    incidentCard.setPadding(new Insets(18));

                    String borderColor = switch (incident.getSeverity()) {
                        case CRITICAL -> "#DC2626";
                        case HIGH -> "#EA580C";
                        case MEDIUM -> "#D97706";
                        case LOW -> "#16A34A";
                    };

                    incidentCard.setStyle(
                            "-fx-background-color: white;" +
                                    "-fx-background-radius: 12;" +
                                    "-fx-border-color: " + borderColor + ";" +
                                    "-fx-border-width: 2;" +
                                    "-fx-border-radius: 12;" +
                                    "-fx-effect: dropshadow(gaussian, rgba(15,23,42,0.06), 8, 0, 0, 2);"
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

            incidentSearchField.textProperty().addListener(
                    (observable, oldValue, newValue) ->
                            refreshIncidentList[0].run()
            );

            severityFilter.setOnAction(
                    event -> refreshIncidentList[0].run()
            );

            incidentStatusFilter.setOnAction(
                    event -> refreshIncidentList[0].run()
            );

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
                    incidentFilterBar,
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

        content = new VBox(28);
        content.setPadding(new Insets(38, 42, 38, 42));
        content.setStyle("-fx-background-color: #F3F6FA;");

        Button refreshDashboardButton = new Button("↻ Refresh Dashboard");

        refreshDashboardButton.setStyle(
                "-fx-background-color: #2563EB;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-weight: bold;" +
                        "-fx-padding: 10 18 10 18;" +
                        "-fx-background-radius: 8;" +
                        "-fx-cursor: hand;"
        );

        refreshDashboardButton.setOnAction(event -> createDashboard());

        Button exportDashboardButton = new Button("↓ Export Dashboard Report");



        exportDashboardButton.setStyle(
                "-fx-background-color: #16803C;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-weight: bold;" +
                        "-fx-padding: 10 18 10 18;" +
                        "-fx-background-radius: 7;" +
                        "-fx-cursor: hand;"
        );

        exportDashboardButton.setOnAction(event -> exportDashboardReport());

        Button exportPdfButton = new Button("↓ Export PDF Report");

        exportPdfButton.setStyle(
                "-fx-background-color: #2563EB;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-weight: bold;" +
                        "-fx-padding: 10 18 10 18;" +
                        "-fx-background-radius: 7;" +
                        "-fx-cursor: hand;"
        );

        exportPdfButton.setOnAction(event -> exportDashboardPdf());

        Label heading = new Label("Airport Operations Dashboard");
        heading.setStyle(
                "-fx-font-size: 30px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-text-fill: #14213D;"
        );

        Label dashboardIncidentDescription = new Label(
                "Live overview from the SKYCONTROL component services"
        );
        dashboardIncidentDescription.setStyle(
                "-fx-font-size: 14px;" +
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

        List<StaffMember> allStaff =
                airportSystem.getStaffService().getAllStaff();

        long pilotCount = allStaff.stream()
                .filter(s -> s.getRole() == StaffRole.PILOT)
                .count();

        long cabinCrewCount = allStaff.stream()
                .filter(s -> s.getRole() == StaffRole.CABIN_CREW)
                .count();

        long groundStaffCount = allStaff.stream()
                .filter(s -> s.getRole() == StaffRole.GROUND_STAFF)
                .count();

        long securityCount = allStaff.stream()
                .filter(s -> s.getRole() == StaffRole.SECURITY)
                .count();

        long baggageHandlerCount = allStaff.stream()
                .filter(s -> s.getRole() == StaffRole.BAGGAGE_HANDLER)
                .count();

        long airTrafficControllerCount = allStaff.stream()
                .filter(s -> s.getRole() == StaffRole.AIR_TRAFFIC_CONTROLLER)
                .count();

        List<Baggage> allBaggage =
                airportSystem.getBaggageService().getAllBaggage();

        long registeredBaggage = allBaggage.stream()
                .filter(b -> b.getStatus() == BaggageStatus.REGISTERED)
                .count();

        long checkedInBaggage = allBaggage.stream()
                .filter(b -> b.getStatus() == BaggageStatus.CHECKED_IN)
                .count();

        long sortingBaggage = allBaggage.stream()
                .filter(b -> b.getStatus() == BaggageStatus.SORTING)
                .count();

        long inTransitBaggage = allBaggage.stream()
                .filter(b -> b.getStatus() == BaggageStatus.IN_TRANSIT)
                .count();

        long loadedBaggage = allBaggage.stream()
                .filter(b -> b.getStatus() == BaggageStatus.LOADED)
                .count();

        long deliveredBaggage = allBaggage.stream()
                .filter(b -> b.getStatus() == BaggageStatus.DELIVERED)
                .count();

        long lostBaggage = allBaggage.stream()
                .filter(b -> b.getStatus() == BaggageStatus.LOST)
                .count();

        List<Flight> flights =
                airportSystem.getFlightService().getAllFlights();

        long scheduledFlights = flights.stream()
                .filter(f -> f.getStatus() == FlightStatus.SCHEDULED)
                .count();

        long boardingFlights = flights.stream()
                .filter(f -> f.getStatus() == FlightStatus.BOARDING)
                .count();

        long delayedFlights = flights.stream()
                .filter(f -> f.getStatus() == FlightStatus.DELAYED)
                .count();

        long cancelledFlights = flights.stream()
                .filter(f -> f.getStatus() == FlightStatus.CANCELLED)
                .count();

        long departedFlights = flights.stream()
                .filter(f -> f.getStatus() == FlightStatus.DEPARTED)
                .count();

        long arrivedFlights = flights.stream()
                .filter(f -> f.getStatus() == FlightStatus.ARRIVED)
                .count();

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

        PieChart flightStatusChart = new PieChart();

        flightStatusChart.setTitle("Flight Status Overview");
        flightStatusChart.setLegendVisible(true);
        flightStatusChart.setLabelsVisible(true);

        flightStatusChart.getData().addAll(
                new PieChart.Data("Scheduled", scheduledFlights),
                new PieChart.Data("Boarding", boardingFlights),
                new PieChart.Data("Delayed", delayedFlights),
                new PieChart.Data("Cancelled", cancelledFlights),
                new PieChart.Data("Departed", departedFlights),
                new PieChart.Data("Arrived", arrivedFlights)
        );

        flightStatusChart.setPrefSize(480, 320);
        flightStatusChart.setMinHeight(300);


        List<Incident> allIncidents =
                airportSystem.getIncidentService().getAllIncidents();

        long lowIncidents = allIncidents.stream()
                .filter(i -> i.getSeverity() == IncidentSeverity.LOW)
                .count();

        long mediumIncidents = allIncidents.stream()
                .filter(i -> i.getSeverity() == IncidentSeverity.MEDIUM)
                .count();

        long highIncidents = allIncidents.stream()
                .filter(i -> i.getSeverity() == IncidentSeverity.HIGH)
                .count();

        long criticalIncidents = allIncidents.stream()
                .filter(i -> i.getSeverity() == IncidentSeverity.CRITICAL)
                .count();

        VBox incidentSection = createIncidentSection();

        Label quickActionsTitle = new Label("Quick Actions");

        quickActionsTitle.setStyle(
                "-fx-font-size: 19px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-text-fill: #14213D;"
        );

        Button flightsAction = new Button("✈  Manage Flights");
        Button gatesAction = new Button("▣  Manage Gates");
        Button baggageAction = new Button("▤  Track Baggage");
        Button incidentsAction = new Button("⚠  Report Incident");

        Button[] actionButtons = {
                flightsAction,
                gatesAction,
                baggageAction,
                incidentsAction
        };

        for (Button button : actionButtons) {
            button.setPrefHeight(45);
            button.setMaxWidth(Double.MAX_VALUE);
            button.setStyle(
                    "-fx-background-color: white;" +
                            "-fx-text-fill: #1D4ED8;" +
                            "-fx-font-size: 12px;" +
                            "-fx-font-weight: bold;" +
                            "-fx-padding: 12 16 12 16;" +
                            "-fx-background-radius: 9;" +
                            "-fx-border-color: #DCE5F2;" +
                            "-fx-border-radius: 9;" +
                            "-fx-cursor: hand;"
            );

            button.setOnMouseEntered(event ->
                    button.setStyle(
                            "-fx-background-color: #DBEAFE;" +
                                    "-fx-text-fill: #1D4ED8;" +
                                    "-fx-font-size: 12px;" +
                                    "-fx-font-weight: bold;" +
                                    "-fx-padding: 12 16 12 16;" +
                                    "-fx-background-radius: 9;" +
                                    "-fx-border-color: #93C5FD;" +
                                    "-fx-border-radius: 9;" +
                                    "-fx-cursor: hand;"
                    )
            );

            button.setOnMouseExited(event ->
                    button.setStyle(
                            "-fx-background-color: white;" +
                                    "-fx-text-fill: #1D4ED8;" +
                                    "-fx-font-size: 12px;" +
                                    "-fx-font-weight: bold;" +
                                    "-fx-padding: 12 16 12 16;" +
                                    "-fx-background-radius: 9;" +
                                    "-fx-border-color: #DCE5F2;" +
                                    "-fx-border-radius: 9;" +
                                    "-fx-cursor: hand;"
                    )
            );
        }

        flightsAction.setOnAction(event ->
                showModulePage(
                        "Flight Management",
                        "Manage airport flights and flight information."
                )
        );

        gatesAction.setOnAction(event ->
                showModulePage(
                        "Gate Management",
                        "Manage airport gates and flight gate assignments."
                )
        );

        baggageAction.setOnAction(event ->
                showModulePage(
                        "Baggage Management",
                        "Monitor and manage passenger baggage."
                )
        );

        incidentsAction.setOnAction(event ->
                showModulePage(
                        "Incident Management",
                        "Monitor and manage airport incidents."
                )
        );

        HBox quickActions = new HBox(12);
        quickActions.getChildren().addAll(actionButtons);

        for (Button button : actionButtons) {
            HBox.setHgrow(button, javafx.scene.layout.Priority.ALWAYS);
        }

        VBox quickActionsSection = new VBox(
                12,
                quickActionsTitle,
                quickActions
        );

        Label componentStatus = new Label(
                "System components running: " +
                        airportSystem.getComponentCount()
        );

        componentStatus.setStyle(
                "-fx-font-size: 13px;" +
                        "-fx-text-fill: #16803C;" +
                        "-fx-font-weight: bold;"
        );

        Label analyticsHeading = new Label("Operational Analytics");
        analyticsHeading.setStyle(
                "-fx-font-size: 20px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-text-fill: #1E293B;"
        );

        VBox flightAnalyticsCard = new VBox(12);
        flightAnalyticsCard.setPadding(new Insets(20));

        flightAnalyticsCard.setMinWidth(0);
        flightAnalyticsCard.setMaxWidth(Double.MAX_VALUE);
        flightAnalyticsCard.setPrefHeight(380);


        flightAnalyticsCard.setStyle(
                "-fx-background-color: white;" +
                        "-fx-background-radius: 12;" +
                        "-fx-border-color: #E2E8F0;" +
                        "-fx-border-radius: 12;"
        );

        flightAnalyticsCard.getChildren().add(flightStatusChart);

        long assignedGates = airportSystem.getGateService()
                .getAllGates()
                .stream()
                .filter(gate -> flights.stream()
                        .anyMatch(flight ->
                                airportSystem.getGateService()
                                        .getAssignedGate(flight.getFlightNumber())
                                        .map(assignedGate ->
                                                assignedGate.getGateId()
                                                        .equals(gate.getGateId())
                                        )
                                        .orElse(false)
                        )
                )
                .count();

        long availableGates = gateCount - assignedGates;

        PieChart gateStatusChart = new PieChart();

        gateStatusChart.setTitle("Gate Availability");
        gateStatusChart.setLegendVisible(true);
        gateStatusChart.setLabelsVisible(true);

        gateStatusChart.getData().addAll(
                new PieChart.Data("Available", availableGates),
                new PieChart.Data("Assigned", assignedGates)
        );

        gateStatusChart.setPrefSize(480, 320);
        gateStatusChart.setMinHeight(300);

        VBox gateAnalyticsCard = new VBox(12);
        gateAnalyticsCard.setPadding(new Insets(20));
        gateAnalyticsCard.setStyle(
                "-fx-background-color: white;" +
                        "-fx-background-radius: 12;" +
                        "-fx-border-color: #E2E8F0;" +
                        "-fx-border-radius: 12;"
        );

        gateAnalyticsCard.getChildren().add(gateStatusChart);

        PieChart baggageStatusChart = new PieChart();

        baggageStatusChart.setTitle("Baggage Status Overview");
        baggageStatusChart.setLegendVisible(true);
        baggageStatusChart.setLabelsVisible(true);

        baggageStatusChart.getData().addAll(
                new PieChart.Data("Registered", registeredBaggage),
                new PieChart.Data("Checked In", checkedInBaggage),
                new PieChart.Data("Sorting", sortingBaggage),
                new PieChart.Data("In Transit", inTransitBaggage),
                new PieChart.Data("Loaded", loadedBaggage),
                new PieChart.Data("Delivered", deliveredBaggage),
                new PieChart.Data("Lost", lostBaggage)
        );

        baggageStatusChart.setPrefSize(480, 320);
        baggageStatusChart.setMinHeight(300);

        VBox baggageAnalyticsCard = new VBox(12);
        baggageAnalyticsCard.setPadding(new Insets(20));

        baggageAnalyticsCard.setStyle(
                "-fx-background-color: white;" +
                        "-fx-background-radius: 12;" +
                        "-fx-border-color: #E2E8F0;" +
                        "-fx-border-radius: 12;"
        );

        baggageAnalyticsCard.getChildren().add(baggageStatusChart);

        PieChart staffRoleChart = new PieChart();

        staffRoleChart.setTitle("Staff Distribution by Role");
        staffRoleChart.setLegendVisible(true);
        staffRoleChart.setLabelsVisible(true);

        staffRoleChart.getData().addAll(
                new PieChart.Data("Pilots", pilotCount),
                new PieChart.Data("Cabin Crew", cabinCrewCount),
                new PieChart.Data("Ground Staff", groundStaffCount),
                new PieChart.Data("Security", securityCount),
                new PieChart.Data("Baggage Handlers", baggageHandlerCount),
                new PieChart.Data("Air Traffic Controllers", airTrafficControllerCount)
        );

        staffRoleChart.setPrefSize(480, 320);
        staffRoleChart.setMinHeight(300);

        VBox staffAnalyticsCard = new VBox(12);
        staffAnalyticsCard.setPadding(new Insets(20));

        staffAnalyticsCard.setStyle(
                "-fx-background-color: white;" +
                        "-fx-background-radius: 12;" +
                        "-fx-border-color: #E2E8F0;" +
                        "-fx-border-radius: 12;"
        );

        staffAnalyticsCard.getChildren().add(staffRoleChart);

        PieChart incidentSeverityChart = new PieChart();

        incidentSeverityChart.setTitle("Incident Severity Overview");
        incidentSeverityChart.setLegendVisible(true);
        incidentSeverityChart.setLabelsVisible(true);

        incidentSeverityChart.getData().addAll(
                new PieChart.Data("Low", lowIncidents),
                new PieChart.Data("Medium", mediumIncidents),
                new PieChart.Data("High", highIncidents),
                new PieChart.Data("Critical", criticalIncidents)
        );

        incidentSeverityChart.setPrefSize(480, 320);
        incidentSeverityChart.setMinHeight(300);

        VBox incidentAnalyticsCard = new VBox(12);
        incidentAnalyticsCard.setPadding(new Insets(20));

        incidentAnalyticsCard.setStyle(
                "-fx-background-color: white;" +
                        "-fx-background-radius: 12;" +
                        "-fx-border-color: #E2E8F0;" +
                        "-fx-border-radius: 12;"
        );

        incidentAnalyticsCard.getChildren().add(incidentSeverityChart);

        GridPane analyticsGrid = new GridPane();
        analyticsGrid.setHgap(20);
        analyticsGrid.setVgap(20);

        ColumnConstraints analyticsColumn = new ColumnConstraints();
        analyticsColumn.setPercentWidth(50);

        analyticsGrid.getColumnConstraints().addAll(
                new ColumnConstraints(),
                new ColumnConstraints()
        );

        analyticsGrid.getColumnConstraints().get(0).setPercentWidth(50);
        analyticsGrid.getColumnConstraints().get(1).setPercentWidth(50);

        analyticsGrid.setMaxWidth(Double.MAX_VALUE);

        analyticsGrid.add(flightAnalyticsCard, 0, 0);
        analyticsGrid.add(gateAnalyticsCard, 1, 0);

        analyticsGrid.add(baggageAnalyticsCard, 0, 1);
        analyticsGrid.add(staffAnalyticsCard, 1, 1);

        analyticsGrid.add(incidentAnalyticsCard, 0, 2, 2, 1);

        content.getChildren().addAll(
                heading,
                dashboardIncidentDescription,
                refreshDashboardButton,
                exportDashboardButton,
                exportPdfButton,
                statsGrid,
                analyticsHeading,
                analyticsGrid,
                quickActionsSection,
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

    private void exportDashboardReport() {

        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Save SKYCONTROL Dashboard Report");
        fileChooser.setInitialFileName("SKYCONTROL_Report.csv");

        fileChooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("CSV Files", "*.csv")
        );

        File selectedFile = fileChooser.showSaveDialog(
                root.getScene().getWindow()
        );

        if (selectedFile == null) {
            return;
        }

        try {

            File outputFile = selectedFile;

            if (!outputFile.getName().toLowerCase().endsWith(".csv")) {
                outputFile = new File(
                        selectedFile.getAbsolutePath() + ".csv"
                );
            }

            StringBuilder csv = new StringBuilder();

            // CSV column headings
            appendCsvRow(csv,
                    "Record Type",
                    "ID",
                    "Name / Title",
                    "Details",
                    "Status",
                    "Date / Time"
            );

            // Export flights
            for (Flight flight :
                    airportSystem.getFlightService().getAllFlights()) {

                appendCsvRow(csv,
                        "Flight",
                        flight.getFlightNumber(),
                        flight.getAirline(),
                        flight.getOrigin() + " to " + flight.getDestination(),
                        flight.getStatus().toString(),
                        flight.getScheduledTime().toString()
                );
            }

            // Export gates
            for (Gate gate :
                    airportSystem.getGateService().getAllGates()) {

                String assignedFlight =
                        airportSystem.getFlightService().getAllFlights()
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
                                .orElse("Available");

                appendCsvRow(csv,
                        "Gate",
                        gate.getGateId(),
                        gate.getTerminal(),
                        "Capacity: " + gate.getCapacity(),
                        assignedFlight.equals("Available")
                                ? "Available"
                                : "Assigned",
                        ""
                );
            }

            // Export baggage
            for (Baggage baggage :
                    airportSystem.getBaggageService().getAllBaggage()) {

                appendCsvRow(csv,
                        "Baggage",
                        baggage.getBaggageId(),
                        baggage.getPassengerName(),
                        "Flight: " + baggage.getFlightNumber()
                                + "; Weight: " + baggage.getWeight() + " kg",
                        baggage.getStatus().toString(),
                        ""
                );
            }

            // Export staff
            for (StaffMember staff :
                    airportSystem.getStaffService().getAllStaff()) {

                String assignedFlight =
                        staff.getAssignedFlightNumber() == null
                                ? "Not assigned"
                                : staff.getAssignedFlightNumber();

                appendCsvRow(csv,
                        "Staff",
                        staff.getStaffId(),
                        staff.getName(),
                        "Role: " + staff.getRole()
                                + "; Assigned Flight: " + assignedFlight,
                        staff.getRole().toString(),
                        ""
                );
            }

            // Export incidents
            for (Incident incident :
                    airportSystem.getIncidentService().getAllIncidents()) {

                appendCsvRow(csv,
                        "Incident",
                        incident.getIncidentId(),
                        incident.getTitle(),
                        "Description: " + incident.getDescription()
                                + "; Location: " + incident.getLocation(),
                        incident.getSeverity() + " / " + incident.getStatus(),
                        incident.getReportedAt().toString()
                );
            }

            Files.writeString(
                    outputFile.toPath(),
                    "\uFEFF" + csv,
                    StandardCharsets.UTF_8
            );

            Alert successAlert = new Alert(Alert.AlertType.INFORMATION);
            successAlert.setTitle("Export Successful");
            successAlert.setHeaderText("Dashboard report exported!");
            successAlert.setContentText(
                    "Your report was saved to:\n"
                            + outputFile.getAbsolutePath()
            );
            successAlert.showAndWait();

        } catch (IOException exception) {

            Alert errorAlert = new Alert(Alert.AlertType.ERROR);
            errorAlert.setTitle("Export Failed");
            errorAlert.setHeaderText("Could not export dashboard report");
            errorAlert.setContentText(exception.getMessage());
            errorAlert.showAndWait();
        }
    }

    private void appendCsvRow(StringBuilder csv, String... values) {

        for (int i = 0; i < values.length; i++) {

            String value = values[i] == null ? "" : values[i];

            csv.append("\"")
                    .append(value.replace("\"", "\"\""))
                    .append("\"");

            if (i < values.length - 1) {
                csv.append(",");
            }
        }

        csv.append(System.lineSeparator());
    }

    private void exportDashboardPdf() {

        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Save SKYCONTROL PDF Report");
        fileChooser.setInitialFileName("SKYCONTROL_Detailed_Report.pdf");

        fileChooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("PDF Files", "*.pdf")
        );

        File selectedFile = fileChooser.showSaveDialog(
                root.getScene().getWindow()
        );

        if (selectedFile == null) {
            return;
        }

        File outputFile = selectedFile;

        if (!outputFile.getName().toLowerCase().endsWith(".pdf")) {
            outputFile = new File(selectedFile.getAbsolutePath() + ".pdf");
        }

        try (PDDocument document = new PDDocument()) {

            PdfReportWriter report = new PdfReportWriter(document);

            List<Flight> flights =
                    airportSystem.getFlightService().getAllFlights();

            List<Gate> gates =
                    airportSystem.getGateService().getAllGates();

            List<Baggage> baggageItems =
                    airportSystem.getBaggageService().getAllBaggage();

            List<StaffMember> staffMembers =
                    airportSystem.getStaffService().getAllStaff();

            List<Incident> incidents =
                    airportSystem.getIncidentService().getAllIncidents();

            // -------------------------------------------------
            // REPORT TITLE AND SUMMARY
            // -------------------------------------------------

            report.heading("SKYCONTROL");
            report.line("Intelligent Airport Operations Report");
            report.line("Generated: " + java.time.LocalDateTime.now());
            report.line(" ");

            report.heading("1. Airport Management Summary");

            report.line("Total Flights: " + flights.size());
            report.line("Registered Gates: " + gates.size());
            report.line("Baggage Items: " + baggageItems.size());
            report.line("Staff Members: " + staffMembers.size());
            report.line("Reported Incidents: " + incidents.size());

            report.line(" ");

            // -------------------------------------------------
            // FLIGHT DETAILS
            // -------------------------------------------------

            report.heading("2. Flight Management Details");

            report.tableHeader(
                    "Flight Number | Airline | Route | Status"
            );

            if (flights.isEmpty()) {
                report.tableRow("No flight records available.");
            } else {
                for (Flight flight : flights) {

                    report.tableRow(
                            flight.getFlightNumber()
                                    + " | "
                                    + flight.getAirline()
                                    + " | "
                                    + flight.getOrigin()
                                    + " to "
                                    + flight.getDestination()
                                    + " | "
                                    + flight.getStatus()
                    );

                    report.tableRow(
                            "Scheduled Time: "
                                    + flight.getScheduledTime()
                    );
                }
            }

            report.line(" ");

            // -------------------------------------------------
            // GATE DETAILS
            // -------------------------------------------------

            report.heading("3. Gate Management Details");

            report.tableHeader(
                    "Gate ID | Terminal | Capacity | Assignment"
            );

            if (gates.isEmpty()) {
                report.tableRow("No gate records available.");
            } else {
                for (Gate gate : gates) {

                    String assignedFlight =
                            flights.stream()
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
                                    .orElse("Available");

                    report.tableRow(
                            gate.getGateId()
                                    + " | "
                                    + gate.getTerminal()
                                    + " | "
                                    + gate.getCapacity()
                                    + " | "
                                    + assignedFlight
                    );
                }
            }

            report.line(" ");

            // -------------------------------------------------
            // BAGGAGE SUMMARY AND DETAILS
            // -------------------------------------------------

            report.heading("4. Baggage Management");

            report.line("Total Baggage Items: " + baggageItems.size());

            for (BaggageStatus status : BaggageStatus.values()) {

                long count = baggageItems.stream()
                        .filter(item -> item.getStatus() == status)
                        .count();

                report.line(status + ": " + count);
            }

            report.tableHeader(
                    "Baggage ID | Passenger | Flight | Weight | Status"
            );

            if (baggageItems.isEmpty()) {
                report.tableRow("No baggage records available.");
            } else {
                for (Baggage baggage : baggageItems) {

                    report.tableRow(
                            baggage.getBaggageId()
                                    + " | "
                                    + baggage.getPassengerName()
                                    + " | "
                                    + baggage.getFlightNumber()
                                    + " | "
                                    + baggage.getWeight()
                                    + " kg | "
                                    + baggage.getStatus()
                    );
                }
            }

            report.line(" ");

            // -------------------------------------------------
            // STAFF SUMMARY AND DETAILS
            // -------------------------------------------------

            report.heading("5. Staff Management");

            report.line("Total Staff Members: " + staffMembers.size());

            for (StaffRole role : StaffRole.values()) {

                long count = staffMembers.stream()
                        .filter(staff -> staff.getRole() == role)
                        .count();

                report.line(role + ": " + count);
            }

            report.tableHeader(
                    "Staff ID | Name | Role | Assigned Flight"
            );

            if (staffMembers.isEmpty()) {
                report.tableRow("No staff records available.");
            } else {
                for (StaffMember staff : staffMembers) {

                    String assignedFlight =
                            staff.getAssignedFlightNumber() == null
                                    ? "Not assigned"
                                    : staff.getAssignedFlightNumber();

                    report.tableRow(
                            staff.getStaffId()
                                    + " | "
                                    + staff.getName()
                                    + " | "
                                    + staff.getRole()
                                    + " | "
                                    + assignedFlight
                    );
                }
            }

            report.line(" ");

            // -------------------------------------------------
            // INCIDENT SUMMARY AND DETAILS
            // -------------------------------------------------

            report.heading("6. Incident Management");

            report.line("Total Reported Incidents: " + incidents.size());

            for (IncidentSeverity severity : IncidentSeverity.values()) {

                long count = incidents.stream()
                        .filter(incident ->
                                incident.getSeverity() == severity
                        )
                        .count();

                report.line(severity + " Severity: " + count);
            }

            report.tableHeader(
                    "Incident ID | Title | Severity | Status"
            );

            if (incidents.isEmpty()) {
                report.tableRow("No incident records available.");
            } else {
                for (Incident incident : incidents) {

                    report.tableRow(
                            incident.getIncidentId()
                                    + " | "
                                    + incident.getTitle()
                                    + " | "
                                    + incident.getSeverity()
                                    + " | "
                                    + incident.getStatus()
                    );

                    report.tableRow(
                            "Location: " + incident.getLocation()
                    );

                    report.tableRow(
                            "Description: " + incident.getDescription()
                    );

                    report.tableRow(
                            "Reported At: " + incident.getReportedAt()
                    );

                    report.line(" ");
                }
            }

            // -------------------------------------------------
            // SYSTEM COMPONENTS
            // -------------------------------------------------

            report.heading("7. System Components");

            report.line("1. Flight Management");
            report.line("2. Gate Management");
            report.line("3. Baggage Management");
            report.line("4. Flight Scheduling");
            report.line("5. Staff Management");
            report.line("6. Incident Management");

            report.line(" ");
            report.line("End of SKYCONTROL Airport Operations Report.");

            report.close();

            document.save(outputFile);

            Alert successAlert = new Alert(Alert.AlertType.INFORMATION);
            successAlert.setTitle("PDF Export Successful");
            successAlert.setHeaderText("Detailed SKYCONTROL report created!");
            successAlert.setContentText(
                    "Saved to:\n" + outputFile.getAbsolutePath()
            );
            successAlert.showAndWait();

        } catch (IOException exception) {

            Alert errorAlert = new Alert(Alert.AlertType.ERROR);
            errorAlert.setTitle("PDF Export Failed");
            errorAlert.setHeaderText("Could not generate PDF report");
            errorAlert.setContentText(exception.getMessage());
            errorAlert.showAndWait();
        }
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


    private static class PdfReportWriter {

        private final PDDocument document;
        private PDPageContentStream stream;
        private float y;
        private int pageNumber = 0;

        private static final float LEFT = 50;
        private static final float BOTTOM = 65;
        private static final float PAGE_WIDTH = PDRectangle.A4.getWidth();

        PdfReportWriter(PDDocument document) throws IOException {
            this.document = document;
            newPage();
        }

        private void newPage() throws IOException {

            // Finish the previous page with its footer.
            if (stream != null) {
                writeFooter();
                stream.close();
            }

            PDPage page = new PDPage(PDRectangle.A4);
            document.addPage(page);

            pageNumber++;

            stream = new PDPageContentStream(document, page);

            // Professional report header.
            writeText(
                    "SKYCONTROL",
                    19,
                    LEFT,
                    805,
                    Standard14Fonts.FontName.HELVETICA_BOLD
            );

            writeText(
                    "INTELLIGENT AIRPORT OPERATIONS",
                    8,
                    LEFT,
                    790,
                    Standard14Fonts.FontName.HELVETICA_BOLD
            );

            // Header separator.
            stream.setLineWidth(1);
            stream.moveTo(LEFT, 778);
            stream.lineTo(PAGE_WIDTH - LEFT, 778);
            stream.stroke();

            y = 755;
        }

        private void writeFooter() throws IOException {

            // Footer separator.
            stream.setLineWidth(0.7f);
            stream.moveTo(LEFT, 48);
            stream.lineTo(PAGE_WIDTH - LEFT, 48);
            stream.stroke();

            writeText(
                    "SKYCONTROL | AIRPORT OPERATIONS MANAGEMENT",
                    8,
                    LEFT,
                    32,
                    Standard14Fonts.FontName.HELVETICA_BOLD
            );

            writeText(
                    "Page " + pageNumber,
                    8,
                    PAGE_WIDTH - LEFT - 55,
                    32,
                    Standard14Fonts.FontName.HELVETICA
            );
        }

        void ensureSpace(float requiredHeight) throws IOException {

            if (y - requiredHeight < BOTTOM) {
                newPage();
            }
        }

        void heading(String text) throws IOException {

            ensureSpace(35);

            y -= 20;

            writeText(
                    text,
                    15,
                    LEFT,
                    y,
                    Standard14Fonts.FontName.HELVETICA_BOLD
            );

            y -= 12;
        }

        void line(String text) throws IOException {

            ensureSpace(20);

            writeText(
                    text,
                    9,
                    LEFT,
                    y,
                    Standard14Fonts.FontName.HELVETICA
            );

            y -= 16;
        }

        void tableHeader(String text) throws IOException {

            ensureSpace(24);

            writeText(
                    text,
                    9,
                    LEFT,
                    y,
                    Standard14Fonts.FontName.HELVETICA_BOLD
            );

            y -= 18;
        }

        void tableRow(String text) throws IOException {

            ensureSpace(20);

            writeText(
                    text,
                    8,
                    LEFT,
                    y,
                    Standard14Fonts.FontName.HELVETICA
            );

            y -= 15;
        }

        private void writeText(
                String text,
                float fontSize,
                float x,
                float positionY,
                Standard14Fonts.FontName fontName
        ) throws IOException {

            String safeText = text == null ? "" : text;

            safeText = safeText
                    .replace("\n", " ")
                    .replace("\r", " ");

            if (safeText.length() > 115) {
                safeText = safeText.substring(0, 112) + "...";
            }

            stream.beginText();

            stream.setFont(
                    new PDType1Font(fontName),
                    fontSize
            );

            stream.newLineAtOffset(x, positionY);
            stream.showText(safeText);
            stream.endText();
        }

        void close() throws IOException {

            if (stream != null) {
                writeFooter();
                stream.close();
                stream = null;
            }
        }
    }

}
