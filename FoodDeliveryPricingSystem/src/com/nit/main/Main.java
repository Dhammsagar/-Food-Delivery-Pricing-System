package com.nit.main;

import java.util.Scanner;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.nit.main.ApplicatoinConfig.AppConfig;
import com.nit.main.DeliveryChargeStrategy.DeliveryChargeStrategy;
import com.nit.main.DeliveryService.DeliveryService;
import com.nit.main.Operation.FastDelivery;
import com.nit.main.Operation.NormalDelivery;
import com.nit.main.Operation.ScheduledDelivery;

public class Main {

	public static void main(String[] args) {
		ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

		DeliveryService bean = context.getBean(DeliveryService.class);

		Scanner sc = new Scanner(System.in);

		System.out.println("Select Delivery Type:");
		System.out.println("1. Normal Delivery");
		System.out.println("2. Fast Delivery");
		System.out.println("3. Scheduled Delivery");
		int choice = sc.nextInt();

		System.out.print("Enter Distance (KM): ");
		double distance = sc.nextDouble();
		DeliveryChargeStrategy strategy = null;

		switch (choice) {
		case 1 -> strategy = context.getBean(NormalDelivery.class);
		case 2 -> strategy = context.getBean(FastDelivery.class);
		case 3 -> strategy = context.getBean(ScheduledDelivery.class);
		default -> {
			System.out.println("Invalid choice");

		}
		}

		bean.setStrategy(strategy);

		double calculateTotal = bean.calculateTotal(distance);
		System.out.println("Total Delivery Charge: ₹ " + calculateTotal);
		sc.close();
	}

}
