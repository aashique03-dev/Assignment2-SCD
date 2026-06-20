package ordersystem.service;

import ordersystem.model.UserType;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class SettingsLoader {

    private static final String SETTINGS_FILE = "settings.conf";
    private static final String USER_TYPE_PREFIX = "U";
    private static final String PAYMENT_TYPE_PREFIX = "P";

    private UserType userType = UserType.REGULAR;
    private String paymentTypeRaw = "CASH";

    public void loadSettings() {
        try {
            File file = new File(SETTINGS_FILE);
            Scanner scanner = new Scanner(file);
            while (scanner.hasNextLine()) {
                parseLine(scanner.nextLine());
            }
            scanner.close();
        } catch (FileNotFoundException ex) {
            System.out.println("Settings not loaded");
        }
    }

    private void parseLine(String line) {
        if (line.startsWith(USER_TYPE_PREFIX)) {
            userType = UserType.fromCode(Integer.parseInt(line.substring(2)));
        }
        if (line.startsWith(PAYMENT_TYPE_PREFIX)) {
            paymentTypeRaw = line.substring(2);
        }
    }

    public UserType getUserType() {
        return userType;
    }

    public String getPaymentTypeRaw() {
        return paymentTypeRaw;
    }
}