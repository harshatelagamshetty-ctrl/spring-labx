package org.example.looselyCoupled;

import org.example.looselyCoupled.EmailNotification;

public class OrderService {
    EmailNotification emailNotification;
    // Dependency Injection Through Contructor(Loose Coupling)
    public OrderService(EmailNotification emailNotification) {
        this.emailNotification = emailNotification;
    }


    public void order(){
        emailNotification.sendEmail();
        System.out.println("Order sent!!");
    }
}
