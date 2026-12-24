/*
 * Name: Jeroen Nii Atchere Cobblah
 * Student ID: 22459513
 * Question 3: Polymorphism (Notification)
 */
public class Notification {
    protected final String recipient;
    protected final String message;

    public Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    public String send() {
        return String.format("[Generic -> %s]: %s", recipient, message);
    }
}