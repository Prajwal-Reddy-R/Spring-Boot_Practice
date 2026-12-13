package BeanScope;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class BeanScopeApplication {

    private final BeanScope.PaymentService paymentService;

    BeanScopeApplication(BeanScope.PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    public static void main(String[] args) {

        ApplicationContext context =
                SpringApplication.run(BeanScopeApplication.class, args);

        OrderService orderService =
                context.getBean(OrderService.class);

              orderService.placeOrder();

        // OrderService orderService1 =
                // context.getBean(OrderService.class);

				// System.out.println(orderService==orderService1);

        // orderService.placeOrder();
    }
}