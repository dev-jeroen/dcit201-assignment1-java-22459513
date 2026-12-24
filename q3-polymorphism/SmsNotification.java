/*
 * Name: Jeroen Nii Atchere Cobblah
 * Student ID: 22459513
 * Question 3: Polymorphism (SmsNotification)
 */
public class SmsNotification extends Notification {
    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String send() {
        return String.format("[SMS -> %s]: %s", recipient, message);
    }
}