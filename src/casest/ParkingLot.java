package casest.casest;

public class ParkingLot {
	private int totalSlots;
    private int availableSlots;
    private ParkingSlot[] parkingSlots;
    private FileManager fileManager;

    public ParkingLot(int totalSlots) {
        this.totalSlots = totalSlots;
        this.availableSlots = totalSlots;
        parkingSlots = new ParkingSlot[totalSlots];

        for (int i = 0; i < totalSlots; i++) {
            parkingSlots[i] = new ParkingSlot(i + 1);
        }
        
        fileManager = new FileManager("parking_lot_state.csv");
        fileManager.loadParkingLotState(parkingSlots);
        updateAvailableSlotsCount();
    }

    private void updateAvailableSlotsCount() {
        int count = 0;
        for (ParkingSlot slot : parkingSlots) {
            if (slot.checkAvailability()) {
                count++;
            }
        }
        this.availableSlots = count;
    }

    public ParkingSlot assignParkingSlot() {
        return assignParkingSlot("", "", 0.0, 0);
    }

    public ParkingSlot assignParkingSlot(String vehicleNumber, String vehicleType, double entryTime, int tokenId) {
        for (ParkingSlot slot : parkingSlots) {
            if (slot.checkAvailability()) {
                slot.assignSlot(vehicleNumber, vehicleType, entryTime, tokenId);
                availableSlots--;
                fileManager.saveParkingLotState(parkingSlots);
                return slot;
            }
        }
        return null;
    }

    public ParkingSlot[] getParkingSlots() {
        return parkingSlots;
    }

    public void releaseParkingSlot(int slotId) {
        for (ParkingSlot slot : parkingSlots) {
            if (slot.getSlotId() == slotId) {
                slot.freeSlot();
                availableSlots++;
                fileManager.saveParkingLotState(parkingSlots);
                break;
            }
        }
    }

    public int getTotalSlots() {
        return totalSlots;
    }

    public int getAvailableSlots() {
        return availableSlots;
    }

    public void displayParkingStatus() {
        System.out.println("Total Slots: " + totalSlots);
        System.out.println("Available Slots: " + availableSlots);
    }
}
