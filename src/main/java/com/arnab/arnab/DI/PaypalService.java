package com.arnab.arnab.DI;

public class PaypalService implements PaymentService {

    @Override
    public void processPayment(double amount) {
        System.out.println("ANOTHER ORDER PAYPAL PAYMENTA" + amount);
    }

}
