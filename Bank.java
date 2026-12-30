package com.tka;
import java.util.Scanner;
public class Bank {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double balance = 10000;
        int choice;

        do {
            System.out.println("\nWelcome to Bank Management System");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

            case 1:
                System.out.println("Current Balance: Rs. " + balance);
                break;

            case 2:
                System.out.print("Enter deposit amount: ");
                double deposit = sc.nextDouble();

                if (deposit > 0) {
                    balance = balance + deposit;
                    System.out.println("Amount Deposited Successfully!");
                    System.out.println("Updated Balance: Rs. " + balance);
                } else {
                    System.out.println("Invalid Amount!");
                }
                break;

            case 3:
                System.out.print("Enter withdrawal amount: ");
                double withdraw = sc.nextDouble();

                if (withdraw > 0 && withdraw <= balance) {
                    balance = balance - withdraw;
                    System.out.println("Amount Withdrawn Successfully!");
                    System.out.println("Remaining Balance: Rs. " + balance);
                } else {
                    System.out.println("Insufficient Balancet!");
                }
                break;

            case 4:
                System.out.println("Thank you for using our banking system!");
                break;

            default:
                System.out.println("Invalid Choice!");
            }

        } while (choice != 4);

        sc.close();
    }
}


