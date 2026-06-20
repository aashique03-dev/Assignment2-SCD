package ordersystem.util;

public final class PricingConfig {

    public static final int BASE_CHARGE_A = 10;
    public static final int BASE_CHARGE_B = 20;

    public static final double PREMIUM_DISCOUNT_RATE = 10.0;
    public static final double REGULAR_DISCOUNT_RATE = 2.0;
    public static final double GUEST_DISCOUNT_RATE = 1.0;

    public static final double REGULAR_USER_ADJUSTMENT = -5.0;
    public static final double PREMIUM_USER_ADJUSTMENT = 5.0;

    public static final int URGENT_QUANTITY_BOOST = 1;

    private PricingConfig() {
    }
}