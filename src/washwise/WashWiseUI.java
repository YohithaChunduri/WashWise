
package washwise;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import java.time.LocalDate;

public class WashWiseUI {

    private BookingService bookingService;

    private TextField studentNameField;
    private TextField roomNumberField;
    private ComboBox<String> machineBox;
    private ComboBox<String> timeSlotBox;
    private DatePicker datePicker;

    private TableView<Booking> bookingTable;
    private ObservableList<Booking> bookingList;

    private Label totalBookingsLabel;
    private Label activeBookingsLabel;
    private Label cancelledBookingsLabel;

    private final String teal = "#087E78";
    private final String darkTeal = "#099790";
    private final String textColor = "#263F3D";

    public void show(Stage primaryStage) {

        bookingService = new BookingService();

        // Main layout
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: #e1fbfb;");

        
        // Header
        Label title = new Label("WASHWISE");

        title.setStyle(
            "-fx-font-size: 34px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: white;"
        );

        Label subtitle = new Label(
            "HOSTEL LAUNDRY SLOT & TOKEN MANAGEMENT SYSTEM"
        );

        subtitle.setStyle(
            "-fx-font-size: 13px;" +
            "-fx-font-weight: normal;" +
            "-fx-text-fill: #D5E9E5;"
        );

        // Small decorative line
        Region accentLine = new Region();

        accentLine.setPrefSize(85, 3);
        accentLine.setMaxSize(85, 3);

        accentLine.setStyle(
            "-fx-background-color: #8DD6CA;" +
            "-fx-background-radius: 5;"
        );

        VBox header = new VBox(9);

        header.getChildren().addAll(
            title,
            subtitle,
            accentLine
        );

        header.setAlignment(Pos.CENTER);

        header.setPadding(new Insets(25, 20, 25, 20));

        header.setStyle(
            "-fx-background-color: #128c86;"
        );

        root.setTop(header);


        // Main content
        VBox content = new VBox(20);
        content.setPadding(new Insets(25, 30, 25, 30));

        // Dashboard heading
        Label dashboardTitle = new Label("Dashboard");
        dashboardTitle.setStyle(
            "-fx-font-size: 25px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: " + darkTeal + ";"
        );

        Label description = new Label(
            "Manage laundry slots and track your bookings."
        );
        description.setStyle(
            "-fx-font-size: 14px;" +
            "-fx-text-fill: #71817F;"
        );

        Region headingLine = new Region();
        headingLine.setPrefHeight(3);
        headingLine.setMaxWidth(Double.MAX_VALUE);
        headingLine.setStyle("-fx-background-color: #C9E5E1;");

        VBox dashboardHeading = new VBox(
            8, dashboardTitle, description, headingLine
        );

        // Summary labels
        totalBookingsLabel = new Label();
        activeBookingsLabel = new Label();
        cancelledBookingsLabel = new Label();

        // Summary cards
        HBox summarySection = new HBox(15);

        summarySection.getChildren().addAll(
            createSummaryCard("TOTAL BOOKINGS", totalBookingsLabel, "#087E78"),
            createSummaryCard("ACTIVE BOOKINGS", activeBookingsLabel, "#25804B"),
            createSummaryCard("CANCELLED BOOKINGS", cancelledBookingsLabel, "#B64242")
        );

        // Booking form heading
        Label formTitle = createSectionTitle("New Laundry Booking");

        studentNameField = new TextField();
        studentNameField.setPromptText("Enter student name");

        roomNumberField = new TextField();
        roomNumberField.setPromptText("Enter room number");

        machineBox = new ComboBox<>();
        machineBox.getItems().addAll(
            "Machine 1", "Machine 2", "Machine 3"
        );
        machineBox.setPromptText("Select machine");

        datePicker = new DatePicker(LocalDate.now());

        datePicker.setDayCellFactory(picker -> new DateCell() {
            @Override
            public void updateItem(LocalDate date, boolean empty) {
                super.updateItem(date, empty);
                if (date.isBefore(LocalDate.now())) {
                    setDisable(true);
                }
            }
        });

        timeSlotBox = new ComboBox<>();
        timeSlotBox.getItems().addAll(
            "08:00 AM - 09:00 AM",
            "09:00 AM - 10:00 AM",
            "10:00 AM - 11:00 AM",
            "11:00 AM - 12:00 PM",
            "12:00 PM - 01:00 PM",
            "01:00 PM - 02:00 PM",
            "02:00 PM - 03:00 PM",
            "03:00 PM - 04:00 PM",
            "04:00 PM - 05:00 PM"
        );
        timeSlotBox.setPromptText("Select time slot");

        // Form grid
        GridPane formGrid = new GridPane();
        formGrid.setHgap(20);
        formGrid.setVgap(16);
        formGrid.setPadding(new Insets(15, 5, 10, 5));

        addFormField(formGrid, "Student Name", studentNameField, 0, 0);
        addFormField(formGrid, "Room Number", roomNumberField, 2, 0);
        addFormField(formGrid, "Washing Machine", machineBox, 0, 1);
        addFormField(formGrid, "Booking Date", datePicker, 2, 1);
        addFormField(formGrid, "Time Slot", timeSlotBox, 0, 2);

        // Book button
        Button bookButton = new Button("Book Laundry Slot");
        bookButton.setStyle(
            "-fx-background-color: " + teal + ";" +
            "-fx-text-fill: white;" +
            "-fx-font-size: 14px;" +
            "-fx-font-weight: bold;" +
            "-fx-padding: 11 22 11 22;" +
            "-fx-background-radius: 6;" +
            "-fx-cursor: hand;"
        );

        formGrid.add(bookButton, 1, 3);

        VBox formCard = createCard(formTitle, formGrid);

        // Bookings section
        Label tableTitle = createSectionTitle("My Bookings");

        Label tableDescription = new Label(
            "View and manage your laundry reservations."
        );
        tableDescription.setStyle(
            "-fx-font-size: 13px;" +
            "-fx-text-fill: #71817F;"
        );

        bookingTable = new TableView<>();

        TableColumn<Booking, String> nameColumn =
            new TableColumn<>("Student Name");
        nameColumn.setCellValueFactory(
            new PropertyValueFactory<>("studentName")
        );

        TableColumn<Booking, String> roomColumn =
            new TableColumn<>("Room");
        roomColumn.setCellValueFactory(
            new PropertyValueFactory<>("roomNumber")
        );

        TableColumn<Booking, String> machineColumn =
            new TableColumn<>("Machine");
        machineColumn.setCellValueFactory(
            new PropertyValueFactory<>("machine")
        );

        TableColumn<Booking, String> dateColumn =
            new TableColumn<>("Date");
        dateColumn.setCellValueFactory(
            new PropertyValueFactory<>("date")
        );

        TableColumn<Booking, String> timeColumn =
            new TableColumn<>("Time Slot");
        timeColumn.setCellValueFactory(
            new PropertyValueFactory<>("timeSlot")
        );

        TableColumn<Booking, String> tokenColumn =
            new TableColumn<>("Booking Token");
        tokenColumn.setCellValueFactory(
            new PropertyValueFactory<>("token")
        );

        TableColumn<Booking, String> statusColumn =
            new TableColumn<>("Status");
        statusColumn.setCellValueFactory(
            new PropertyValueFactory<>("status")
        );

        bookingTable.getColumns().addAll(
            nameColumn, roomColumn, machineColumn,
            dateColumn, timeColumn, tokenColumn, statusColumn
        );

        bookingTable.setColumnResizePolicy(
            TableView.CONSTRAINED_RESIZE_POLICY
        );

        bookingTable.setPrefHeight(250);
        bookingTable.setPlaceholder(
            new Label("No bookings available yet.")
        );

        bookingTable.setStyle(
            "-fx-font-size: 13px;" +
            "-fx-background-color: white;" +
            "-fx-border-color: #E1EBE9;" +
            "-fx-border-radius: 6;"
        );

        bookingList = FXCollections.observableArrayList(
            bookingService.getAllBookings()
        );
        bookingTable.setItems(bookingList);

        // Cancel button
        Button cancelButton = new Button("Cancel Selected Booking");
        cancelButton.setStyle(
            "-fx-background-color: #B64242;" +
            "-fx-text-fill: white;" +
            "-fx-font-size: 13px;" +
            "-fx-font-weight: bold;" +
            "-fx-padding: 10 18 10 18;" +
            "-fx-background-radius: 6;" +
            "-fx-cursor: hand;"
        );

        HBox tableActions = new HBox(cancelButton);
        tableActions.setAlignment(Pos.CENTER_RIGHT);

        VBox tableCard = createCard(
            tableTitle, tableDescription, bookingTable, tableActions
        );

        // Booking action
        bookButton.setOnAction(event -> {

            String studentName = studentNameField.getText().trim();
            String roomNumber = roomNumberField.getText().trim();
            String machine = machineBox.getValue();
            String timeSlot = timeSlotBox.getValue();
            LocalDate selectedDate = datePicker.getValue();

            if (studentName.isEmpty() ||
                roomNumber.isEmpty() ||
                machine == null ||
                timeSlot == null ||
                selectedDate == null) {

                showAlert(
                    "Missing Details",
                    "Please fill in all booking details."
                );
                return;
            }

            boolean success = bookingService.createBooking(
                studentName,
                roomNumber,
                machine,
                selectedDate.toString(),
                timeSlot
            );

            if (success) {

                refreshTable();

                showAlert(
                    "Booking Successful",
                    "Your laundry slot has been booked successfully!"
                );

                studentNameField.clear();
                roomNumberField.clear();
                machineBox.getSelectionModel().clearSelection();
                timeSlotBox.getSelectionModel().clearSelection();
                datePicker.setValue(LocalDate.now());

            } else {

                showAlert(
                    "Slot Unavailable",
                    "This machine is already booked for the selected slot."
                );
            }
        });

        // Cancellation action
        cancelButton.setOnAction(event -> {

            Booking selectedBooking =
                bookingTable.getSelectionModel().getSelectedItem();

            if (selectedBooking == null) {
                showAlert(
                    "No Booking Selected",
                    "Please select a booking from the table."
                );
                return;
            }

            boolean cancelled = bookingService.cancelBooking(
                selectedBooking.getToken()
            );

            if (cancelled) {
                refreshTable();
                showAlert(
                    "Booking Cancelled",
                    "The selected booking has been cancelled."
                );
            } else {
                showAlert(
                    "Cancellation Failed",
                    "This booking is already cancelled."
                );
            }
        });

        // Update summary
        updateSummary();

        content.getChildren().addAll(
            dashboardHeading,
            summarySection,
            formCard,
            tableCard
        );

        ScrollPane scrollPane = new ScrollPane(content);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle(
            "-fx-background: #F3F7F7;" +
            "-fx-background-color: #F3F7F7;"
        );

        root.setCenter(scrollPane);

        Scene scene = new Scene(root, 1100, 750);

        primaryStage.setTitle("WashWise - Laundry Management");
        primaryStage.setMinWidth(900);
        primaryStage.setMinHeight(650);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    // Create a summary card
    private VBox createSummaryCard(
        String heading, Label value, String color
    ) {

        Label title = new Label(heading);
        title.setStyle(
            "-fx-font-size: 12px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #71817F;"
        );

        value.setStyle(
            "-fx-font-size: 23px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: " + color + ";"
        );

        VBox card = new VBox(10, title, value);
        card.setPadding(new Insets(18));
        card.setAlignment(Pos.CENTER_LEFT);
        card.setPrefHeight(90);
        card.setMaxWidth(Double.MAX_VALUE);
        card.setStyle(
            "-fx-background-color: white;" +
            "-fx-background-radius: 8;" +
            "-fx-border-color: #E2ECEA;" +
            "-fx-border-radius: 8;"
        );

        HBox.setHgrow(card, Priority.ALWAYS);
        return card;
    }

    // Create a section title
    private Label createSectionTitle(String text) {

        Label label = new Label(text);
        label.setStyle(
            "-fx-font-size: 19px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: " + darkTeal + ";"
        );

        return label;
    }

    // Create a white card
    private VBox createCard(javafx.scene.Node... nodes) {

        VBox card = new VBox(14);
        card.getChildren().addAll(nodes);
        card.setPadding(new Insets(22));
        card.setStyle(
            "-fx-background-color: white;" +
            "-fx-background-radius: 9;" +
            "-fx-border-color: #E2ECEA;" +
            "-fx-border-radius: 9;"
        );

        return card;
    }

    // Add a form field with its label
    private void addFormField(
        GridPane grid, String text,
        javafx.scene.Node field, int column, int row
    ) {

        Label label = new Label(text);
        label.setStyle(
            "-fx-font-size: 13px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: " + textColor + ";"
        );

        if (field instanceof Control) {
            ((Control) field).setPrefWidth(240);
        }

        grid.add(label, column, row);
        grid.add(field, column + 1, row);
    }

    // Refresh table and summary
    private void refreshTable() {

        bookingList.setAll(bookingService.getAllBookings());
        updateSummary();
    }

    // Calculate summary
    private void updateSummary() {

        int total = bookingService.getAllBookings().size();
        int active = 0;
        int cancelled = 0;

        for (Booking booking : bookingService.getAllBookings()) {

            if (booking.getStatus().equals("Booked")) {
                active++;
            } else if (booking.getStatus().equals("Cancelled")) {
                cancelled++;
            }
        }

        totalBookingsLabel.setText(String.valueOf(total));
        activeBookingsLabel.setText(String.valueOf(active));
        cancelledBookingsLabel.setText(String.valueOf(cancelled));
    }

    // Display alerts
    private void showAlert(String title, String message) {

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
