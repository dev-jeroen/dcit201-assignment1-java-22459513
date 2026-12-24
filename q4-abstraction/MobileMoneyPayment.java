/*
 * Name: Jeroen Nii Atchere Cobblah
 * Student ID: 22459513
 * Question 4: Abstraction (MobileMoneyPayment)
 */
public class MobileMoneyPayment implements Payable {
    private final String provider;
    private final String phoneNumber;
    private double balance;

    public MobileMoneyPayment(String provider, String phoneNumber, double initialBalance) {
        this.provider = provider;
        this.phoneNumber = phoneNumber;
        this.balance = initialBalance;
    }

    @Override
    public String getPaymentMethod() {
        return provider + " MoMo";
    }

    @Override
    public boolean pay(double amount) {
        if (amount <= 0 || amount > balance) {
            return false;
        }
        balance -= amount;
        return true;
    }

    @Override
    public String getReceipt(double amount) {
        return String.format("[%s -> %s] Paid GHS %.2f | Remaining: GHS %.2f",
                getPaymentMethod(), phoneNumber, amount, balance);
    }
}