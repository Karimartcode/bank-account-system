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

    public boolean transfer(String from, String to, double amount) {
        Account src = findAccount(from);
        Account dst = findAccount(to);
        if (src == null || dst == null) return false;
        if (!src.withdraw(amount)) return false;
        dst.deposit(amount);
        return true;
    }

    public boolean removeAccount(String accountNumber) {
        Account a = findAccount(accountNumber);
        if (a == null) return false;
        accounts.remove(a);
        return true;
    }

    public int size() {
        return accounts.size();
    }
}
