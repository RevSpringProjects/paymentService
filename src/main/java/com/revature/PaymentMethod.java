package com.revature;

public interface PaymentMethod {

    boolean processPayment(double amount);
    
    String getPaymentMethodName();

}
