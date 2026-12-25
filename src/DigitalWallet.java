
public class DigitalWallet {
    private int walletId;
    private String username;
    private double balance;
    private double paymentLimit;
    private static int idGenerator = 1;

    public DigitalWallet() {
        walletId = idGenerator++;
        username = "Unknown";
        balance = 0;
        paymentLimit = 3000;
    }

    public DigitalWallet(String username, double balance, double paymentLimit){
        this();
        setUsername(username);
        setPaymentLimit(paymentLimit);

        if (balance >= 0 && Double.isFinite(balance)) {
            this.balance = balance;
        }
    }

    public int getWalletId() {
        return walletId;
    }

    public String getUsername() {
        return username;
    }

    public double getBalance() {
        return balance;
    }

    public double getPaymentLimit() {
        return paymentLimit;
    }

    public void setUsername(String value) {
        if (value != null && !value.trim().isEmpty()) {
            this.username = value;
        }
    }

    public void setPaymentLimit(double value) {
        if (value > 0 && Double.isFinite(value)) {
            paymentLimit = value;
        }
    }

    private boolean isValidAmount(double amount) {
        return amount > 0 && Double.isFinite(amount);
    }

    public boolean topUp(double amount) {

        if (!isValidAmount(amount) ||
                !Double.isFinite(balance + amount)) {
            return false;
        }

        balance += amount;
        return true;
    }

    public boolean makePayment(double amount) {

        if (!isValidAmount(amount) ||
                amount > balance ||
                amount > paymentLimit) {
            return false;
        }

        balance -= amount;
        return true;
    }

    @Override
    public String toString() {
        return "ID: " + walletId
                + ", Name: " + username
                + ", State: " + balance
                + ", Limit: " + paymentLimit;
    }
}
