package ordersystem.service;

import ordersystem.model.OrderResult;
import ordersystem.model.PaymentType;
import ordersystem.model.OrderRequest;
import ordersystem.model.UserType;
import ordersystem.util.PricingConfig;

public class OrderProcessor {

    private final OrderValidator validator;
    private final PricingService pricingService;
    private final OrderRepository orderRepository;
    private final PaymentProcessor paymentProcessor;
    private final OrderReportPrinter reportPrinter;
    private final OrderLogger orderLogger;

    public OrderProcessor(OrderValidator validator,
                           PricingService pricingService,
                           OrderRepository orderRepository,
                           PaymentProcessor paymentProcessor,
                           OrderReportPrinter reportPrinter,
                           OrderLogger orderLogger) {
        this.validator = validator;
        this.pricingService = pricingService;
        this.orderRepository = orderRepository;
        this.paymentProcessor = paymentProcessor;
        this.reportPrinter = reportPrinter;
        this.orderLogger = orderLogger;
    }

    public OrderResult processOrder(OrderRequest request, UserType userType, PaymentType paymentType) {
        System.out.println("Processing order...");
        orderLogger.logStart(request.getUserName());

        applyUrgentBoost(request);

        if (!validator.isValid(request)) {
            System.out.println("Invalid quantity or price");
        }

        double total = pricingService.calculateOrderTotal(request.getQuantity(), request.getPrice(), userType);

        OrderResult result = new OrderResult(
                request.getUserName(),
                request.getProductId(),
                request.getQuantity(),
                total,
                request.getOrderDate());

        orderRepository.save(result);
        paymentProcessor.processPayment(paymentType);
        reportPrinter.printReport(result);
        reportPrinter.printSummary(result);

        orderLogger.logEnd(request.getUserName());

        return result;
    }

    private void applyUrgentBoost(OrderRequest request) {
        if (request.isUrgent()) {
            request.setQuantity(request.getQuantity() + PricingConfig.URGENT_QUANTITY_BOOST);
        }
    }
}