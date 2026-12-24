/*
 * Name: Jeroen Nii Atchere Cobblah
 * Student ID: 22459513
 * Question 1: Encapsulation (WalletTest)
 */
public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet wallet1 = new MoMoWallet("W-001", "0241234567", "Ama Mensah", "1234", 2000.0);
        MoMoWallet wallet2 = new MoMoWallet("W-002", "0209876543", "Kwame Boateng", "4321", 1500.0);

        System.out.println("Valid deposit: " + wallet1.deposit(6000.0));
        System.out.println("Invalid deposit (-50): " + wallet1.deposit(-50.0));
        System.out.println("Withdraw wrong PIN: " + wallet1.withdraw(500.0, "0000"));
        System.out.println("Valid withdraw (500): " + wallet1.withdraw(500.0, "1234"));
        System.out.println("Transfer 300 to wallet2: " + wallet1.transfer(wallet2, 300.0, "1234"));
        System.out.println("Withdraw > balance: " + wallet2.withdraw(1000.0, "4321"));
        System.out.println("Withdraw > daily limit: " + wallet1.withdraw(1500.0, "1234"));
        System.out.println("Change PIN (valid): " + wallet1.changePin("1234", "9999"));
        System.out.println("Withdraw with new PIN (100): " + wallet1.withdraw(100.0, "9999"));

        try {
            new MoMoWallet("W-003", "12345", "Invalid User", "1111", 1000.0);
        } catch (IllegalArgumentException ex) {
            System.out.println("Invalid phone caught: " + ex.getMessage());
        }

        System.out.println(wallet1);
        System.out.println(wallet2);
    }
}