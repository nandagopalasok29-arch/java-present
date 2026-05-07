package casest.casest;

public class ParkingSlot {
	private int slotId;
    private boolean isAvailable = true;
    private String vehicleNumber = "";
    private String vehicleType = "";
    private double entryTime = 0.0;
    private int tokenId = 0;

    public ParkingSlot(int slotId) {
        this.slotId = slotId;
    }

    public void freeSlot() {
        isAvailable = true;
        this.vehicleNumber = "";
        this.vehicleType = "";
        this.entryTime = 0.0;
        this.tokenId = 0;
    }

    public void assignSlot() {
        isAvailable = false;
    }

    public void assignSlot(String vehicleNumber, String vehicleType, double entryTime, int tokenId) {
        this.isAvailable = false;
        this.vehicleNumber = vehicleNumber;
        this.vehicleType = vehicleType;
        this.entryTime = entryTime;
        this.tokenId = tokenId;
    }

    public boolean checkAvailability() {
        return isAvailable;
    }

    public void displaySlotDetails() {
        System.out.println("Slot ID: " + slotId + ", Available: " + isAvailable + 
            (isAvailable ? "" : ", Vehicle: " + vehicleNumber + ", Token: " + tokenId));
    }

    public int getSlotId() {
        return slotId;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public double getEntryTime() {
        return entryTime;
    }

    public int getTokenId() {
        return tokenId;
    }
}




