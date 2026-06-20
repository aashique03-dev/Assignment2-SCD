package ordersystem.service;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class OrderLogger {

    private final List<String> logs = new ArrayList<>();

    public void logStart(String userName) {
        logs.add("Start:" + userName);
    }

    public void logEnd(String userName) {
        logs.add("End:" + userName);
    }

    public void exportLogs(String fileName) {
        try (FileWriter writer = new FileWriter(fileName)) {
            for (String entry : logs) {
                writer.write(entry + "\n");
            }
        } catch (IOException ex) {
            System.out.println("Log export error");
        }
    }
}