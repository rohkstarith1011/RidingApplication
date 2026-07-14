package com.crimsonlogic.vehicles;

public class Bike extends Vehicle{
    String fuelType;
    @Override
    public double calculate(double distance) {

        return distance*10;
    }

    public Bike(String vehicleId, String numberPlate, String fuelType) {
        super(vehicleId, numberPlate);
        this.fuelType = fuelType;
    }

    @Override
    public String displayVehicleDetails() {

        return "vehicleId:"+getVehicleId()+
                " vehicleRegistration:"+getVehicleRegistration()+
                " bikeFuelType: "+fuelType;
    }

    @Override
    public void endRide() {
        System.out.println("bike ride ended \n=====================");
    }
}
