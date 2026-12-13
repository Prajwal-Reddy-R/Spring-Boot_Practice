package BeanScope;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
// @Scope("prototype")
public class OrderService {

    PaymentService paymentService;

    public OrderService(@Lazy PaymentService paymentService) {
        this.paymentService = paymentService;

        System.out.println("Order Service");
        // paymentService.pay(); creates errr b/c when orderservice bean is still being
        // created
        // @Lazy only works if you don't use the dependency inside the constructor.
    }

    public void placeOrder() {
        paymentService.pay();

        System.out.println("OrderPlaced");
    }

}
