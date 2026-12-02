import java.math.*;

public class InvestmentAccount extends BankAccount
        implements InterestBearing {

    public InvestmentAccount(String accountNumber,
                             BigDecimal balance,
                             String branch) {

        super(accountNumber, balance, branch);

        if (balance.compareTo(new BigDecimal("500.00")) < 0) {
            throw new IllegalArgumentException(
                "Investment account requires a minimum opening deposit of BWP 500.");
        }
    }

    @Override
    public void withdraw(BigDecimal amount) {
        debit(amount);
    }

    @Override
    public String getAccountType() {
        return "Investment";
    }

    @Override
    public BigDecimal calculateInterest() {
        return getBalance().multiply(new BigDecimal("0.05"));
    }

    @Override
    public void addInterest() {
        BigDecimal interest = calculateInterest();
        deposit(interest);
    }
}
