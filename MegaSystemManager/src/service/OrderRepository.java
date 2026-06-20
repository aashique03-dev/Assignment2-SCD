package ordersystem.service;

import ordersystem.model.OrderResult;

import java.io.FileWriter;
import java.io.IOException;

public class OrderRepository {

    private static final String ORDER_DATA_FILE = "order_data.txt";

    public void save(OrderResult result) {
        try (FileWriter writer = new FileWriter(ORDER_DATA_FILE, true)) {
            writer.write("U:" + result.getUserName()
                    + " P:" + result.getProductId()
                    + " T:" + result.getTotal() + "\n");
        } catch (IOException ex) {
            System.out.println("Write error");
        }
    }
}