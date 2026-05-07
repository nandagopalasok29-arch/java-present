package casest.casest;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileManager {
    private String fileName;

    public FileManager(String fileName) {
        this.fileName = fileName;
    }

    public void saveParkingLotState(ParkingSlot[] slots) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            for (ParkingSlot slot : slots) {
                String record = String.format("%d,%b,%s,%s,%.2f,%d",
                    slot.getSlotId(),
                    slot.checkAvailability(),
                    slot.getVehicleNumber().isEmpty() ? "NONE" : slot.getVehicleNumber(),
                    slot.getVehicleType().isEmpty() ? "NONE" : slot.getVehicleType(),
                    slot.getEntryTime(),
                    slot.getTokenId());
                writer.write(record);
                writer.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error saving parking lot state: " + e.getMessage());
        }
    }

    public void loadParkingLotState(ParkingSlot[] slots) {
        File file = new File(fileName);
        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 6) {
                    int slotId = Integer.parseInt(parts[0]);
                    boolean isAvailable = Boolean.parseBoolean(parts[1]);
                    String vehicleNumber = parts[2].equals("NONE") ? "" : parts[2];
                    String vehicleType = parts[3].equals("NONE") ? "" : parts[3];
                    double entryTime = Double.parseDouble(parts[4]);
                    int tokenId = Integer.parseInt(parts[5]);
                    
                    for (ParkingSlot slot : slots) {
                        if (slot.getSlotId() == slotId) {
                            if (!isAvailable) {
                                slot.assignSlot(vehicleNumber, vehicleType, entryTime, tokenId);
                            } else {
                                slot.freeSlot();
                            }
                            break;
                        }
                    }
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.err.println("Error loading parking lot state: " + e.getMessage());
        }
    }

    public boolean writeRecord(String data) {
        System.out.println("Writing record: " + data);
        return true;
    }

    public String readRecord() {
        return "Reading record from file";
    }

    public void updateRecord(int id, String newData) {
        System.out.println("Updating record " + id + " with " + newData);
    }

    public void deleteRecord(int id) {
        System.out.println("Deleting record with ID: " + id);
    }
}
