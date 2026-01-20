package application_layer;

import java.util.Scanner;


import businessLogic_layer.Bank;
import persistance_layer.FileUtil;

public class BankApp {
    public static void main(String[] args) {

        Bank bank = new Bank();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n---- BANK MANAGEMENT SYSTEM ----");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transfer");
            System.out.println("5. Check Balance");
            System.out.println("6. Transaction History");
            System.out.println("7. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();

            try {
                switch (choice) {

                    case 1:
                        System.out.print("Account No: ");
                        int accNo = sc.nextInt();
                        System.out.print("Name: ");
                        String name = sc.next();
                        System.out.print("Initial Balance: ");
                        double bal = sc.nextDouble();
                        bank.createAccount(accNo, name, bal);
                        break;

                    case 2:
                        System.out.print("Account No: ");
                        accNo = sc.nextInt();
                        System.out.print("Amount: ");
                        bank.getAccount(accNo).deposit(sc.nextDouble());
                        FileUtil.save(bank.accounts);
                        System.out.println("Deposit successful!");
                        break;

                    case 3:
                        System.out.print("Account No: ");
                        accNo = sc.nextInt();
                        System.out.print("Amount: ");
                        bank.getAccount(accNo).withdraw(sc.nextDouble());
                        FileUtil.save(bank.accounts);
                        System.out.println("Withdrawal successful!");
                        break;

                    case 4:
                        System.out.print("From Account: ");
                        int from = sc.nextInt();
                        System.out.print("To Account: ");
                        int to = sc.nextInt();
                        System.out.print("Amount: ");
                        double amt = sc.nextDouble();

                        new Thread(() -> {
                            try {
                                bank.transfer(from, to, amt);
                            } catch (Exception e) {
                                System.out.println(e.getMessage());
                            }
                        }).start();
                        break;

                    case 5:
                        System.out.print("Account No: ");
                        accNo = sc.nextInt();
                        System.out.println("Balance: " +
                                bank.getAccount(accNo).getBalance());
                        break;

                    case 6:
                        System.out.print("Account No: ");
                        accNo = sc.nextInt();
                        bank.getAccount(accNo).showTransactions();
                        break;

                    case 7:
                        System.out.println("Thank you!");
                        System.exit(0);
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
