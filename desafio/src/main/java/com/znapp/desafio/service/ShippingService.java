package com.znapp.desafio.service;

import com.znapp.desafio.entity.Order;
import org.springframework.stereotype.Service;

@Service
public class ShippingService {

    public double shipment(Order order){
        double valorTotal = calculoValorTotal(order);
        if(valorTotal < 100.0){
            return 20.0;
        }else if(valorTotal >= 100.0 && valorTotal <= 200.0){
            return 12.0;
        }else {
            return 0;
        }
    }

    private double calculoValorTotal(Order order){
        return order.getBasic() - order.getBasic() * order.getDiscount()/100.0;
    }
}
