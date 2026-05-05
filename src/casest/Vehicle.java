package casest.casest;

public class Vehicle {
	private String vehicleNumber;
    private String vehicleType;

    public void setVehicleDetails(String vehicleNumber, String vehicleType) {
        this.vehicleNumber = vehicleNumber;
        this.vehicleType = vehicleType;
    }

    public String getVehicleDetails() {
        return "Vehicle Number: " + vehicleNumber + ", Type: " + vehicleType;
    }

    public String displayVehicle() {
        return getVehicleDetails();
    }

}
