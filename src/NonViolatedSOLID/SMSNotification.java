package NonViolatedSOLID;

public class SMSNotification implements Notifier{
    @Override
    public void sendNotification(String message) {
        System.out.println("SMS: " + message);
    }
}
