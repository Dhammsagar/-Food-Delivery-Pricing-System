package com.nit.main.Operation;

import org.springframework.stereotype.Component;

import com.nit.main.DeliveryChargeStrategy.DeliveryChargeStrategy;
@Component
public class FastDelivery implements DeliveryChargeStrategy{
	double baseCharge = 50;
	double perKm = 10;
	
	public double calculateCharge(double distance) {
		return baseCharge+(perKm*distance);
	}
}
