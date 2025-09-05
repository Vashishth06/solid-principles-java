package NonViolatedSOLID;

public class EmailNotification implements Notifier{
    @Override
    public void sendNotification(String message) {
        System.out.println("Email: " + message);
    }
}
