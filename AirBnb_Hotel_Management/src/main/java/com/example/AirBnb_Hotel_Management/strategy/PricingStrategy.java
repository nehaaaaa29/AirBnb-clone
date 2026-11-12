package com.example.AirBnb_Hotel_Management.strategy;

import com.example.AirBnb_Hotel_Management.entity.Inventory;

import java.math.BigDecimal;

public interface PricingStrategy {

    BigDecimal calculatePrice(Inventory inventory);
}
