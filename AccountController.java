import java.sql.*;
import java.math.*;

class AccountController {

    private AccountDAO accountDAO = new AccountDAO();
    private TransactionDAO transactionDAO = new TransactionDAO();

    // Deposit money
    public boolean deposit(BankAccount account, BigDecimal amount) {

        if (account == null) {
            return false;
        }

        BigDecimal previousBalance = account.getBalance();

        try {

            account.deposit(amount);

            saveTransaction(
                account,
                previousBalance,
                amount,
                "DEPOSIT"
            );

            System.out.println("Deposit successful.");
            return true;

        } catch (IllegalArgumentException | SQLException e) {

            account.restoreBalance(previousBalance);

            System.out.println("Deposit failed: " + e.getMessage());
            return false;
        }
    }

    // Withdraw money
    public boolean withdraw(BankAccount account, BigDecimal amount) {

        if (account == null) {
            return false;
        }

        BigDecimal previousBalance = account.getBalance();

        try {

            account.withdraw(amount);

            saveTransaction(
                account,
                previousBalance,
                amount,
                "WITHDRAWAL"
            );

            System.out.println("Withdrawal successful.");
            return true;

        } catch (IllegalArgumentException |
                 IllegalStateException |
                 UnsupportedOperationException |
                 SQLException e) {

            account.restoreBalance(previousBalance);

            System.out.println("Withdrawal failed: " + e.getMessage());
            return false;
        }
    }

    // Save the updated balance and transaction
    private void saveTransaction(BankAccount account,
                                 BigDecimal previousBalance,
                                 BigDecimal amount,
                                 String type)
                                 throws SQLException {

        accountDAO.updateBalance(
            account.getAccountNumber(),
            account.getBalance()
        );

        try {

            transactionDAO.addTransaction(
                account.getAccountNumber(),
                type,
                amount
            );

        } catch (SQLException e) {

            // Restore the database balance if transaction recording fails.
            try {
                accountDAO.updateBalance(
                    account.getAccountNumber(),
                    previousBalance
                );
            } catch (SQLException rollbackError) {
                e.addSuppressed(rollbackError);
            }

            throw e;
        }
    }

    // Calculate interest
    public BigDecimal getInterest(BankAccount account) {

        if (account instanceof InterestBearing) {

            return ((InterestBearing) account)
                .calculateInterest();
        }

        return BigDecimal.ZERO;
    }
    
    
    // Open an account and link it to the logged-in customer
public boolean openAccount(String username, BankAccount account) {

    try {

        CustomerDAO customerDAO = new CustomerDAO();

        int customerId =
            customerDAO.findCustomerIdByUsername(username);

        if (customerId == -1) {
            System.out.println("Customer not found.");
            return false;
        }

        AccountDAO accountDAO = new AccountDAO();

        accountDAO.addAccount(customerId, account);

        System.out.println("Account created successfully.");

        return true;

    } catch (SQLException e) {

        System.out.println("Account creation failed: " +
                           e.getMessage());

        return false;
    }
}
     
    // Deposit through the database
public BigDecimal depositForCustomer(
        String username, String accountNumber,
        BigDecimal amount) throws SQLException {

    return new AccountDAO().processTransaction(
        username, accountNumber, amount, "DEPOSIT"
    );
}

// Withdraw through the database
public BigDecimal withdrawForCustomer(
        String username, String accountNumber,
        BigDecimal amount) throws SQLException {

    return new AccountDAO().processTransaction(
        username, accountNumber, amount, "WITHDRAWAL"
    );
}

// Calculate interest from the database balance
public BigDecimal calculateInterestForCustomer(
        String username, String accountNumber)
        throws SQLException {

    return new AccountDAO().calculateMonthlyInterest(
        username, accountNumber
    );
}
    
}
