package ordersystem;

import ordersystem.model.OrderDate;
import ordersystem.model.OrderRequest;
import ordersystem.model.PaymentType;
import ordersystem.model.UserType;
import ordersystem.service.NotificationService;
import ordersystem.service.OrderLogger;
import ordersystem.service.OrderProcessor;
import ordersystem.service.OrderRepository;
import ordersystem.service.OrderReportPrinter;
import ordersystem.service.OrderValidator;
import ordersystem.service.PaymentProcessor;
import ordersystem.service.PricingService;
import ordersystem.service.SettingsLoader;
import ordersystem.service.ShippingCalculator;
import ordersystem.service.UserPrinter;
import ordersystem.util.PaymentTypeParser;

public class Main {

    public static void main(String[] args) {
        SettingsLoader settingsLoader = new SettingsLoader();
        settingsLoader.loadSettings();

        UserType userType = settingsLoader.getUserType();
        PaymentType paymentType = PaymentTypeParser.parse(settingsLoader.getPaymentTypeRaw());

        OrderLogger orderLogger = new OrderLogger();
        OrderProcessor orderProcessor = new OrderProcessor(
                new OrderValidator(),
                new PricingService(),
                new OrderRepository(),
                new PaymentProcessor(),
                new OrderReportPrinter(),
                orderLogger);

        OrderRequest request = new OrderRequest(
                "Ali",
                101,
                2,
                999.99,
                "Karachi",
                true,
                "Handle carefully",
                new OrderDate(12, 11, 2025));

        orderProcessor.processOrder(request, userType, paymentType);

        PricingService pricingService = new PricingService();
        double discounted = pricingService.applyDiscount(userType, 5000);
        System.out.println("Discounted total: " + discounted);

        ShippingCalculator shippingCalculator = new ShippingCalculator();
        int shipping = shippingCalculator.calculateShippingCost(35);
        System.out.println("Shipping cost: " + shipping);

        UserPrinter userPrinter = new UserPrinter();
        userPrinter.printUser("Ali", 25);

        orderLogger.exportLogs("logs.txt");

        NotificationService notificationService = new NotificationService();
        notificationService.notifyUser("Ali", "Your order has been processed successfully!