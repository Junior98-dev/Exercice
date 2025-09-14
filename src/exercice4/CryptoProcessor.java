package exercice4;

import java.util.ArrayList;
import java.util.List;

public class CryptoProcessor implements PaymentProcessor, SecurityValidation {

    @Override
    public boolean processPayment(double amount) {
        if (detectFraud(amount)) {
            logTransaction("Crypto payment flagged as fraud.");
            return false;
        }
        logTransaction("Crypto payment of $" + amount + " processed");
        return true;
    }

    @Override
    public void refund(String transactionID) {
        System.out.println("Crypto refund issued for transaction " + transactionID);
    }

    @Override
    public boolean validateUser(String userId) {
        securityLog("Validating crypto wallet: " + userId);
        return userId.length() == 42;
    }

    @Override
    public boolean detectFraud(double amount) {
        return amount > 10000;
    }
}
