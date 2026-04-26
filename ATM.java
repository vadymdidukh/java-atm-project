import java.util.Scanner;

public class ATM {
    private static double balance = 0.00;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice = 0;
        boolean running = true;

        while (running) {
            System.out.println("\n===== ATM MENU =====");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();

                switch (choice) {
                    case 1:
                        checkBalance();
                        break;

                    case 2:
                        deposit(scanner);
                        break;

                    case 3:
                        withdraw(scanner);
                        break;

                    case 4:
                        running = false;
                        break;

                    default:
                        System.out.println("Invalid choice. Please enter 1-4.");
                        break;
                }

                if (choice >= 1 && choice <= 3) {
                    running = askToContinue(scanner);
                }

            } else {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next();
            }
        }

        System.out.println("Thank you for using the ATM!");
        scanner.close();
    }

    public static boolean askToContinue(Scanner scanner) {
        while (true) {
            System.out.print("Do you want to make another transaction? (yes/no): ");
            String answer = scanner.next().toLowerCase();

            if (answer.equals("yes") || answer.equals("y")) {
                return true;
            } else if (answer.equals("no") || answer.equals("n")) {
                return false;
            } else {
                System.out.println("Invalid input. Please type yes or no.");
            }
        }
    }

    public static void checkBalance() {
        System.out.printf("Current balance: $%.2f%n", balance);
    }

    public static void deposit(Scanner scanner) {
        System.out.print("Enter amount to deposit: ");

        if (scanner.hasNextDouble()) {
            double amount = scanner.nextDouble();

            if (amount > 0) {
                balance += amount;
                System.out.printf("Deposit successful. New balance: $%.2f%n", balance);
            } else {
                System.out.println("Amount must be greater than 0.");
            }

        } else {
            System.out.println("Invalid amount. Please enter a number.");
            scanner.next();
        }
    }

    public static void withdraw(Scanner scanner) {
        System.out.print("Enter amount to withdraw: ");

        if (scanner.hasNextDouble()) {
            double amount = scanner.nextDouble();

            if (balance == 0) {
                System.out.printf("Cannot withdraw. Your balance is $%.2f%n", balance);
            } else if (amount <= 0) {
                System.out.println("Amount must be greater than 0.");
            } else if (amount > balance) {
                System.out.println("Not enough money.");
            } else {
                balance -= amount;
                System.out.printf("Withdrawal successful. New balance: $%.2f%n", balance);
            }

        } else {
            System.out.println("Invalid amount. Please enter a number.");
            scanner.next();
        }
    }
}