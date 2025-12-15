import java.util.Scanner;

public class BankingApplication {
    static int currentBalance = 1000;

    public static void displayMenu() {
        System.out.println("""
                Welcome to Banking Application
                Select:
                1. Check current balance
                2. Deposit money
                3. Withdraw money
                4. Exit
                """);
    }

    public int deposit(int depositAmount) {
        System.out.println("Deposit successful");
        return currentBalance = currentBalance + depositAmount;
    }

    public int withdraw(int withdrawAmount) {
        if (withdrawAmount > currentBalance) {
            System.out.println("Insufficient balance");
            return currentBalance;
        }
        System.out.println("Withdrawal successful");
        return currentBalance = currentBalance - withdrawAmount;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BankingApplication bankingApp = new BankingApplication();
        int option;

        do {
            displayMenu();
            option = scanner.nextInt();

            if (option == 1) {
                System.out.println("Current Balance: " + currentBalance);
            } else if (option == 2) {
                System.out.println("Enter amount to deposit: ");
                int depositAmount = scanner.nextInt();
                bankingApp.deposit(depositAmount);
                System.out.println("Current Balance: " + currentBalance);
            } else if (option == 3) {
                System.out.println("Enter amount to withdraw: ");
                int withdrawAmount = scanner.nextInt();
                bankingApp.withdraw(withdrawAmount);
                System.out.println("Current Balance: " + currentBalance);
            } else if (option == 4) {
                System.out.println("Thank you for using the Banking Application. Goodbye!");
            } else {
                System.out.println("Invalid option selected");
            }
        } while (option != 4);

        scanner.close();
    }
}
