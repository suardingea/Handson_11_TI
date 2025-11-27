package latihan5_dip;

import latihan5_dip.good.*;

public class DIPPractice {
    public static void main(String[] args) {

        // ===== BAD PRACTICE =====
        System.out.println("=== BAD PRACTICE ===");
        latihan5_dip.bad.PaymentService badService = new latihan5_dip.bad.PaymentService();
        badService.processPayment("4532-1234-5678-9010", 150000.0, "user@example.com");

        System.out.println("\n=== GOOD PRACTICE: Stripe Gateway ===");
        // Concrete implementations
        CardValidator cv = new LuhnCardValidator();
        FraudDetector fd = new RuleBasedFraudDetector();
        TransactionLogger logger = new DatabaseTransactionLogger();
        NotificationSender sender = new EmailNotificationSender();

        PaymentGateway stripe = new StripePaymentGateway();
        latihan5_dip.good.PaymentService stripeService = new latihan5_dip.good.PaymentService(cv, fd, stripe, logger, sender);
        stripeService.processPayment("4532-1234-5678-9010", 150000.0, "user@example.com");

        System.out.println("\n=== GOOD PRACTICE: PayPal Gateway ===");
        PaymentGateway paypal = new PayPalPaymentGateway();
        latihan5_dip.good.PaymentService paypalService = new latihan5_dip.good.PaymentService(cv, fd, paypal, logger, sender);
        paypalService.processPayment("4532-9876-5432-1098", 250000.0, "buyer@example.com");
    }
}