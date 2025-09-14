package exercice4;

interface PaymentProcessor {
    boolean processPayment(double amount);
    void refund(String transactionID);
    default void logTransaction(String details){
        System.out.println("Transaction: " + details);
    }
}
