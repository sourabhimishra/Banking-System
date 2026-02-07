package bankingsystem;

import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BankOperations bank = new BankOperations();
        int choice;

        do {
            System.out.println("\n--- BANKING SYSTEM ---");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Check Balance");
            System.out.println("5. Exit");
            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1: bank.createAccount(); break;
                case 2: bank.deposit(); break;
                case 3: bank.withdraw(); break;
                case 4: bank.checkBalance(); break;
                case 5: System.out.println("Thank You!"); break;
                default: System.out.println("Invalid Choice");
            }
        } while (choice != 5);
    }
}
