import java.math.*;

abstract class BankAccount {
    protected String accountNumber;
    protected BigDecimal balance;
    protected String branch;

    public BankAccount(String accountNumber, BigDecimal balance,
                       String branch) {
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.branch = branch;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public String getBranch() {
        return branch;
    }

    public void deposit(BigDecimal amount) {
        validateAmount(amount);
        balance = balance.add(amount);
    }

    public abstract void withdraw(BigDecimal amount);

    public abstract String getAccountType();

    protected void validateAmount(BigDecimal amount) {
        if (amount == null ||
            amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                "Amount must be greater than zero.");
        }
    }
    
    protected void debit(BigDecimal amount) {
    validateAmount(amount);

    if (balance.compareTo(amount) < 0) {
        throw new IllegalStateException("Insufficient funds.");
    }

    balance = balance.subtract(amount);
}

// Restore the previous balance if saving to the database fails.
void restoreBalance(BigDecimal previousBalance) {
    this.balance = previousBalance;
}

}
