import java.math.*;

class BankingSystemTest {

    public static void main(String[] args) {

        DatabaseSetup.createTables();
        SampleData.insertSamples();

        LoginController login = new LoginController();

        if (login.login("customer1", "pass123")) {
            System.out.println("PASS: Customer login");
        } else {
            System.out.println("FAIL: Customer login");
        }

        BankAccount investment = new InvestmentAccount(
            "BW1001",
            new BigDecimal("1000.00"),
            "Gaborone");

        AccountController controller = new AccountController();

        controller.deposit(
            investment, new BigDecimal("500.00"));

        System.out.println(
            "Balance after deposit: " + investment.getBalance());

        System.out.println(
            "Monthly interest: " + controller.getInterest(investment));

        System.out.println("Integration test completed.");
    }
}
