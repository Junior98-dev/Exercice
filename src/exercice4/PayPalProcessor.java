package exercice4;

public class PayPalProcessor implements PaymentProcessor, SecurityValidation {
    @Override
    public boolean processPayment(double amount) {
        if (detectFraud(amount)) {
            logTransaction("Paypal payment flagged as fraud.");
            return false;
        }
        logTransaction("Paypal payment of $" + amount + " processed");
        return true;
    }

    @Override
    public void refund(String transactionID) {
        System.out.println("PayPal refund issued for transaction " + transactionID);
    }

    @Override
    public boolean validateUser(String userId) {
        securityLog("Validating paypal user: " + userId);
        return userId.contains("@");
    }

    @Override
    public boolean detectFraud(double amount) {
        return amount > 5000;
    }
}
