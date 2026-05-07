package casest.casest;

public class Token {
	private int tokenId;
	private double parkFee;
    private double entryTime;
    private double exitTime;
    private Vehicle vehicle;
    private ParkingSlot slot;

    public Token(int tokenId, Vehicle vehicle , double entryTime,double exitTime) {
        this.tokenId = tokenId;
        this.vehicle = vehicle;
        this.entryTime = entryTime;
        this.exitTime = exitTime;
        
    }

    public void generateToken() {
        System.out.println("Token generated with ID: " + tokenId);
    }

    public void recordEntryTime(double entryTime) {
        this.entryTime = entryTime;
    }

    public void recordExitTime(double exitTime) {
        this.exitTime = exitTime;
    }

    public double getEntryTime() {
        return entryTime;
    }

    public double getExitTime() {
        return exitTime;
    }

    public double calculateParkingFee() {
         double parkFee=20*(exitTime-entryTime);
         return parkFee;
    }

    public void assignSlot(ParkingSlot slot) {
        this.slot = slot;
    }

    public int getTokenId() {
        return tokenId;
    }

    public void displayTokenDetails() {
    	System.out.println("Vehicle Details:"+ vehicle.getVehicleDetails());
    	System.out.println("Entry Time: " + entryTime);
    	System.out.println("Esit Time: " + exitTime);
        System.out.println("Token ID: " + tokenId);
        System.out.println("Parking Fee: " + calculateParkingFee());
         
    }
}
 

