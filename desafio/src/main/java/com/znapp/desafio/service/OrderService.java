package com.znapp.desafio.service;

import com.znapp.desafio.entity.Order;
import org.springframework.stereotype.Service;


@Service
public class OrderService {

    ShippingService shippingService;

    public OrderService(ShippingService shippingService) {
        this.shippingService = shippingService;
    }

    public double total(Order order){
        return calculoValorTotal(order) + shippingService.shipment(order);
    }

    private double calculoValorTotal(Order order){
        return order.getBasic() - order.getBasic() * order.getDiscount()/100.0;
    }

}
