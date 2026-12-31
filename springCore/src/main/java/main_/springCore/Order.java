package main_.springCore;

import org.springframework.stereotype.Component;

@Component
public class Order {

    private Pay pay;

    public Order(Pay pay){
        this.pay=pay;
    }

    public void placeOrder(){
        pay.pay();
        System.out.println("order paced");
    }
    
}
