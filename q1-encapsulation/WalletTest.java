// NAME: APPIAGYEI DAVID
// ID: 22443142
// QUESTION 1

public class WalletTest {

    public static void main(String[] args) {
        MomoWallet w1 = new MomoWallet("Joseph Anim", "0240456776", "9945");
        MomoWallet w2 = new MomoWallet("Priscilla Ntow", "0559871234", "0023");

        System.out.println("--- DEPOSITS ---");
        report("Valid deposit (GHS 6000)", w1.deposit(6000));
        report("Invalid deposit (GHS -50)", w2.deposit(-50));

        System.out.println("\n--- WITHDRAWALS ---");
        report("Wrong PIN", w1.withdraw(200, "9999"));
        report("Withdraw GHS 500", w1.withdraw(500, "9945"));
        report("Exceeds daily limit (GHS 4800)", w1.withdraw(4800, "9945"));
        report("Larger than balance (GHS 10000)", w1.withdraw(10000, "9945"));

        System.out.println("\n--- TRANSFER ---");
        report("GHS 1200 from Joseph to Priscilla", w1.transfer(w2, 1200, "9945"));

        System.out.println("\n--- CHANGE PIN ---");
        report("Change Joseph's PIN", w1.changePin("9945", "4583"));
        report("Withdraw GHS 200 with new PIN", w1.withdraw(200, "4583"));

        System.out.println("\n--- INVALID PHONE NUMBER ---");
        try {
            new MomoWallet("Kelvin Makafui", "4355677", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught expected error: " + e.getMessage());
        }

        System.out.println("\n--- FINAL WALLET STATES ---");
        System.out.printf("%s | Transactions: %d%n", w1, w1.getTransactionCount());
        System.out.printf("%s | Transactions: %d%n", w2, w2.getTransactionCount());
    }

    private static void report(String label, boolean ok) {
        System.out.println(label + ": " + (ok ? "SUCCESS" : "FAILED"));
    }
}
