package casest.casest;

public class Main {
	public static void main(String[] args) {
        Vehicle vehicle = new Vehicle();
        vehicle.setVehicleDetails("KL07AB1234", "Car");
        ParkingLot parkingLot = new ParkingLot(5);
        ParkingSlot slot = parkingLot.assignParkingSlot();
        Token token = new Token(101, vehicle,08.30,13.30);
        if (slot != null) {
            token.assignSlot(slot);
        }
        token.displayTokenDetails();
        parkingLot.displayParkingStatus();
    }
}
