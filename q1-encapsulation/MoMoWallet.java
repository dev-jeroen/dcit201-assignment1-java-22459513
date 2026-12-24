/*
 * Name: Jeroen Nii Atchere Cobblah
 * Student ID: 22459513
 * Question 1: Encapsulation (MoMoWallet)
 */
public class MoMoWallet {
    private final String walletId;
    private final String phoneNumber;
    private final String ownerName;
    private double balance;
    private String pin;
    private double dailyLimit;
    private double withdrawnToday;

    public MoMoWallet(String walletId, String phoneNumber, String ownerName, String pin, double dailyLimit) {
        if (phoneNumber == null || !phoneNumber.matches("0\\d{9}")) {
            throw new IllegalArgumentException("Phone number must be 10 digits starting with 0.");
        }
        if (pin == null || !pin.matches("\\d{4}")) {
            throw new IllegalArgumentException("PIN must be a 4-digit number.");
        }
        if (dailyLimit <= 0) {
            throw new IllegalArgumentException("Daily limit must be greater than 0.");
        }

        this.walletId = walletId;
        this.phoneNumber = phoneNumber;
        this.ownerName = ownerName;
        this.pin = pin;
        this.dailyLimit = dailyLimit;
        this.balance = 0.0;
        this.withdrawnToday = 0.0;
    }

    public String getWalletId() {
        return walletId;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public double getBalance() {
        return balance;
    }

    public double getDailyLimit() {
        return dailyLimit;
    }

    public String getMaskedPhoneNumber() {
        return phoneNumber.substring(0, 3) + "****" + phoneNumber.substring(7);
    }

    public boolean deposit(double amount) {
        if (amount <= 0) {
            return false;
        }
        balance += amount;
        return true;
    }

    public boolean withdraw(double amount, String enteredPin) {
        if (!verifyPin(enteredPin) || amount <= 0) {
            return false;
        }
        if (amount > balance || (withdrawnToday + amount) > dailyLimit) {
            return false;
        }
        balance -= amount;
        withdrawnToday += amount;
        return true;
    }

    public boolean transfer(MoMoWallet recipient, double amount, String enteredPin) {
        if (recipient == null || !withdraw(amount, enteredPin)) {
            return false;
        }
        recipient.deposit(amount);
        return true;
    }

    public boolean changePin(String oldPin, String newPin) {
        if (!verifyPin(oldPin) || newPin == null || !newPin.matches("\\d{4}")) {
            return false;
        }
        this.pin = newPin;
        return true;
    }

    private boolean verifyPin(String enteredPin) {
        return enteredPin != null && enteredPin.equals(this.pin);
    }

    @Override
    public String toString() {
        return String.format("%s (%s): GHS %.2f", ownerName, getMaskedPhoneNumber(), balance);
    }
}