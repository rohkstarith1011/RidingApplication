package com.crimsonlogic.customer;

import com.crimsonlogic.driver.Driver;
import com.crimsonlogic.payment.Payment;
import com.crimsonlogic.vehicles.Vehicle;

public class Customer {
    String customerId;
    String customerName;
    String customerPhoneNo;
    String customerEmail;



    public Customer(String customerId, String customerName, String customerPhoneNo, String customerEmail) {
        this.customerId = customerId;
        this.customerName = customerName;
        this.customerPhoneNo = customerPhoneNo;
        this.customerEmail = customerEmail;
    }
    public void book(Driver driver,Vehicle v){
        if(driver.isDecision()){
            driver.acceptRide(v);
        }
        else{
            driver.rejectRide();
        }
    }
    public void amount(Payment payment){
        payment.pay();
    }
}
