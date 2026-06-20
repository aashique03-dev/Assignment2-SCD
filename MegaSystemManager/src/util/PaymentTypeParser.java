package ordersystem.util;

import ordersystem.model.PaymentType;

public final class PaymentTypeParser {

    private PaymentTypeParser() {
    }

    public static PaymentType parse(String raw) {
        if (raw == null) {
            return PaymentType.OTHER;
        }
        switch (raw) {
            case "CASH":
                return PaymentType.CASH;
            case "CARD":
                return PaymentType.CARD;
            case "BANK":
                return PaymentType.BANK;
            default:
                return PaymentType.OTHER;
        }
    }
}