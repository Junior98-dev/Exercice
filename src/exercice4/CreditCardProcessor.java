package exercice4;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import static java.lang.Math.random;

public class CreditCardProcessor implements PaymentProcessor, SecurityValidation {

    Random random = new Random();

    private List<String> users = new ArrayList<>();

    @Override
    public boolean processPayment(double amount) {
        if(detectFraud(amount)){
            logTransaction("Credit Card payment flagged as fraud");
            return false;
        }
        logTransaction("credit card payment of $" + amount + "processed");
        return true;
    }

    @Override
    public void refund(String transactionID) {
        System.out.println("Refund Transaction: " + transactionID);
    }

    @Override
    public boolean validateUser(String userId) {
        if(users.contains(userId)){
            securityLog("Validating credit card user: " + userId);
        };
        return false;
    }

    @Override
    public boolean detectFraud(double amount) {
        return amount > 5000;
    }
}
