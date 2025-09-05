package NonViolatedSOLID;

public class PaymentProcessor {
    private final PaymentMethod paymentMethod;
    private final Notifier notifier;

    public PaymentProcessor(PaymentMethod paymentMethod, Notifier notifier) {
        this.paymentMethod = paymentMethod;
        this.notifier = notifier;
    }

    public void process(double amount) {
        paymentMethod.pay(amount);
        notifier.sendNotification("Payment of " + amount + " completed.");
    }
}
