package Bank_Mini_project;

import java.util.Scanner;

import ExceptionAssignments.InsufficientFunds;
import ExceptionAssignments.LowBalanceException;
import ExceptionAssignments.NegativeAmount;

public class BankMainClass {
 
	@SuppressWarnings("resource")
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		BankAccount account = null ;
		
			while(true) {
				System.out.println("\n--- Bank Details ---");
				System.out.println("1. Create Bank Account");
	            System.out.println("2. Deposit");
	            System.out.println("3. Withdraw");
	            System.out.println("4. Check Balance");
	            System.out.println("5. Exit");
	            System.out.print("Choose an option: ");
	            
	            int choice;
	            try {
	                choice = Integer.parseInt(sc.nextLine()); 
	            } catch (NumberFormatException e) {
	                System.out.println("Invalid input! Please enter only numbers (1–5).");
	                continue; // go back to menu
	            }
	            
	            switch(choice) {
	               case 1: // Create new  account
	            
					try {
						System.out.println("Enter Account number : ");
						int accNo = Integer.parseInt(sc.nextLine());
	           			sc.nextLine();
	           			
	           			System.out.print("Enter Customer Name: ");
	           			String name = sc.nextLine();
	           			
	           			System.out.print("Enter Account Type (Savings or Current): ");
	           			String type = sc.nextLine();
	           			
	           			System.out.print("Enter Initial Balance: ");
	           			float balance = sc.nextFloat();
	           			
	           		    account = new BankAccount(accNo, name, type, balance);
	           			System.out.println("Account created successfully !!!");
					} catch (NegativeAmount e) {
						e.printStackTrace();
					} catch (LowBalanceException e) {
						e.printStackTrace();
					}
	           			
	            		
	            	    
		            case 2: // Deposit
		            	if(account != null) {
		            		    try {
									System.out.print("Enter amount to deposit: ");
									float depAmt = sc.nextFloat();
									account.deposit(depAmt);
									System.out.println("Amount Deposited Successfully !!!");
									System.out.println("Balance after deposited amount is : "+ account.getBalance());
								} catch (NegativeAmount e) {
									e.printStackTrace();
								} catch (LowBalanceException e) {
									e.printStackTrace();
								}
			                    
		            	}
		            	else {
		            		System.out.println("No account found. Create account an first.");
		            	}
		            	 break; 
		            	  
		            case 3: // Withdraw
		            	if(account != null) {
		            		try {
								System.out.print("Enter amount to withdraw: ");
		                        float withAmt = sc.nextFloat();
		                        account.withdraw(withAmt);
		                        System.out.println("Amount Withdrowed Successfully !!!");
		      			        System.out.println("Updated Balance: Rs. " +account.getBalance());
							} catch (InsufficientFunds | NegativeAmount | LowBalanceException e) {
								System.out.println("Error: " + e.getMessage());
							}
		            	}
		            		else {
		            			System.out.println("No account found. Create an account first. ");
		            		}  
		            	break;
		            	
					
		            case 4: // Balance Check
		            	if(account != null) {
		            		try {
								System.out.println("Current Balance : Rs. "+ account.getBalance());
								float bal;
								bal = account.getBalance();
								System.out.println("Current Balance: Rs. " + bal);
							} catch (LowBalanceException e) {
								System.out.println("Error: " + e.getMessage());
							}
	                       
		            	}
		            	else {
		            		System.out.println("No account found. Create an account first. ");
		            	}
		            	 break;
		            	 
		            	 
		            case 5: // Exit
                        System.out.println("Thank you !!!");
                        System.exit(0);
                        break;
                        
		            default:
                        System.out.println("Invalid option. Try again.");
		            }
	            
			}
			
			
		} 
	}

