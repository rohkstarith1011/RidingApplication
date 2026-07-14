package com.crimsonlogic.payment;

public class Wallet implements Payment{
    @Override
    public void pay() {
        System.out.println("payment done using wallet");
    }
}
