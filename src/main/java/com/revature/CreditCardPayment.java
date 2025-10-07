package com.revature;

public class CreditCardPayment implements PaymentMethod {
    @Override
    public boolean processPayment(double amount) {
        return true;
    }

    @Override
    public String getPaymentMethodName() {
        return "Credit Card";
    }
    
}
