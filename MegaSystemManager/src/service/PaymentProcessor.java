package ordersystem.service;

import ordersystem.model.PaymentType;

public class PaymentProcessor {

    public void processPayment(PaymentType paymentType) {
        switch (paymentType) {
            case CASH:
                System.out.println("Cash payment");
                break;
            case CARD:
                System.out.println("Card payment");
                break;
            case BANK:
                System.out.println("Bank payment");
                break;
            default:
                System.out.println("Other payment");
        }
    }
}