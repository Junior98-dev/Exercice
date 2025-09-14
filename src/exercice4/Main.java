package exercice4;

public class Main {
    public static void main(String[] args) {
        PaymentGateway gateway = new PaymentGateway();

        gateway.addPaymentProcessor(new CryptoProcessor());
        gateway.addPaymentProcessor(new PayPalProcessor());
        gateway.addPaymentProcessor(new CreditCardProcessor());

        System.out.println("=== Processing Payments ===");
        gateway.processAllPayments(1500);

        System.out.println("\n=== Refund Example ===");
        PaymentProcessor paypal = new CreditCardProcessor();
        paypal.refund("TXN12345");
    }
}
