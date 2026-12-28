// Name: Michael Asomani Quaning
// Student ID: 22443409
// Question: 4

public abstract class Notification {
    private final String recipient;
    private final String message;

    public Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    public String getRecipient() {
        return recipient;
    }

    public String getMessage() {
        return message;
    }

    public abstract void send();

    public String getSummary() {
        return "To: " + recipient + " | Message: " + message;
    }
}
