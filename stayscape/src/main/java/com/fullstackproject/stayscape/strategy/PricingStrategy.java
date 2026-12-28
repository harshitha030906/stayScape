package com.fullstackproject.stayscape.strategy;

import com.fullstackproject.stayscape.entity.Inventory;

import java.math.BigDecimal;

public interface PricingStrategy {
    BigDecimal calculatePrice(Inventory inventory);
}
