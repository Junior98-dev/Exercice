package exercice4;

public interface SecurityValidation {
    boolean validateUser(String userId);
    boolean detectFraud(double amount);
    default void securityLog(String event){
        System.out.println("Security Log: " + event);
    }
}
