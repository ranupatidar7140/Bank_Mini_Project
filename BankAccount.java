package Bank_Mini_project;

import ExceptionAssignments.InsufficientFunds;
import ExceptionAssignments.LowBalanceException;
import ExceptionAssignments.NegativeAmount;

public class BankAccount {

	private int accNo;
	private String custName;
	private String accType;
	private float balance;
	
	public BankAccount(int accNo, String custName, String accType, float balance) throws NegativeAmount, LowBalanceException{
		
		if(balance < 0) {
			throw new NegativeAmount("Initial balance cannot be negative");
		}
		this.accNo = accNo;
		this.custName = custName;
		this.accType = accType;
		this.balance = balance;
			
	     if(accType.equalsIgnoreCase("SavingAccount") && (balance <1000)) {
	    	 throw new LowBalanceException("Minimum balance for Savings account is Rs. 1000.");
	     }
	     else if(accType.equalsIgnoreCase("CurrentAccount") && (balance < 5000)) {
	    	 throw new LowBalanceException("Minimum balance for Current account is Rs. 5000.");
	     }
	}	
	
	
	public int getAccNo() {
		return accNo;
	}


	public void setAccNo(int accNo) {
		this.accNo = accNo;
	}


	public String getCustName() {
		return custName;
	}


	public void setCustName(String custName) {
		this.custName = custName;
	}


	public String getAccType() {
		return accType;
	}


	public void setAccType(String accType) {
		this.accType = accType;
	}

	// Get balance method
	public float getBalance() throws LowBalanceException{
		float minBalance = accType.equalsIgnoreCase("Savings") ? 1000 : 5000;
		if(balance < minBalance) {
			throw new LowBalanceException("Balance is below the minimum required !!!");
		}
		return balance;
	}
	
	public void setBalance(float balance) {
		this.balance = balance;
	}

	// Deposit method
	public void deposit(float amt) throws NegativeAmount{
		
		if(amt<0) {
			throw new NegativeAmount("Deposit amount cannot be negative !!!");
		}
		balance += amt;
		System.out.println("Amount deposited : " + amt + ", Current Balance : " + balance );
	}
	
	// Withdraw method
	public void withdraw(float amt) throws NegativeAmount , InsufficientFunds {
		
		if(amt<0) {
			throw new NegativeAmount("Withdraw amount cannot be negative !!!");
		}
		 float minBalance = accType.equalsIgnoreCase("Savings") ? 1000 : 5000;
		 
		 if((balance-amt)< minBalance) {
			 throw new InsufficientFunds("Insufficient funds: must maintain minimum balance !!!");
		 }
		 balance -=amt;
		 System.out.println("Amount withdraw : " + amt + ", Current Balance : " + balance);
	}

	
	//toString
	@Override
	public String toString() {
		return "BankAccount [accNo=" + accNo + ", custName=" + custName + ", accType=" + accType + ", balance="
				+ balance + "]";
	}

		
}
