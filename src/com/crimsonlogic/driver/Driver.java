package com.crimsonlogic.driver;

import com.crimsonlogic.vehicles.Vehicle;

public class Driver {
    String driverId;
    String driverName;
    String driverPhoneNo;
    boolean decision;
   public void acceptRide(Vehicle vehicle){
        vehicle.startRide();
    }

    public Driver(String driverId, String driverName, String driverPhoneNo,boolean decision) {
        this.driverId = driverId;
        this.driverName = driverName;
        this.driverPhoneNo = driverPhoneNo;
        this.decision=decision;
    }

    public boolean isDecision() {
        return decision;
    }

   public void rejectRide(){
        System.out.println("ride rejected!");
    }
}
