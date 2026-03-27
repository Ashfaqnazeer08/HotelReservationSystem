package com.example.hotelreservation.controller;

import com.example.hotelreservation.model.Reservation;
import com.example.hotelreservation.service.ReservationService;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.time.LocalDate;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class DashboardController {

    private final ReservationService service = new ReservationService();

    @FXML private TextField nameField;
    @FXML private TextField addressField;
    @FXML private TextField contactField;
    @FXML private ComboBox<String> roomTypeBox;
    @FXML private DatePicker checkInPicker;
    @FXML private DatePicker checkOutPicker;
    @FXML private Label messageLabel;

    @FXML private TextField searchField;

    @FXML private TableView<Reservation> tableView;
    @FXML private TableColumn<Reservation, Integer> colId;
    @FXML private TableColumn<Reservation, String> colName;
    @FXML private TableColumn<Reservation, Integer> colRoom;
    @FXML private TableColumn<Reservation, LocalDate> colCheckIn;
    @FXML private TableColumn<Reservation, LocalDate> colCheckOut;
    @FXML private Label billLabel;

    @FXML private DatePicker reportDatePicker;
    @FXML private Label revenueLabel;
    @FXML private TableView<Reservation> reportTable;
    @FXML private TableColumn<Reservation, Integer> rColId;
    @FXML private TableColumn<Reservation, String> rColName;
    @FXML private TableColumn<Reservation, Integer> rColRoom;
    // =========================
    // INITIALIZE
    // =========================
    @FXML
    public void initialize() {

        roomTypeBox.getItems().addAll("Single", "Double", "Deluxe");

        colId.setCellValueFactory(data ->
                new javafx.beans.property.SimpleIntegerProperty(data.getValue().getReservationId()).asObject());

        colName.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(data.getValue().getGuestName()));

        colRoom.setCellValueFactory(data ->
                new javafx.beans.property.SimpleIntegerProperty(data.getValue().getRoomTypeId()).asObject());

        colCheckIn.setCellValueFactory(data ->
                new javafx.beans.property.SimpleObjectProperty<>(data.getValue().getCheckInDate()));

        colCheckOut.setCellValueFactory(data ->
                new javafx.beans.property.SimpleObjectProperty<>(data.getValue().getCheckOutDate()));

        rColId.setCellValueFactory(data ->
                new javafx.beans.property.SimpleIntegerProperty(data.getValue().getReservationId()).asObject());

        rColName.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(data.getValue().getGuestName()));

        rColRoom.setCellValueFactory(data ->
                new javafx.beans.property.SimpleIntegerProperty(data.getValue().getRoomTypeId()).asObject());

        loadTable();

        // Populate form on row click
        tableView.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, r) -> {
            if (r != null) {
                nameField.setText(r.getGuestName());
                addressField.setText(r.getAddress());
                contactField.setText(r.getContactNumber());
                checkInPicker.setValue(r.getCheckInDate());
                checkOutPicker.setValue(r.getCheckOutDate());
            }
        });
    }

    // =========================
    // LOAD TABLE
    // =========================
    private void loadTable() {
        tableView.getItems().setAll(service.getAllReservations());
    }

    // =========================
    // ADD
    // =========================
    @FXML
    private void handleAddReservation() {

        Reservation r = buildReservation();

        if (service.addReservation(r)) {
            messageLabel.setText("Reservation added successfully.");
            clearFields();
            loadTable();
        } else {
            messageLabel.setText("Failed to add reservation.");
        }
    }

    // =========================
    // UPDATE
    // =========================
    @FXML
    private void handleUpdateReservation() {

        Reservation selected = tableView.getSelectionModel().getSelectedItem();

        if (selected == null) {
            messageLabel.setText("Select a record to update.");
            return;
        }

        Reservation r = buildReservation();
        r.setReservationId(selected.getReservationId());

        if (service.updateReservation(r)) {
            messageLabel.setText("Updated successfully.");
            loadTable();
        } else {
            messageLabel.setText("Update failed.");
        }
    }

    // =========================
    // DELETE
    // =========================
    @FXML
    private void handleDeleteReservation() {

        Reservation selected = tableView.getSelectionModel().getSelectedItem();

        if (selected == null) {
            messageLabel.setText("Select a record to delete.");
            return;
        }

        if (service.deleteReservation(selected.getReservationId())) {
            messageLabel.setText("Deleted successfully.");
            clearFields();
            loadTable();
        } else {
            messageLabel.setText("Delete failed.");
        }
    }

    // =========================
    // SEARCH
    // =========================
    @FXML
    private void handleSearch() {

        String keyword = searchField.getText();

        if (keyword == null || keyword.isBlank()) {
            loadTable();
            return;
        }

        tableView.getItems().setAll(
                service.getAllReservations().stream()
                        .filter(r -> r.getGuestName().toLowerCase().contains(keyword.toLowerCase()))
                        .toList()
        );
    }

    // =========================
    // BUILD OBJECT
    // =========================
    private Reservation buildReservation() {

        String roomType = roomTypeBox.getValue();

        int roomTypeId = switch (roomType) {
            case "Single" -> 1;
            case "Double" -> 2;
            case "Deluxe" -> 3;
            default -> 0;
        };

        return new Reservation(
                nameField.getText(),
                addressField.getText(),
                contactField.getText(),
                roomTypeId,
                1,
                checkInPicker.getValue(),
                checkOutPicker.getValue()
        );
    }

    // =========================
    // CLEAR FORM
    // =========================
    private void clearFields() {
        nameField.clear();
        addressField.clear();
        contactField.clear();
        roomTypeBox.setValue(null);
        checkInPicker.setValue(null);
        checkOutPicker.setValue(null);
    }
    @FXML
    private void handleCalculateBill() {

        Reservation selected = tableView.getSelectionModel().getSelectedItem();

        if (selected == null) {
            billLabel.setText("Select a reservation first.");
            return;
        }

        double total = service.calculateBill(selected);

        billLabel.setText("Total: LKR " + total);
    }

    // =========================
    // LOGOUT
    // =========================
    @FXML
    private void handleLogout() {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/com/example/hotelreservation/views/login-view.fxml")
            );

            Scene scene = new Scene(loader.load());

            // Get current window
            Stage stage = (Stage) nameField.getScene().getWindow();

            // Switch back to login
            stage.setScene(scene);
            stage.setTitle("Login");
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void handleFilterByDate() {
        LocalDate date = reportDatePicker.getValue();
        reportTable.getItems().setAll(service.getReservationsByDate(date));
    }

    @FXML
    private void handleShowAll() {
        reportTable.getItems().setAll(service.getAllReservations());
    }

    @FXML
    private void handleRevenue() {
        double total = service.getTotalRevenue();
        revenueLabel.setText("Total Revenue: LKR " + total);
    }
}