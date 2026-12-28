// Name: Michael Asomani Quaning
// Student ID: 22443409
// Question: 4

public class EmailNotification extends Notification implements Schedulable{
    private String subject;
    private String scheduledTime;

    public EmailNotification(String recipient, String subject, String message) {
        super(recipient, message);
        this.subject = subject;
    }

    public String getSubject() {
        return subject;
    }

    @Override
    public void send() {
        System.out.println("[EMAIL] To: " + getRecipient() + " | Subject: " + subject);
        System.out.println("Body: " + getMessage());
        if (scheduledTime != null) {
            System.out.println("Scheduled for: " + scheduledTime);
        }
        System.out.println();
    }

    @Override
    public void schedule(String dateTime) {
        this.scheduledTime = dateTime;
        System.out.println("Email to " + getRecipient() + " scheduled for " + dateTime);
    }
}
