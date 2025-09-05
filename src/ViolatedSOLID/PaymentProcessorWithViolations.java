package ViolatedSOLID;

public class PaymentProcessorWithViolations {
    public  void processPayment(String type, Double amount){
        if (type.equals("CREDIT_CARD")) {
            System.out.println("Processing credit card payment of " + amount);
            // Validation + Bank API calls all mixed in
        } else if (type.equals("PAYPAL")) {
            System.out.println("Processing PayPal payment of " + amount);
        } else if (type.equals("CRYPTO")) {
            System.out.println("Processing Crypto payment of " + amount);
        }
    }

    void printReceipt(String type, double amount) {
        System.out.println("Receipt: " + type + " paid " + amount);
    }

    void sendEmail(String type, double amount) {
        System.out.println("Sending email for " + type + " payment of " + amount);
    }
}

//Problems with current PaymentProcessor Class
//It violates all SOLID principles
//SRP - class is doing too many things like processing, printing receipt, sending email
//OCP - if i want to add new payment method i will have to modify the code
//LSP - If we extend this class for specific processors, overrides may break expectations
//ISP - No interfaces at all → all clients depend on everything
//DI - Class is directly depended on concrete if-else logic. No abstraction in class




