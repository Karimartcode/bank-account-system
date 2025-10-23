import java.util.ArrayList;

public class Bank {
    private ArrayList<Account> accounts;

    public Bank() {
        accounts = new ArrayList<>();
    
    public void saveToFile(String filename) {
        try (java.io.PrintWriter pw = new java.io.PrintWriter(filename)) {
            for (Account a : accounts) {
                pw.printf("%s,%s,%.2f%n", a.getAccountNumber(), a.getOwnerName(), a.getBalance());
            }
        } catch (Exception e) {
            System.out.println("Error saving: " + e.getMessage());
        }
    }

    public void loadFromFile(String filename) {
        accounts.clear();
        try (java.util.Scanner sc = new java.util.Scanner(new java.io.File(filename))) {
            while (sc.hasNextLine()) {
                String[] parts = sc.nextLine().split(",");
                Account a = new Account(parts[0], parts[1]);
                a.deposit(Double.parseDouble(parts[2]));
                accounts.add(a);
            }
        } catch (Exception e) {}
    }
}

    public void addAccount(Account account) {
        accounts.add(account);
    
    public void saveToFile(String filename) {
        try (java.io.PrintWriter pw = new java.io.PrintWriter(filename)) {
            for (Account a : accounts) {
                pw.printf("%s,%s,%.2f%n", a.getAccountNumber(), a.getOwnerName(), a.getBalance());
            }
        } catch (Exception e) {
            System.out.println("Error saving: " + e.getMessage());
        }
    }

    public void loadFromFile(String filename) {
        accounts.clear();
        try (java.util.Scanner sc = new java.util.Scanner(new java.io.File(filename))) {
            while (sc.hasNextLine()) {
                String[] parts = sc.nextLine().split(",");
                Account a = new Account(parts[0], parts[1]);
                a.deposit(Double.parseDouble(parts[2]));
                accounts.add(a);
            }
        } catch (Exception e) {}
    }
}

    public Account findAccount(String accountNumber) {
        for (Account a : accounts) {
            if (a.getAccountNumber().equals(accountNumber))
                return a;
        
    public void saveToFile(String filename) {
        try (java.io.PrintWriter pw = new java.io.PrintWriter(filename)) {
            for (Account a : accounts) {
                pw.printf("%s,%s,%.2f%n", a.getAccountNumber(), a.getOwnerName(), a.getBalance());
            }
        } catch (Exception e) {
            System.out.println("Error saving: " + e.getMessage());
        }
    }

    public void loadFromFile(String filename) {
        accounts.clear();
        try (java.util.Scanner sc = new java.util.Scanner(new java.io.File(filename))) {
            while (sc.hasNextLine()) {
                String[] parts = sc.nextLine().split(",");
                Account a = new Account(parts[0], parts[1]);
                a.deposit(Double.parseDouble(parts[2]));
                accounts.add(a);
            }
        } catch (Exception e) {}
    }
}
        return null;
    
    public void saveToFile(String filename) {
        try (java.io.PrintWriter pw = new java.io.PrintWriter(filename)) {
            for (Account a : accounts) {
                pw.printf("%s,%s,%.2f%n", a.getAccountNumber(), a.getOwnerName(), a.getBalance());
            }
        } catch (Exception e) {
            System.out.println("Error saving: " + e.getMessage());
        }
    }

    public void loadFromFile(String filename) {
        accounts.clear();
        try (java.util.Scanner sc = new java.util.Scanner(new java.io.File(filename))) {
            while (sc.hasNextLine()) {
                String[] parts = sc.nextLine().split(",");
                Account a = new Account(parts[0], parts[1]);
                a.deposit(Double.parseDouble(parts[2]));
                accounts.add(a);
            }
        } catch (Exception e) {}
    }
}

    public void displayAll() {
        for (Account a : accounts)
            System.out.println(a);
    
    public void saveToFile(String filename) {
        try (java.io.PrintWriter pw = new java.io.PrintWriter(filename)) {
            for (Account a : accounts) {
                pw.printf("%s,%s,%.2f%n", a.getAccountNumber(), a.getOwnerName(), a.getBalance());
            }
        } catch (Exception e) {
            System.out.println("Error saving: " + e.getMessage());
        }
    }

    public void loadFromFile(String filename) {
        accounts.clear();
        try (java.util.Scanner sc = new java.util.Scanner(new java.io.File(filename))) {
            while (sc.hasNextLine()) {
                String[] parts = sc.nextLine().split(",");
                Account a = new Account(parts[0], parts[1]);
                a.deposit(Double.parseDouble(parts[2]));
                accounts.add(a);
            }
        } catch (Exception e) {}
    }
}

