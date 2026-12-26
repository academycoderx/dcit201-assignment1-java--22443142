// NAME: APPIAGYEI DAVID
// ID: 22443142
// QUESTION 1

public class MomoWallet {

    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;
    public static final double DAILY_LIMIT = 5000.0;

    public MomoWallet(String ownerName, String phoneNumber, String pin) {
        if (phoneNumber == null || !phoneNumber.matches("0\\d{9}")) {
            throw new IllegalArgumentException("Phone number must be 10 digits starting with 0");
        }
        if (!isValidPin(pin)) {
            throw new IllegalArgumentException("PIN must be 4 digits");
        }
        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
    }

    private static boolean isValidPin(String pin) {
        return pin != null && pin.matches("\\d{4}");
    }

    public boolean deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount to be deposited.");
            return false;
        }
        balance += amount;
        transactionCount++;
        return true;
    }

    public boolean withdraw(double amount, String pin) {
        if (!this.pin.equals(pin)) {
            System.out.println("Invalid PIN.");
            return false;
        }
        if (amount <= 0 || amount > balance) {
            System.out.println("Invalid amount to withdraw.");
            return false;
        }
        if (withdrawnToday + amount > DAILY_LIMIT) {
            System.out.println("Amount exceeds daily limit.");
            return false;
        }
        balance -= amount;
        withdrawnToday += amount;
        transactionCount++;
        return true;
    }

    public boolean transfer(MomoWallet to, double amount, String pin) {
        if (to == null || to == this) {
            System.out.println("Invalid receiver.");
            return false;
        }
        if (!withdraw(amount, pin)) {
            return false;
        }
        return to.deposit(amount);
    }

    public boolean changePin(String oldPin, String newPin) {
        if (!pin.equals(oldPin) || !isValidPin(newPin)) {
            System.out.println("PIN not changed.");
            return false;
        }
        pin = newPin;
        return true;
    }

    public int getTransactionCount() {
        return transactionCount;
    }

    @Override
    public String toString() {
        return "%s | %s | Balance: GHS %.2f".formatted(ownerName, phoneNumber, balance);
    }
}
