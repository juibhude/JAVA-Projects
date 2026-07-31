/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.api;

import java.util.Scanner;

public class BankAccountMain {
    private double balance;
    
    public BankAccountMain(double initialBalance){
        if(initialBalance >=0){
            this.balance =initialBalance;
        }else{
           this.balance =0;
        }
    }
    
    public double getBalance(){
        return balance;
    }
    
    public void deposit(double amount){
        balance +=amount;
    }
    
    public boolean withdraw(double amount){
        if(amount <= balance)
            balance -= amount;
        return true;
    }
}


class ATM{
    private BankAccountMain account;
    private Scanner scanner;
    
    public ATM(BankAccountMain account){
        this.account =account;
        this.scanner =new Scanner(System.in);
    }
    
   
    public void start(){
        int choice = 0;
        do{
            System.out.println("\n ---ATM INTERFACE---");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Exit");
            System.out.println("Choose an option:");
            
             
            if(!scanner.hasNextInt()){
                System.out.println("Invalid input. Please enter a number");
                scanner.next();
                continue;
            }
            choice =scanner.nextInt();
            
            switch(choice){
                case 1:
                    checkBalance();
                    break;
                case 2:
                    handleDeposit();
                    break;
                case 3:
                    handleWithdraw();
                    break;
                case 4:
                    System.out.println("Thank you for using the ATM. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please select options 1-4.");
            }
        }while (choice !=4);
    }
    
    
    private void checkBalance(){
        System.out.printf("Your current balance is:", account.getBalance());
    }
    
   
    private void handleDeposit(){
        System.out.println("Enter deposit amount:");
        if(!scanner.hasNextDouble()){
            System.out.println("Transaction failed :Deposit amount must be greater than zero.");
            scanner.next();
            return;
        }
        double amount =scanner.nextDouble();
        
        if(amount <= 0){
            System.out.println("Transaction failed: Deposit amount must be greater than zero.");
        }else {
            account.deposit(amount);
            System.out.printf("Successfully deposited: $%.2f\n",amount);
            checkBalance();
        }      
    }
    
    
    private void handleWithdraw(){
        System.out.println("Enter withdrawal amount:");
        if(!scanner.hasNextDouble()){
            System.out.println("Transcation failed: Invalid numerical amount.");
            scanner.next();
            return;
        }
        double amount =scanner.nextDouble();
     
        if(amount <=0){
            System.out.println("Transaction failed: Withdrawal amount must be greater than zero.");
        }else if  (account.withdraw(amount)){
            System.out.println("Successfully withdrew:"+amount);
        checkBalance();
         }else {
            System.out.println("Transaction failed: Insufficient funds available.");
         }


}
