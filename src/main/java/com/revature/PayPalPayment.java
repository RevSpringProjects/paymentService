package com.revature;

public class PayPalPayment implements PaymentMethod {
    @Override
    public boolean processPayment(double amount) {
        return true;
    }   

    @Override
    public String getPaymentMethodName() {
        return "PayPal";
    }
    
}
