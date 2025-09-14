package exercice4;

import java.util.ArrayList;
import java.util.List;

public class PaymentGateway {

    private List<PaymentProcessor> Processors = new ArrayList<>();

    public void addPaymentProcessor(PaymentProcessor processor) {
        Processors.add(processor);
    }

    public void processAllPayments(double amount) {
        for(PaymentProcessor processor : Processors) {
            boolean result = processor.processPayment(amount);
            System.out.println("Resultat " + result);
        }
    }
}
