package ordersystem.service;

import ordersystem.util.ShippingConfig;

public class ShippingCalculator {

    public int calculateShippingCost(int distance) {
        if (distance < ShippingConfig.SHORT_DISTANCE_LIMIT) {
            return ShippingConfig.SHORT_DISTANCE_COST;
        }
        if (distance < ShippingConfig.MEDIUM_DISTANCE_LIMIT) {
            return ShippingConfig.MEDIUM_DISTANCE_COST;
        }
        if (distance < ShippingConfig.LONG_DISTANCE_LIMIT) {
            return ShippingConfig.LONG_DISTANCE_COST;
        }
        return ShippingConfig.EXTRA_LONG_DISTANCE_COST;
    }
}