// Name: Michael Asomani Quaning
// Student ID: 22443409
// Question: 1 (Encapsulation - Mobile Money Wallet Test)

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet wallet1 = new MoMoWallet("Riss Mensah", "0241234567", "1234");
        MoMoWallet wallet2 = new MoMoWallet("Tobias Boateng", "0559876543", "4321");

        System.out.println("=== Testing MoMoWallet ===");

        System.out.println("Valid deposit (6000.0): " + wallet1.deposit(6000.0));

        System.out.println("Invalid deposit (-100.0): " + wallet1.deposit(-100.0));

        System.out.println("Withdraw with wrong PIN: " + wallet1.withdraw(500.0, "0000"));

        System.out.println("Successful withdraw (1000.0): " + wallet1.withdraw(1000.0, "1234"));

        System.out.println("Transfer to Tobias (500.0): " + wallet1.transfer(wallet2, 500.0, "1234"));

        System.out.println("Withdraw more than balance (wallet2, 1000.0): " + wallet2.withdraw(1000.0, "4321"));

        System.out.println("Withdraw breaking daily limit (wallet1, 4000.0): " + wallet1.withdraw(4000.0, "1234"));

        System.out.println("Change PIN (wrong old PIN): " + wallet1.changePin("9999", "5678"));
        System.out.println("Change PIN (valid): " + wallet1.changePin("1234", "5678"));
        System.out.println("Withdraw with new PIN (100.0): " + wallet1.withdraw(100.0, "5678"));

        try {
            MoMoWallet badWallet = new MoMoWallet("Invalid User", "12345", "1111");
            System.out.println(badWallet);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught invalid phone number: " + e.getMessage());
        }

        System.out.println("\n=== Final Wallet States ===");
        System.out.println(wallet1 + " | Transactions: " + wallet1.getTransactionCount());
        System.out.println(wallet2 + " | Transactions: " + wallet2.getTransactionCount());
    }
}
