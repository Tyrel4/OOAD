import java.math.BigDecimal;

public class SavingsAccount extends BankAccount
        implements InterestBearing {

    public SavingsAccount(String accountNumber,
                          BigDecimal balance,
                          String branch) {

        super(accountNumber, balance, branch);
    }

    @Override
    public void withdraw(BigDecimal amount) {
        throw new UnsupportedOperationException(
            "Withdrawals are not allowed from savings accounts.");
    }

    @Override
    public String getAccountType() {
        return "Savings";
    }

    @Override
    public BigDecimal calculateInterest() {
        return getBalance().multiply(
            new BigDecimal("0.0005"));
    }

    @Override
    public void addInterest() {
        BigDecimal interest = calculateInterest();
        deposit(interest);
    }
}
