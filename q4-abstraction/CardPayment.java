/*
 * Name: Jeroen Nii Atchere Cobblah
 * Student ID: 22459513
 * Question 4: Abstraction (CardPayment)
 */
public class CardPayment implements Payable {
    private final String cardLast4;
    private double creditLimit;

    public CardPayment(String cardLast4, double creditLimit) {
        this.cardLast4 = cardLast4;
        this.creditLimit = creditLimit;
    }

    @Override
    public String getPaymentMethod() {
        return "Card (*" + cardLast4 + ")";
    }

    @Override
    public boolean pay(double amount) {
        if (amount <= 0 || amount > creditLimit) {
            return false;
        }
        creditLimit -= amount;
        return true;
    }

    @Override
    public String getReceipt(double amount) {
        return String.format("[%s] Charged GHS %.2f | Remaining limit: GHS %.2f",
                getPaymentMethod(), amount, creditLimit);
    }
}