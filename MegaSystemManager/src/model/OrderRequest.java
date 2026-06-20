package ordersystem.model;

public class OrderRequest {

    private final String userName;
    private final int productId;
    private int quantity;
    private final double price;
    private final String address;
    private final boolean urgent;
    private final String notes;
    private final OrderDate orderDate;

    public OrderRequest(String userName, int productId, int quantity, double price,
                         String address, boolean urgent, String notes, OrderDate orderDate) {
        this.userName = userName;
        this.productId = productId;
        this.quantity = quantity;
        this.price = price;
        this.address = address;
        this.urgent = urgent;
        this.notes = notes;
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

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getPrice() {
        return price;
    }

    public String getAddress() {
        return address;
    }

    public boolean isUrgent() {
        return urgent;
    }

    public String getNotes() {
        return notes;
    }

    public OrderDate getOrderDate() {
        return orderDate;
    }
}