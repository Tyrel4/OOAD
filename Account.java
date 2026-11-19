

import java.math.*;

public abstract class Account {

    private final String accountNumber;
    private BigDecimal balance;
    private final Customer customer;

    public Account(String accountNumber, Customer customer,
                   BigDecimal initialBalance) {

        if (accountNumber == null || accountNumber.isBlank()) {
            throw new IllegalArgumentException("Account number is required.");
        }

        if (customer == null) {
            throw new IllegalArgumentException("An account must have a customer.");
        }

        if (initialBalance == null || initialBalance.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Invalid initial balance.");
        }

        this.accountNumber = accountNumber;
        this.customer = customer;
        this.balance = money(initialBalance);

        customer.addAccount(this);
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void deposit(BigDecimal amount) {
        validateAmount(amount);
        balance = money(balance.add(amount));
    }

    public abstract void withdraw(BigDecimal amount);

    public abstract String getAccountType();

    protected void credit(BigDecimal amount) {
        balance = money(balance.add(amount));
    }

    protected void debit(BigDecimal amount) {
        validateAmount(amount);

        if (balance.compareTo(amount) < 0) {
            throw new IllegalStateException("Insufficient funds.");
        }

        balance = money(balance.subtract(amount));
    }

    protected void validateAmount(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero.");
        }
    }

    protected BigDecimal money(BigDecimal amount) {
        return amount.setScale(2, RoundingMode.HALF_UP);
    }
}
