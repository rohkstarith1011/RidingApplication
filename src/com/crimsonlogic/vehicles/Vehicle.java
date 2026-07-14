package com.crimsonlogic.vehicles;

public abstract class Vehicle {
    private String vehicleId;
    private String vehicleRegistration;

    public Vehicle(String vehicleId, String vehicleRegistration) {
        this.vehicleId = vehicleId;
        this.vehicleRegistration = vehicleRegistration;
    }

    abstract double calculate(double distance);

    public String getVehicleId() {
        return vehicleId;
    }

    public String getVehicleRegistration() {
        return vehicleRegistration;
    }

    abstract String displayVehicleDetails();
    public void startRide(){
        System.out.println("Ride is booked and has started!!!");
    }
    public abstract void endRide();
//    public void
}
