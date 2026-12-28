// Name: Michael Asomani Quaning
// Student ID: 22443409
// Question: 4

public class SmsNotification extends Notification{
    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public void send() {
        System.out.println("[SMS] To: " + getRecipient() + " | " + getMessage());
        System.out.println();
    }
}
