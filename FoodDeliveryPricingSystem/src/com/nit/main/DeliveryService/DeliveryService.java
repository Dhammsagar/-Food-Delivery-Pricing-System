package com.nit.main.DeliveryService;

import org.springframework.stereotype.Component;

import com.nit.main.DeliveryChargeStrategy.DeliveryChargeStrategy;
@Component
public class DeliveryService {
	private DeliveryChargeStrategy strategy;
	
	public void setStrategy(DeliveryChargeStrategy strategy){
		this.strategy=strategy;
	}
	
	public double calculateTotal(double distance){
		
		if(strategy == null) {
			throw new RuntimeException("Strategy not set!");
		}
		return strategy.calculateCharge(distance);
	}
}
