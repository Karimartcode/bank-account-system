import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static Bank bank = new Bank();

    public static void main(String[] args) {
        bank.loadFromFile("bank.dat");
        while (true) {
            System.out.println("\n1.Create 2.Deposit 3.Withdraw 4.Transfer 5.Balance 6.List 7.Save 0.Exit");
            System.out.print("Choice: ");
            String choice = sc.nextLine();
            switch (choice) {
                case "0": bank.saveToFile("bank.dat"); return;
                case "1": createAccount(); break;
                case "2": deposit(); break;
                case "3": withdraw(); break;
                case "4": transfer(); break;
                case "5": checkBalance(); break;
                case "6": bank.displayAll(); break;
                case "7": bank.saveToFile("bank.dat"); break;
            }
        }
    }

    static void createAccount() {
        System.out.print("Account number: ");
        String num = sc.nextLine();
        System.out.print("Owner name: ");
        String name = sc.nextLine();
        bank.addAccount(new Account(num, name));
    }

    static void deposit() {
        System.out.print("Account number: ");
        Account a = bank.findAccount(sc.nextLine());
        if (a == null) { System.out.println("Not found"); return; }
        System.out.print("Amount: ");
        a.deposit(Double.parseDouble(sc.nextLine()));
    }

    static void withdraw() {
        System.out.print("Account number: ");
        Account a = bank.findAccount(sc.nextLine());
        if (a == null) { System.out.println("Not found"); return; }
        System.out.print("Amount: ");
        if (!a.withdraw(Double.parseDouble(sc.nextLine())))
            System.out.println("Insufficient funds");
    }

    static void transfer() {
        System.out.print("From: ");
        String from = sc.nextLine();
        System.out.print("To: ");
        String to = sc.nextLine();
        System.out.print("Amount: ");
        double amt = Double.parseDouble(sc.nextLine());
        if (!bank.transfer(from, to, amt))
            System.out.println("Transfer failed");
    }

    static void checkBalance() {
        System.out.print("Account number: ");
        Account a = bank.findAccount(sc.nextLine());
        if (a != null) System.out.println(a);
        else System.out.println("Not found");
    }
}
