package org.example.tightlyCoupled;

public class OrderService {
    EmailNotification emailNotification = new EmailNotification(); // dependency tightly coupled
    public void order(){
        emailNotification.sendEmail();
        System.out.println("Order Placed!!");
    }
}
