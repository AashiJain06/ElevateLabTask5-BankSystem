package in.aj.account;

import java.util.ArrayList;
import java.util.List;

public class Account {
  private String accountNumber;
  private double balance;
  private List<String> transactionHistory;
  
  public Account(String accountNumber,double balance)
  {
	  this.accountNumber = accountNumber;
	  this.balance = balance;
	  this.transactionHistory = new ArrayList<>();
	  this.transactionHistory.add("Initial Balance : $"+this.balance);
  }
  public void deposit(double amount)
  {
	  if(amount>0)
	  {
		  this.balance +=amount;
	     this.transactionHistory.add(" Deposited : $"+this.balance);
	     System.out.println("Deposit sucessful");
	     System.out.println("New Balance $:"+this.balance);
	  }
	  else
		  System.out.println("Deposit Amount must be positive");
  }
  public void withdraw(double amount)
  {
	  if(amount>0 && amount<=this.balance)
	  {
		  this.balance -=amount;
		  this.transactionHistory.add("Withdrew : &"+this.balance);
		  System.out.println("Withdrew sucessfully");
		  System.out.println("New Balance: $"+this.balance);
	  }
	  else if(amount>this.balance)
	  {
		  System.out.println("Insufficient balance");
	  }
	  else
	     System.out.println("wihdrawal amount should be positive");
  }

  public double getBalance()
  {
   return this.balance;
  }
  public void printTransactionHistory()
  {
	  System.out.println("Transaction history for Account Number : "+this.accountNumber);
	  for(String history : transactionHistory)
	  {
		  System.out.println(history);
	  }
	  System.out.println("---------------------");
  }
}
