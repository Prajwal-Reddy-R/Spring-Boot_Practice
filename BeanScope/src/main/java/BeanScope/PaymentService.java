package BeanScope;

import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component

public class PaymentService {

    private OrderService orderService;

    public PaymentService(OrderService orderService){
        this.orderService=orderService;
        System.out.println("Payment Created");
    }

    public void pay(){
        System.out.println("Payment Completed");
    }

    
}
