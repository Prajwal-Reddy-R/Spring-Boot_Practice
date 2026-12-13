package com.example.CircularDependency;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class OrderService {

    private PaymentService paymentService;
    
   
    public OrderService(PaymentService paymentService){
        this.paymentService=paymentService;
    }

    public void placeOrder(){
        paymentService.pay();

        getOrderDetails();
        System.out.println("order placed");
    }
    
    public void getOrderDetails(){
        System.out.println("Order Details");
    }
}
