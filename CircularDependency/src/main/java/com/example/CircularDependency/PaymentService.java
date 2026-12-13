package com.example.CircularDependency;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class PaymentService {

//     OrderService orderService;
    
//    public PaymentService(OrderService orderService){
//         this.orderService=orderService;
//     } 

    public void pay(){
        System.out.println("Done");

        // orderService.getOrderDetails(); not payment responsibility
        // instead add in orderservice
    }
}
