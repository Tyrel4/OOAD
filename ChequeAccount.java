import java.math.*;

class ChequeAccount extends BankAccount {

    private String employer;
    private String employerAddress;

    public ChequeAccount(String number, BigDecimal balance,
                         String branch, String employer,
                         String employerAddress) {

        super(number, balance, branch);

        if (employer == null || employer.trim().isEmpty() ||
            employerAddress == null ||
            employerAddress.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Employment details are required.");
        }

        this.employer = employer;
        this.employerAddress = employerAddress;
    }

    @Override
    public void withdraw(BigDecimal amount) {
        validateAmount(amount);

        if (balance.compareTo(amount) < 0) {
            throw new IllegalArgumentException(
                "Insufficient funds.");
        }

        balance = balance.subtract(amount);
    }

    @Override
    public String getAccountType() {
        return "Cheque Account";
    }
}