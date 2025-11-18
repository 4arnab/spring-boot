package com.arnab.arnab.DI;

public class StripePaymentService implements PaymentService {

    @Override
    public void processPayment(double amount) {
        System.out.println(amount);
        System.out.println("STIPE");
    }
}
