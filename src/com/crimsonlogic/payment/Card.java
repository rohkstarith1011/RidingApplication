package com.crimsonlogic.payment;

public class Card implements Payment {
    @Override
    public void pay() {
        System.out.println("payment using card");
    }
}
