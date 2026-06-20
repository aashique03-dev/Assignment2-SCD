package ordersystem.service;

import ordersystem.model.OrderResult;

public class OrderReportPrinter {

    public void printReport(OrderResult result) {
        System.out.println("----- ORDER REPORT -----");
        printUserAndTotal(result);
        System.out.println("Product: " + result.getProductId());
        System.out.println("Quantity: " + result.getQuantity());
        System.out.println("Date: " + result.getOrderDate());
    }

    public void printSummary(OrderResult result) {
        System.out.println("----- ORDER SUMMARY -----");
        printUserAndTotal(result);
    }

    private void printUserAndTotal(OrderResult result) {
        System.out.println("User: " + result.getUserName());
        System.out.println("Total: " + result.getTotal());
    }
}