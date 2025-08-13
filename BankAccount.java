import java.util.Scanner;

public class BankAccount {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double balance = 0;
        System.out.println("Your starting balance is $" + balance);

        while (true) {
            System.out.println("\nChoose an option:");
            System.out.println("1. Deposit Money");
            System.out.println("2. Withdraw Money");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            if (!scanner.hasNextInt()) {
                System.out.println("Please enter a valid number.");
                scanner.next();
                continue;
            }

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter amount to deposit: ");
                    if (scanner.hasNextDouble()) {
                        double amount = scanner.nextDouble();
                        if (amount > 0) {
                            balance += amount;
                            System.out.println("Deposited $" + amount + ". New balance: $" + balance);
                        } else {
                            System.out.println("Amount must be positive.");
                        }
                    } else {
                        System.out.println("Invalid amount.");
                        scanner.next();
                    }
                    break;

                case 2:
                    System.out.print("Enter amount to withdraw: ");
                    if (scanner.hasNextDouble()) {
                        double amount = scanner.nextDouble();
                        if (amount <= balance && amount > 0) {
                            balance -= amount;
                            System.out.println("Withdrawn $" + amount + ". New balance: $" + balance);
                        } else {
                            System.out.println("Invalid amount or not enough balance.");
                        }
                    } else {
                        System.out.println("Invalid amount.");
                        scanner.next();
                    }
                    break;

                case 3:
                    System.out.println("Your current balance is: $" + balance);
                    break;

                case 4:
                    System.out.println("Thank you for using Simple Bank!");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid choice.");
                    break;
            }
        }
    }
}
