/*
 * Name: Jeroen Nii Atchere Cobblah
 * Student ID: 22459513
 * Question 3: Polymorphism (NotificationTest)
 */
public class NotificationTest {
    public static void main(String[] args) {
        Notification[] notifications = {
            new EmailNotification("student@ug.edu.gh", "Sakai Alert", "Assignment 1 deadline updated."),
            new SmsNotification("0241234567", "Your MoMo transfer of GHS 300.00 succeeded."),
            new Notification("Balme Desk", "Library closes at 10:00 PM.")
        };

        for (Notification notification : notifications) {
            System.out.println(notification.send());
        }
    }
}