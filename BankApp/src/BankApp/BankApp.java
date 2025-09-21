package BankApp;
import java.util.*;

public class BankApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<BankAccount> accounts = new ArrayList<>();

        boolean running = true;
        while (running) {
            System.out.println("\n--- Bank Menu ---");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Account Balance");
            System.out.println("4. Create New Account");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1: // Deposit
                    depositOperation(sc, accounts);
                    break;

                case 2: // Withdraw
                    withdrawOperation(sc, accounts);
                    break;

                case 3: // Check Balance
                    checkBalanceOperation(sc, accounts);
                    break;

                case 4: // Create New Account
                    createAccountOperation(sc, accounts);
                    break;

                case 5: // Exit
                    System.out.println("Thank you for using BankApp!");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid option. Try again.");
            }

            // Only ask if user did NOT exit
            if (running) {
                System.out.print("\nDo you want to go back to the main menu? (y/n): ");
                String again = sc.nextLine().trim().toLowerCase();
                if (!again.equals("y")) {
                    running = false;
                    System.out.println("Thank you for using BankApp!");
                }
            }
        }

        sc.close();
    }

    // ----------- OPERATIONS AS SEPARATE METHODS -----------

    private static void depositOperation(Scanner sc, ArrayList<BankAccount> accounts) {
        System.out.println("\n---- Deposit Operation ----");
        System.out.print("Enter Account Number: ");
        long depAcc = sc.nextLong();
        sc.nextLine();
        BankAccount depAccount = findAccount(accounts, depAcc);
        if (depAccount != null) {
            System.out.print("Enter deposit amount: ₹");
            double amount = sc.nextDouble();
            sc.nextLine();
            depAccount.deposit(amount);
        } else {
            System.out.println("Account not found.");
        }
    }

    private static void withdrawOperation(Scanner sc, ArrayList<BankAccount> accounts) {
        System.out.println("\n---- Withdraw Operation ----");
        System.out.print("Enter Account Number: ");
        long wdAcc = sc.nextLong();
        sc.nextLine();
        BankAccount wdAccount = findAccount(accounts, wdAcc);
        if (wdAccount != null) {
            System.out.print("Enter withdrawal amount: ₹");
            double amount = sc.nextDouble();
            sc.nextLine();
            wdAccount.withdraw(amount);
        } else {
            System.out.println("Account not found.");
        }
    }

    private static void checkBalanceOperation(Scanner sc, ArrayList<BankAccount> accounts) {
        System.out.println("\n---- Balance Check ----");
        System.out.print("Enter Account Number: ");
        long balAcc = sc.nextLong();
        sc.nextLine();
        BankAccount balAccount = findAccount(accounts, balAcc);
        if (balAccount != null) {
            balAccount.displayAccount();
        } else {
            System.out.println("Account not found.");
        }
    }

    private static void createAccountOperation(Scanner sc, ArrayList<BankAccount> accounts) {
        System.out.println("\n---- Create New Account ----");
        System.out.println("Choose Account Type:");
        System.out.println("1. Savings");
        System.out.println("2. Current");
        System.out.print("Your Option : ");
        int typeChoice = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Account Holder Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Initial Deposit: ");
        double deposit = sc.nextDouble();
        sc.nextLine();

        String type = (typeChoice == 1) ? "Savings" : "Current";
        long accNo = generateAccountNumber(typeChoice);

        BankAccount newAcc = new BankAccount(name, accNo, type, deposit);
        accounts.add(newAcc);
        System.out.println("--------Account Created Successfully--------");
        newAcc.displayAccount();
    }

    // ----------- HELPER METHODS -----------

    public static BankAccount findAccount(ArrayList<BankAccount> accounts, long accNo) {
        for (BankAccount acc : accounts) {
            if (acc.getAccountNumber() == accNo) {
                return acc;
            }
        }
        return null;
    }

    public static long generateAccountNumber(int typeChoice) {
        Random rand = new Random();
        long suffix = 1000000000L + rand.nextInt(900000000); // 10-digit random
        long prefix = (typeChoice == 1) ? 10L : 20L; // Savings = 10..., Current = 20...
        return prefix * 10000000000L + suffix; // Final 12-digit number
    }
}
