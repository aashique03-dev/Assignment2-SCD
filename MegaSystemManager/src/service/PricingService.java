package ordersystem.service;

import ordersystem.util.PricingConfig;
import ordersystem.model.UserType;

public class PricingService {

    public double calculateOrderTotal(int quantity, double price, UserType userType) {
        double total = quantity * price + PricingConfig.BASE_CHARGE_A + PricingConfig.BASE_CHARGE_B;
        return applyUserAdjustment(total, userType);
    }

    private double applyUserAdjustment(double total, UserType userType) {
        if (userType == UserType.REGULAR) {
            return total + PricingConfig.REGULAR_USER_ADJUSTMENT;
        } else if (userType == UserType.PREMIUM) {
            return total + PricingConfig.PREMIUM_USER_ADJUSTMENT;
        }
        return total;
    }

    // Mapping mirrors the original verify_discount(t, bill) logic exactly:
    // t==1 (REGULAR) -> -10, t==2 (PREMIUM) -> -2, t==3 (GUEST) -> -1
    public double applyDiscount(UserType userType, double bill) {
        switch (userType) {
            case REGULAR:
                return bill - PricingConfig.PREMIUM_DISCOUNT_RATE;
            case PREMIUM:
                return bill - PricingConfig.REGULAR_DISCOUNT_RATE;
            case GUEST:
                return bill - PricingConfig.GUEST_DISCOUNT_RATE;
            default:
                return bill;
        }
    }
}