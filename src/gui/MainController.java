package casest.gui;

import casest.casest.*;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.util.HashMap;
import java.util.Map;

public class MainController {

    @FXML private Label totalSlotsLabel;
    @FXML private Label availableSlotsLabel;
    @FXML private ListView<String> slotListView;

    @FXML private TextField vehicleNumberField;
    @FXML private TextField vehicleTypeField;
    @FXML private TextField entryTimeField;
    @FXML private Label parkStatusLabel;

    @FXML private TextField slotIdField;
    @FXML private TextField exitTimeField;
    @FXML private Label releaseStatusLabel;

    private ParkingLot parkingLot;
    private Map<Integer, Token> activeTokens;
    private int nextTokenId = 101;

    public void initialize() {
        parkingLot = new ParkingLot(5);
        activeTokens = new HashMap<>();
        updateDashboard();
    }

    @FXML
    private void handleParkVehicle() {
        try {
            String vNum = vehicleNumberField.getText();
            String vType = vehicleTypeField.getText();
            double entryTime = Double.parseDouble(entryTimeField.getText());

            if (vNum.isEmpty() || vType.isEmpty()) {
                parkStatusLabel.setText("Please fill all fields.");
                return;
            }

            ParkingSlot slot = parkingLot.assignParkingSlot();
            if (slot != null) {
                Vehicle vehicle = new Vehicle();
                vehicle.setVehicleDetails(vNum, vType);
                
                Token token = new Token(nextTokenId++, vehicle, entryTime, 0.0);
                token.assignSlot(slot);
                activeTokens.put(slot.getSlotId(), token);
                
                parkStatusLabel.setText("Vehicle parked in Slot " + slot.getSlotId() + ". Token ID: " + (nextTokenId - 1));
                clearParkFields();
                updateDashboard();
            } else {
                parkStatusLabel.setText("No available slots!");
            }
        } catch (NumberFormatException e) {
            parkStatusLabel.setText("Invalid entry time format.");
        }
    }

    @FXML
    private void handleReleaseVehicle() {
        try {
            int slotId = Integer.parseInt(slotIdField.getText());
            double exitTime = Double.parseDouble(exitTimeField.getText());

            if (activeTokens.containsKey(slotId)) {
                Token token = activeTokens.get(slotId);
                token.recordExitTime(exitTime);
                double fee = token.calculateParkingFee();
                
                parkingLot.releaseParkingSlot(slotId);
                activeTokens.remove(slotId);
                
                releaseStatusLabel.setText("Slot " + slotId + " released. Fee: " + String.format("%.2f", fee));
                
                updateDashboard();
                clearReleaseFields();
            } else {
                releaseStatusLabel.setText("No active token for Slot " + slotId);
            }
        } catch (NumberFormatException e) {
            releaseStatusLabel.setText("Invalid input format.");
        }
    }

    private void updateDashboard() {
        totalSlotsLabel.setText(String.valueOf(parkingLot.getTotalSlots()));
        availableSlotsLabel.setText(String.valueOf(parkingLot.getAvailableSlots()));
        
        ObservableList<String> items = FXCollections.observableArrayList();
        for (int i = 1; i <= parkingLot.getTotalSlots(); i++) {
            String status = activeTokens.containsKey(i) ? "Occupied (Token: " + (nextTokenId - 1) + ")" : "Available";
            items.add("Slot " + i + ": " + status);
        }
        slotListView.setItems(items);
    }

    private void clearParkFields() {
        vehicleNumberField.clear();
        vehicleTypeField.clear();
        entryTimeField.clear();
    }

    private void clearReleaseFields() {
        slotIdField.clear();
        exitTimeField.clear();
    }
}
