package com.nit.main.Operation;

import org.springframework.stereotype.Component;

import com.nit.main.DeliveryChargeStrategy.DeliveryChargeStrategy;
@Component
public class ScheduledDelivery implements DeliveryChargeStrategy {
	double baseCharge = 20;
	double perKm = 4;

	public double calculateCharge(double distance) {
		return baseCharge + (perKm * distance);
	}
}
