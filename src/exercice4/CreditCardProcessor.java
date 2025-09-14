package exercice4;


public class CreditCardProcessor implements PaymentProcessor, SecurityValidation {

    @Override
    public boolean processPayment(double amount) {
        if(detectFraud(amount)){
            logTransaction("Credit Card payment flagged as fraud");
            return false;
        }
        logTransaction("credit card payment of $" + amount + " processed");
        return true;
    }

    @Override
    public void refund(String transactionID) {
        System.out.println("Credit card refund issued for transaction " + transactionID);
    }

    @Override
    public boolean validateUser(String userId) {
        securityLog("Validating credit card user: " + userId);
        return userId.startsWith("CC");
    }

    @Override
    public boolean detectFraud(double amount) {
        return amount > 5000;
    }
}
