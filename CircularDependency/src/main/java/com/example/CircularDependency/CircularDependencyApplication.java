package com.example.CircularDependency;

import com.example.CircularDependency.simple.A;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;


@SpringBootApplication
public class CircularDependencyApplication {

	public static void main(String[] args) {
		ApplicationContext context=SpringApplication.run(CircularDependencyApplication.class, args);

		OrderService order=context.getBean(OrderService.class);
		order.placeOrder();

		// A a=new A();

		

	}

}
