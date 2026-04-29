package com.znapp.desafio;

import com.znapp.desafio.entity.Order;
import com.znapp.desafio.service.OrderService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DesafioApplication implements CommandLineRunner {
	OrderService orderService;

	public DesafioApplication(OrderService orderService) {
		this.orderService = orderService;
	}

	public static void main(String[] args) {
		SpringApplication.run(DesafioApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		Order order = new Order(1309,95.90,0.0);
		System.out.println("Pedido código: " +  order.getCode());
		System.out.println("Valor Total: R$ " + orderService.total(order));
	}
}
