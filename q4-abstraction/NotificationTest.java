// Name: Michael Asomani Quaning
// Student ID: 22443409
// Question: 4

public class NotificationTest {
    public static void main(String[] args) {
        EmailNotification email = new EmailNotification(
                "student@ug.edu.gh",
                "DCIT 201 Assignment 1",
                "Your submission has been received."
        );
        SmsNotification sms = new SmsNotification(
                "0241234567",
                "Reminder: Lecture starts at 8:00 AM."
        );
        PushNotification push = new PushNotification(
                "Michael",
                "Sakai Mobile",
                "New announcement posted in DCIT 201."
        );

        System.out.println("=== Scheduling Notifications ===");
        Schedulable[] schedulables = new Schedulable[] { email, push };
        for (Schedulable s : schedulables) {
            s.schedule("2026-12-28 08:00 AM");
        }

        System.out.println("\n=== Sending Notifications ===");
        Notification[] notifications = new Notification[] { email, sms, push };
        for (Notification n : notifications) {
            n.send();
        }
    }
}
