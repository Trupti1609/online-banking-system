package bankapp.service;
import bankapp.model.Account;
import bankapp.model.User;
import bankapp.database.BankDatabase;

public class BankService {
	
	private BankDatabase database;

    public BankService(BankDatabase database) {
        this.database = database;
    }

    // Deposit money
    public void deposit(User user, double amount) {
        Account account = user.getAccount();
        account.deposit(amount);
        System.out.println("Deposit successful. New balance: " + account.getBalance());
    }

    
    // Withdraw money
    public void withdraw(User user, double amount) {
        Account account = user.getAccount();
        if(account.withdraw(amount)) {
            System.out.println("Withdrawal successful. New balance: " + account.getBalance());
        } else {
            System.out.println("Insufficient funds!");
        }
    }

    // Check balance
    public void checkBalance(User user) {
        System.out.println("Current balance: " + user.getAccount().getBalance());
    }
}


   







	


