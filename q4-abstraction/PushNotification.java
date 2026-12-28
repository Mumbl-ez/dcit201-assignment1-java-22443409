// Name: Michael Asomani Quaning
// Student ID: 22443409
// Question: 4

public class PushNotification extends Notification implements Schedulable{
    private String appName;
    private String scheduledTime;

    public PushNotification(String recipient, String appName, String message) {
        super(recipient, message);
        this.appName = appName;
    }

    @Override
    public void send() {
        System.out.println("[PUSH - " + appName + "] To: " + getRecipient() + " | " + getMessage());
        if (scheduledTime != null) {
            System.out.println("Scheduled for: " + scheduledTime);
        }
        System.out.println();
    }

    @Override
    public void schedule(String dateTime) {
        this.scheduledTime = dateTime;
        System.out.println("Push notification (" + appName + ") scheduled for " + dateTime);
    }
}
