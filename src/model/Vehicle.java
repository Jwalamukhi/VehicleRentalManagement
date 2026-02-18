package model;
public class Vehicle {
    private int vehicleId;
    private String type;
    private String name;
    private String vehicleName;
    private double pricePerDay;
    private boolean availability;

    public Vehicle(int vehicleId, String type, String name,
                   String vehicleName, double pricePerDay, boolean availability) {
        this.vehicleId = vehicleId;
        this.type = type;
        this.name = name;
        this.vehicleName = vehicleName;
        this.pricePerDay = pricePerDay;
        this.availability = availability;
    }

    public int getVehicleId() { return vehicleId; }
    public double getPricePerDay() { return pricePerDay; }
    public boolean isAvailable() { return availability; }
    public void setAvailability(boolean availability) { this.availability = availability; }

    @Override
    public String toString() {
        return "VehicleID:" + vehicleId + " " + type + " " + name +
                " " + vehicleName + " Price/day:" + pricePerDay +
                " Available:" + availability;
    }
}
