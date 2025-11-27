package latihan5_dip.good;

public class StripePaymentGateway implements PaymentGateway {
    @Override
    public String charge(String cardNumber, double amount) {
        System.out.println("[StripePaymentGateway] Charging " + amount + " to card: " + cardNumber);
        String txn = "STRIPE-TXN-" + System.currentTimeMillis();
        System.out.println("[StripePaymentGateway] Payment successful - Transaction ID: " + txn);
        return txn;
    }
}