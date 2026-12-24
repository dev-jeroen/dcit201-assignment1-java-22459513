/*
 * Name: Jeroen Nii Atchere Cobblah
 * Student ID: 22459513
 * Question 4: Abstraction (Payable)
 */
public interface Payable {
    String getPaymentMethod();
    boolean pay(double amount);
    String getReceipt(double amount);
}