    public boolean transfer(String from, String to, double amount) {
        Account src = findAccount(from);
        Account dst = findAccount(to);
        if (src == null || dst == null) return false;
        if (!src.withdraw(amount)) return false;
        dst.deposit(amount);
        return true;
    
    public void saveToFile(String filename) {
        try (java.io.PrintWriter pw = new java.io.PrintWriter(filename)) {
            for (Account a : accounts) {
                pw.printf("%s,%s,%.2f%n", a.getAccountNumber(), a.getOwnerName(), a.getBalance());
            }
        } catch (Exception e) {
            System.out.println("Error saving: " + e.getMessage());
        }
    }

    public void loadFromFile(String filename) {
        accounts.clear();
        try (java.util.Scanner sc = new java.util.Scanner(new java.io.File(filename))) {
            while (sc.hasNextLine()) {
                String[] parts = sc.nextLine().split(",");
                Account a = new Account(parts[0], parts[1]);
                a.deposit(Double.parseDouble(parts[2]));
                accounts.add(a);
            }
        } catch (Exception e) {}
    }
}

    public boolean removeAccount(String accountNumber) {
        Account a = findAccount(accountNumber);
        if (a == null) return false;
        accounts.remove(a);
        return true;
    
    public void saveToFile(String filename) {
        try (java.io.PrintWriter pw = new java.io.PrintWriter(filename)) {
            for (Account a : accounts) {
                pw.printf("%s,%s,%.2f%n", a.getAccountNumber(), a.getOwnerName(), a.getBalance());
            }
        } catch (Exception e) {
            System.out.println("Error saving: " + e.getMessage());
        }
    }

    public void loadFromFile(String filename) {
        accounts.clear();
        try (java.util.Scanner sc = new java.util.Scanner(new java.io.File(filename))) {
            while (sc.hasNextLine()) {
                String[] parts = sc.nextLine().split(",");
                Account a = new Account(parts[0], parts[1]);
                a.deposit(Double.parseDouble(parts[2]));
                accounts.add(a);
            }
        } catch (Exception e) {}
    }
}

    public int size() {
        return accounts.size();
    
    public void saveToFile(String filename) {
        try (java.io.PrintWriter pw = new java.io.PrintWriter(filename)) {
            for (Account a : accounts) {
                pw.printf("%s,%s,%.2f%n", a.getAccountNumber(), a.getOwnerName(), a.getBalance());
            }
        } catch (Exception e) {
            System.out.println("Error saving: " + e.getMessage());
        }
    }

    public void loadFromFile(String filename) {
        accounts.clear();
        try (java.util.Scanner sc = new java.util.Scanner(new java.io.File(filename))) {
            while (sc.hasNextLine()) {
                String[] parts = sc.nextLine().split(",");
                Account a = new Account(parts[0], parts[1]);
                a.deposit(Double.parseDouble(parts[2]));
                accounts.add(a);
            }
        } catch (Exception e) {}
    }
}

    public void saveToFile(String filename) {
        try (java.io.PrintWriter pw = new java.io.PrintWriter(filename)) {
            for (Account a : accounts) {
                pw.printf("%s,%s,%.2f%n", a.getAccountNumber(), a.getOwnerName(), a.getBalance());
            }
        } catch (Exception e) {
            System.out.println("Error saving: " + e.getMessage());
        }
    }

    public void loadFromFile(String filename) {
        accounts.clear();
        try (java.util.Scanner sc = new java.util.Scanner(new java.io.File(filename))) {
            while (sc.hasNextLine()) {
                String[] parts = sc.nextLine().split(",");
                Account a = new Account(parts[0], parts[1]);
                a.deposit(Double.parseDouble(parts[2]));
                accounts.add(a);
            }
        } catch (Exception e) {}
    }
}
