import java.util.*;

public class Customer {

    private final String customerId;
    private final String firstName;
    private final String surname;
    private final String address;

    private final List<Account> accounts = new ArrayList<>();

    public Customer(String customerId, String firstName,
                    String surname, String address) {

        this.customerId = customerId;
        this.firstName = firstName;
        this.surname = surname;
        this.address = address;
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getSurname() {
        return surname;
    }

    public String getAddress() {
        return address;
    }

    public List<Account> getAccounts() {
        return accounts;
    }

    public void addAccount(Account account) {
        if (account != null && !accounts.contains(account)) {
            accounts.add(account);
        }
    }
}
