package com.nit.main.Operation;

import org.springframework.stereotype.Component;

import com.nit.main.DeliveryChargeStrategy.DeliveryChargeStrategy;
@Component
public class NormalDelivery implements DeliveryChargeStrategy {
	double baseCharge = 30;
	double perKm = 5;
	
	public double calculateCharge(double distance) {
		return baseCharge+(perKm*distance);
	}
}
