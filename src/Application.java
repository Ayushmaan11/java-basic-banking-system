import java.util.Scanner;

import static java.lang.Math.*;

public class Application {
    public static void main(String[] args) {
        BankAccount obj1 =new BankAccount("AYUSH","BA0001");
        obj1.showMenu();
    }
}

class BankAccount{
    // Basic properties of any bank account

    int balance;
    int previousTransaction;
    String customerName;
    String customerId;

    // Constructor
    BankAccount(String cname,String cid){
        customerName=cname;
        customerId=cid;
    }
    //methods related to the bank account
    void deposit(int amount){
        if(amount > 0){
            balance = balance + amount;
            previousTransaction = amount;
        }
    }

    void withdraw(int amount){
        if(amount != 0 && amount <= balance){
            balance = balance - amount;
            previousTransaction = -amount;
        }
    }

    void getPreviousTransaction(){
        if(previousTransaction > 0){
            System.out.println("Deposited:" + previousTransaction);
        }else if(previousTransaction < 0){
            System.out.println("Withdrawn:" + Math.abs(previousTransaction));
        }
        else{
            System.out.println("No transaction made.");
        }
    }

    void showMenu(){
        char option = '\0';
        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to your bank account." + customerName);
        System.out.println("Your customer ID is:" + customerId);
        System.out.println("\n");
        System.out.println("A. Check Balance");
        System.out.println("B. Deposit");
        System.out.println("C. Withdraw");
        System.out.println("D. Previous Transaction");
        System.out.println("E. Exit");
        System.out.println("\n");

        do{
            System.out.print("Enter your option: ");
            option = sc.next().charAt(0);
            System.out.println("\n");

            switch (option){
                case 'A':
                    System.out.println("Balance: " + balance);
                    System.out.println("\n");
                    break;

                case 'B':
                    System.out.println("Enter the amount you want to deposit: ");
                    int amount = sc.nextInt();
                    deposit(amount);
                    System.out.println("\n");
                    break;

                case 'C':
                    System.out.println("Enter the amount you want to withdraw: ");
                    int amount2 = sc.nextInt();
                    withdraw(amount2);
                    System.out.println("\n");
                    break;

                case 'D':
                    getPreviousTransaction();
                    System.out.println("\n");
                    break;

                case 'E':
                    System.out.println("**************************");
                    break;

                default:
                    System.out.println("Invalid option");
                    break;
            }
        }while(option != 'E');
        System.out.println("\n");
        System.out.println("Thank you for using our Banking System.");
    }

}
