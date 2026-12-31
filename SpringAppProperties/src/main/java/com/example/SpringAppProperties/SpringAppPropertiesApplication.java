package com.example.SpringAppProperties;

import com.example.SpringAppProperties.PaymentProps;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SpringAppPropertiesApplication {

    public static void main(String[] args) {
		ApplicationContext context=SpringApplication.run(SpringAppPropertiesApplication.class, args);

		Payment payment=context.getBean(Payment.class);

		// payment.setRetryCOunt(10);
		// payment.setType("paid");
		// System.out.println(payment.getType());
		// System.out.println(payment.getCount());
		// System.out.println(payment.isEnable());
		// System.out.println(payment.getTimeout());

		payment.print();

	}

}
