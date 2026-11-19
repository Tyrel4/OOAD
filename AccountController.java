import java.sql.*;
import java.math.*;

class AccountController {

    public boolean deposit(BankAccount account, BigDecimal amount) {
        try {
            account.deposit(amount);
            return true;
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    public boolean withdraw(BankAccount account, BigDecimal amount) {
        try {
            account.withdraw(amount);
            return true;
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    public BigDecimal getInterest(BankAccount account) {
        if (account instanceof InterestBearing) {
            return ((InterestBearing) account).calculateInterest();
        }
        return BigDecimal.ZERO;
    }
}