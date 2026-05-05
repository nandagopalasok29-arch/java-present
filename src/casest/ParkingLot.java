package casest.casest;

public class ParkingLot {
	private int totalSlots;
    private int availableSlots;
    private ParkingSlot[] parkingSlots;

    public ParkingLot(int totalSlots) {
        this.totalSlots = totalSlots;
        this.availableSlots = totalSlots;
        parkingSlots = new ParkingSlot[totalSlots];

        for (int i = 0; i < totalSlots; i++) {
            parkingSlots[i] = new ParkingSlot(i + 1);
        }
    }

    public ParkingSlot assignParkingSlot() {
        for (ParkingSlot slot : parkingSlots) {
        	slot.displaySlotDetails();
            if (slot.checkAvailability()) {
                slot.assignSlot();
                availableSlots--;
                return slot;
            }
        }
        return null;
    }

    public void releaseParkingSlot(int slotId) {
        for (ParkingSlot slot : parkingSlots) {
            if (slot.getSlotId() == slotId) {
                slot.freeSlot();
                availableSlots++;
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
