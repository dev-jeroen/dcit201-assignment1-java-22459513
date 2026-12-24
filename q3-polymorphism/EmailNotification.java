/*
 * Name: Jeroen Nii Atchere Cobblah
 * Student ID: 22459513
 * Question 3: Polymorphism (EmailNotification)
 */
public class EmailNotification extends Notification {
    private final String subject;

    public EmailNotification(String recipient, String subject, String message) {
        super(recipient, message);
        this.subject = subject;
    }

    @Override
    public String send() {
        return String.format("[Email -> %s | %s]: %s", recipient, subject, message);
    }
}