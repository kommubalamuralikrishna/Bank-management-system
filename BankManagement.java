import java.util.*;

// Custom Exception for invalid transactions
class InvalidAmountException extends Exception {
    InvalidAmountException(String msg) {
        super(msg);
    }
}

// Account class (OOP)
class Account {
    int accNo;
    String name;
    double balance;

    Account(int accNo, String name, double balance) {
        this.accNo = accNo;
        this.name = name;
        this.balance = balance;
    }

    // Deposit with validation
    void deposit(double amount) throws InvalidAmountException {
        if (amount <= 0) {
            throw new InvalidAmountException("Invalid deposit amount");
        }
        balance += amount;
        System.out.println("Deposited: " + amount);
    }

    // Withdraw with validation
    void withdraw(double amount) throws InvalidAmountException {
        if (amount <= 0) {
            throw new InvalidAmountException("Invalid withdraw amount");
        }
        if (amount > balance) {
            throw new InvalidAmountException("Insufficient balance");
        }
        balance -= amount;
        System.out.println("Withdrawn: " + amount);
    }

    void display() {
        System.out.println(accNo + " | " + name + " | Balance: " + balance);
    }
}

public class BankManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // HashMap for fast access
        HashMap<Integer, Account> accounts = new HashMap<>();

        // ArrayList to store transaction history
        ArrayList<String> transactions = new ArrayList<>();

        while (true) {
            System.out.println("\n1.Create 2.Deposit 3.Withdraw 4.Display 5.Exit");
            int choice = sc.nextInt();

            try {
                switch (choice) {

                    case 1:
                        System.out.print("Acc No: ");
                        int accNo = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Name: ");
                        String name = sc.nextLine();

                        System.out.print("Balance: ");
                        double bal = sc.nextDouble();

                        accounts.put(accNo, new Account(accNo, name, bal));
                        transactions.add("Account created: " + accNo);
                        break;

                    case 2:
                        System.out.print("Acc No: ");
                        accNo = sc.nextInt();

                        if (accounts.containsKey(accNo)) {
                            System.out.print("Amount: ");
                            double amt = sc.nextDouble();

                            accounts.get(accNo).deposit(amt);
                            transactions.add("Deposited " + amt + " to " + accNo);
                        } else {
                            System.out.println("Account not found");
                        }
                        break;

                    case 3:
                        System.out.print("Acc No: ");
                        accNo = sc.nextInt();

                        if (accounts.containsKey(accNo)) {
                            System.out.print("Amount: ");
                            double amt = sc.nextDouble();

                            accounts.get(accNo).withdraw(amt);
                            transactions.add("Withdrawn " + amt + " from " + accNo);
                        } else {
                            System.out.println("Account not found");
                        }
                        break;

                    case 4:
                        for (Account acc : accounts.values()) {
                            acc.display();
                        }
                        break;

                    case 5:
                        System.out.println("Thank you");
                        return;
                }
            } catch (InvalidAmountException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
