package in.aj.main;

import java.util.Scanner;

import in.aj.account.Account;

public class Main {
  public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	Account account = new Account("12345",10000);
	while(true)
	{
		System.out.println("Welcome to bank");
		System.out.println("1.Deposit Amount");
		System.out.println("2. Withdrew Amount");
		System.out.println("3. Check Balance");
		System.out.println("4. Get Transaction History");
		System.out.println("5. Exit");
		System.out.println("Enter Your Choice");
	    String choice = sc.nextLine();
	    switch (choice) {
		case "1":
			System.out.println("Enter amount");
		    double amount = sc.nextDouble();
			account.deposit(amount);
			break;
        case "2":
			System.out.println("Enter amount for withdrawal");
			double amount1 = sc.nextDouble();
            account.withdraw(amount1);
			break;
       case "3":
			account.getBalance();
			break;
      case "4":
	      account.printTransactionHistory();
	  break;
      case "5":
	  System.out.println("Thank You");
	  return;  

		default:
			System.out.println("Invalid Choice ! Try Again");
			break;
		}
	    }
 }
}
