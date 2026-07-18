import java.util.Scanner;

// Step 4: Class representing the user's bank account
class BankAccount {
    private double balance;

    public BankAccount(double initialBalance) {
        this.balance = initialBalance;
    }

    public double getBalance() {
        return balance;
    }

    public void addBalance(double amount) {
        balance += amount;
    }

    // Returns true if withdrawal succeeded, false if insufficient balance
    public boolean deductBalance(double amount) {
        if (amount > balance) {
            return false;
        }
        balance -= amount;
        return true;
    }
}

// Step 1 & 3: Class representing the ATM machine
class ATM {
    private BankAccount account;

    // Step 5: Connect the ATM with the user's bank account
    public ATM(BankAccount account) {
        this.account = account;
    }

    public void withdraw(double amount) {
        // Step 6: Validate input
        if (amount <= 0) {
            System.out.println("Invalid amount. Please enter an amount greater than 0.");
            return;
        }
        boolean success = account.deductBalance(amount);
        // Step 7: Display appropriate messages
        if (success) {
            System.out.printf("Withdrawal successful! You withdrew Rs. %.2f%n", amount);
            System.out.printf("Remaining balance: Rs. %.2f%n", account.getBalance());
        } else {
            System.out.println("Transaction failed: Insufficient balance.");
            System.out.printf("Your current balance is: Rs. %.2f%n", account.getBalance());
        }
    }

    public void deposit(double amount) {
        // Step 6: Validate input
        if (amount <= 0) {
            System.out.println("Invalid amount. Please enter an amount greater than 0.");
            return;
        }
        account.addBalance(amount);
        // Step 7: Display appropriate messages
        System.out.printf("Deposit successful! You deposited Rs. %.2f%n", amount);
        System.out.printf("Updated balance: Rs. %.2f%n", account.getBalance());
    }

    public void checkBalance() {
        System.out.printf("Your current balance is: Rs. %.2f%n", account.getBalance());
    }
}

// Step 2: User interface for the ATM
public class ATMInterface {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Start with a sample account balance
        BankAccount myAccount = new BankAccount(5000.00);
        ATM atm = new ATM(myAccount);

        boolean running = true;

        System.out.println("=====================================");
        System.out.println("         WELCOME TO JAVA ATM");
        System.out.println("=====================================");

        while (running) {
            System.out.println("\n--------- ATM MENU ---------");
            System.out.println("1. Withdraw");
            System.out.println("2. Deposit");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");
            System.out.print("Choose an option (1-4): ");

            if (!sc.hasNextInt()) {
                System.out.println("Invalid input. Please enter a number between 1 and 4.");
                sc.next();
                continue;
            }

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter amount to withdraw: Rs. ");
                    if (sc.hasNextDouble()) {
                        double withdrawAmount = sc.nextDouble();
                        atm.withdraw(withdrawAmount);
                    } else {
                        System.out.println("Invalid amount entered.");
                        sc.next();
                    }
                    break;

                case 2:
                    System.out.print("Enter amount to deposit: Rs. ");
                    if (sc.hasNextDouble()) {
                        double depositAmount = sc.nextDouble();
                        atm.deposit(depositAmount);
                    } else {
                        System.out.println("Invalid amount entered.");
                        sc.next();
                    }
                    break;

                case 3:
                    atm.checkBalance();
                    break;

                case 4:
                    running = false;
                    System.out.println("\nThank you for using Java ATM. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid option. Please choose between 1 and 4.");
            }
        }

        sc.close();
    }
}
