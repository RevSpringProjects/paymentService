package com.revature;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args ) {
        
        ApplicationContext context = new classpathXmlApplicationContext("applicationContext.xml");

        PaymentService creditCardService = (PaymentService) context.getBean("creditCardPaymentService");
        PaymentService paypalService = (PaymentService) context.getBean("paypalPaymentService");

        

    }
}
