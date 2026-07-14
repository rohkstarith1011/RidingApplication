package com.crimsonlogic.payment;

public class UPI implements Payment{
    @Override
    public void pay() {
        System.out.println("payment done using UPI");
    }
}
