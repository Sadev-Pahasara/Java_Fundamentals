package Basics;

import java.util.Scanner;

public class BankAccount {
	
	private int accountNumber;
	private String accountHolderName;
	private double balance;
	
	
	//setters
	public void setAccountNumber(int accountNumber) {
		this.accountNumber = accountNumber;
	}
	
	public void setAccountHolderName(String accountHolderName) {
		this.accountHolderName = accountHolderName;
	}
	
	public void setBalance(double balance) {
		this.balance = balance;
	}
	
	//getters
	
	public int getAccountNumber(){
		return accountNumber;
	}
	
	public String getAccountHolderName(){
		return accountHolderName;
	}
	
	public double getBalance(){
		return balance;
	}
	
	// method to deposit
	
	public void deposit( double amount) {
		
		if(amount>0){
			balance = balance+amount;
			System.out.println("Deposit Successfull ! ");
			
		} else {

			System.out.println("Deposit Unsuccessfull ! ");
			System.out.println("invalid deposit amount");
		}
		
	}
	
	
	// method to withdraw
	
	public void withdraw( double amount) {
		
		if(amount>0 && amount<=balance){
			balance = balance-amount;
			System.out.println("withdraw Successfull ! ");
			
		} else {

			System.out.println("withdraw Unsuccessfull ! ");
			System.out.println(" Insufficient balance ");
			System.out.println("invalid withdraw amount ");
		}
		
	}

	// check Balance
	
	public double checkBalance() {

	    return balance;

	}
	
	// Display Account Details
	
	public void displayAccountDetails() {

        System.out.println("\n----- Bank Account Details -----");

        System.out.println("Bank Account Number: " + getAccountNumber());
        System.out.println("Bank Account Holder Name: " + getAccountHolderName());
        System.out.println("Bank Account Balance: " + getBalance() + "LKR");
	}
	
	// main method	
	public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        
        BankAccount account = new BankAccount();
        
     // Get details from user
        System.out.print("Enter Bank Account Number: ");
        account.setAccountNumber(input.nextInt());
        input.nextLine();

        System.out.print("Enter Bank Account Holder Name: ");
        account.setAccountHolderName(input.nextLine());

        System.out.print("Enter Bank Balance: ");
        account.setBalance(input.nextDouble());
        
        System.out.print("Enter diposit amount: ");
        double depositAmount = input.nextDouble();
        account.deposit(depositAmount);
        
        System.out.print("Enter withdrawal amount: ");
        double withdrawAmount = input.nextDouble();
        account.withdraw(withdrawAmount);
        
                
     // Display employee details
        account.displayAccountDetails();
        
        input.close();
	}

}
