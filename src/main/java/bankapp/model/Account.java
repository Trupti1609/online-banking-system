package bankapp.model;

public class Account {

	    private String accountNumber;
	    private double balance;

	    public Account(String accountNumber, double balance) {
	        this.accountNumber = accountNumber;
	        this.balance = balance;
	    }

	    // Getters and setters
	    public String getAccountNumber() { return accountNumber; }
	    public double getBalance() { return balance; }

	    public void deposit(double amount) {
	        balance += amount;
	    }

	    public boolean withdraw(double amount) {
	        if(amount <= balance) {
	            balance -= amount;
	            return true;
	        } else {
	            return false; // insufficient funds
	        }
	    }
	}

	
	

