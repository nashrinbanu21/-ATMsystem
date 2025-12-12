import java.util.*;

class BankAccount {
    private String accountNumber;
    private String holderName;
    private double balance;
    private ArrayList<String> transactions = new ArrayList<>();

    public BankAccount(String accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    // Record last 5 transactions only
    private void addTransaction(String detail) {
        if (transactions.size() == 5) {
            transactions.remove(0);  // remove oldest
        }
        transactions.add(detail);
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        balance += amount;
        addTransaction("Deposit ₹" + amount);
    }

    public boolean withdraw(double amount) {
        if (amount > balance) {
            return false; // insufficient balance
        }
        balance -= amount;
        addTransaction("Withdraw ₹" + amount);
        return true;
    }

    public void printMiniStatement() {
        if (transactions.isEmpty()) {
            System.out.println("No transactions yet.");
        } else {
            System.out.println("Mini Statement:");
            int i = 1;
            for (String t : transactions) {
                System.out.println(i++ + ". " + t);
            }
        }
    }
}

public class ATMsystem{

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Creating sample account
        BankAccount account = new BankAccount("ACC12345", "Alice", 5000);

        while (true) {
            System.out.println("\n--- ATM Menu ---");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Mini Statement");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("Current Balance: ₹" + account.getBalance());
                    break;

                case 2:
                    System.out.print("Enter amount to deposit: ");
                    double depAmt = sc.nextDouble();

                    if (depAmt <= 0) {
                        System.out.println("Invalid amount!");
                    } else {
                        account.deposit(depAmt);
                        System.out.println("Deposit successful. New balance: ₹" + account.getBalance());
                    }
                    break;

                case 3:
                    System.out.print("Enter amount to withdraw: ");
                    double wdAmt = sc.nextDouble();

                    if (wdAmt <= 0) {
                        System.out.println("Invalid amount!");
                    } else if (account.withdraw(wdAmt)) {
                        System.out.println("Withdrawal successful. New balance: ₹" + account.getBalance());
                    } else {
                        System.out.println("Insufficient balance!");
                    }
                    break;

                case 4:
                    account.printMiniStatement();
                    break;

                case 5:
                    System.out.println("Thank you for using ATM!");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
