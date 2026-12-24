/*
 * Name: Jeroen Nii Atchere Cobblah
 * Student ID: 22459513
 * Question 4: Abstraction (PaymentTest)
 */
public class PaymentTest {
    public static void main(String[] args) {
        Payable[] payments = {
            new MobileMoneyPayment("MTN", "0241234567", 1000.0),
            new CardPayment("4821", 2500.0)
        };

        double[] amounts = { 350.0, 1200.0 };

        for (int i = 0; i < payments.length; i++) {
            boolean ok = payments[i].pay(amounts[i]);
            System.out.println("Payment " + (i + 1) + " success: " + ok);
            System.out.println(payments[i].getReceipt(amounts[i]));
        }
    }
}