package com.revature;

public class PayPalPayment implements PaymentService {
    @Override
    public boolean processPayment(double amount) {
        return true;
    }   

    @Override
    public String getPaymentMethodName() {
        return "PayPal";
    }
    
}
