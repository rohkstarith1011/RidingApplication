package com.crimsonlogic.vehicles;

public class Cab extends Vehicle{
    String fuelType;
    String carType;
    @Override
    double calculate(double distance) {
        return distance*20;
    }

    public Cab(String vehicleId, String vehicleRegistration, String fuelType, String carType) {
        super(vehicleId, vehicleRegistration);
        this.fuelType = fuelType;
        this.carType = carType;
    }

    @Override
    String displayVehicleDetails() {
        return "vehicleId:"+getVehicleId()+
                "vehicleRegistration:"+getVehicleRegistration()+
                "carFuelType: "+fuelType+
                "carType:"+carType;
    }
}
