package com.example.AirBnb_Hotel_Management.strategy;

import com.example.AirBnb_Hotel_Management.entity.Inventory;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
@Service
public class BasePricingStrategy implements PricingStrategy{
    @Override
    public BigDecimal calculatePrice(Inventory inventory) {
        return inventory.getRoom().getBasePrice();
    }
}
