package com.mit.AirBnb.AirBnb.Strategy;

import com.mit.AirBnb.AirBnb.Entities.InventoryEntity;

import java.math.BigDecimal;
public interface PricingStrategy {

    BigDecimal calculatePrice(InventoryEntity inventory);
}
