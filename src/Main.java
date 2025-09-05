

import NonViolatedSOLID.*;

public class Main {
    public static void main(String[] args) {
        PaymentMethod payment = new CreditCardPayment();
        Notifier notifier = new EmailNotification();

        PaymentProcessor processor = new PaymentProcessor(payment, notifier);
        processor.process(100.0);
    }
}