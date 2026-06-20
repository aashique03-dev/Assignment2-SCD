package ordersystem.model;

public class OrderResult {

    private final String userName;
    private final int productId;
    private final int quantity;
    private final double total;
    private final OrderDate orderDate;

    public OrderResult(String userName, int productId, int quantity, double total, OrderDate orderDate) {
        this.userName = userName;
        this.productId = productId;
        this.quantity = quantity;
        this.total = total;
        this.orderDate = orderDate;
    }

    public String getUserName() {
        return userName;
    }

    public int getProductId() {
        return productId;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getTotal() {
        return total;
    }

    public OrderDate getOrderDate() {
        return orderDate;
    }
}