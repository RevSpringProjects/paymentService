package com.revature;

public class PaymentService {

    private PaymentMethod paymentMethod;

      // Constructor with dependency injection
    public PaymentService(PaymentMethod paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public boolean processPayment(double amount) {

        System.out.println("Processing payment using " + paymentMethod.getPaymentMethodName());
        return paymentMethod.processPayment(amount);

    }
    
    
}
