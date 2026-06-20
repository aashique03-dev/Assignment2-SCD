package ordersystem.service;

import ordersystem.model.OrderRequest;

public class OrderValidator {

    public boolean isValid(OrderRequest request) {
        return hasValidQuantity(request.getQuantity()) && hasValidPrice(request.getPrice());
    }

    private boolean hasValidQuantity(int quantity) {
        return quantity > 0;
    }

    private boolean hasValidPrice(double price) {
        return price > 0;
    }
}