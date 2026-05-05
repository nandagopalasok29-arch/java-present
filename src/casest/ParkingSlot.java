package casest.casest;

public class ParkingSlot {
	private int slotId;
    private boolean isAvailable = true;

    public ParkingSlot(int slotId) {
        this.slotId = slotId;
    }

    public void freeSlot() {
        isAvailable = true;
    }

    public void assignSlot() {
        isAvailable = false;
    }

    public boolean checkAvailability() {
        return isAvailable;
    }

    public void displaySlotDetails() {
        System.out.println("Slot ID: " + slotId + ", Available: " + isAvailable);
    }

    public int getSlotId() {
        return slotId;
    }
}




