import java.util.ArrayList;

public class Bank {
    private ArrayList<Account> accounts;

    public Bank() {
        accounts = new ArrayList<>();
    }

    public void addAccount(Account account) {
        accounts.add(account);
    }

    public Account findAccount(String accountNumber) {
        for (Account a : accounts) {
            if (a.getAccountNumber().equals(accountNumber))
                return a;
        }
        return null;
    }

    public void displayAll() {
        for (Account a : accounts)
            System.out.println(a);
    }

    public int size() {
        return accounts.size();
    }
}
