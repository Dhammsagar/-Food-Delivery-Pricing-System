package com.nit.main.ApplicatoinConfig;

import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

import com.nit.main.DeliveryService.DeliveryService;
import com.nit.main.Operation.FastDelivery;
import com.nit.main.Operation.NormalDelivery;
import com.nit.main.Operation.ScheduledDelivery;
@Component
public class AppConfig {

    @Bean
    public NormalDelivery normalDelivery() {
        return new NormalDelivery();
    }

    @Bean
    public FastDelivery fastDelivery() {
        return new FastDelivery();
    }

    @Bean
    public ScheduledDelivery scheduledDelivery() {
        return new ScheduledDelivery();
    }

    @Bean
    public DeliveryService deliveryService() {
        return new DeliveryService();
    }
}
