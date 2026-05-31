package com.desafio01.springProfissional;

import java.util.Locale;
import java.util.Scanner;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.desafio01.springProfissional.entities.Order;
import com.desafio01.springProfissional.services.OrderService;

@SpringBootApplication
public class SpringProfissionalApplication implements CommandLineRunner {

	private OrderService orderService;

	public SpringProfissionalApplication(OrderService orderService) {
		this.orderService = orderService;
	}

	public static void main(String[] args) {
		SpringApplication.run(SpringProfissionalApplication.class, args);
	
	}
	
	@Override
	public void run(String... args) throws Exception {
		
		Locale.setDefault(Locale.US);
		Scanner sc =new Scanner(System.in);
		
		System.out.println("Informe o codigo: ");
		int cod_prod = sc.nextInt();
		
		System.out.println("Informe o valor do produto: ");
		double value_prod = sc.nextDouble();
		
		System.out.println("Informe a porcentagem de desconto: ");
		double discount_prod = sc.nextDouble();
	
		
		Order order = new Order(cod_prod, value_prod, discount_prod);
		
		System.out.println("valor final do produto: " + orderService.total(order));
		
		sc.close();
		}

}
