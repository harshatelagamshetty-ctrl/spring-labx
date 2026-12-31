package org.example;

import org.example.looselyCoupled.EmailNotification;
import org.example.looselyCoupled.OrderService;

public class Main {
    static void main() {
        // Here main function is responsible for creating the dependencies
        EmailNotification emailNotification = new EmailNotification();
        OrderService orderService=new OrderService(emailNotification);// constructor injection
        orderService.order();
    }
}
