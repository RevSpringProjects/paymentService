package com.revature;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Payment Service
 *
 */

public class App 
{
    public static void main( String[] args ) {
        
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");

        PaymentService creditCardService = (PaymentService) context.getBean("creditCardPaymentService");
        PaymentService paypalService = (PaymentService) context.getBean("paypalPaymentService");


    }
}
