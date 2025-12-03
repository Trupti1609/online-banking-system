package bankapp.model;
import java.util.Date;

public class Transaction {
	

	    private String type; // Deposit or Withdraw
	    private double amount;
	    private Date date;

	    public Transaction(String type, double amount) {
	        this.type = type;
	        this.amount = amount;
	        this.date = new Date();
	    }

	    @Override
	    public String toString() {
	        return date + " - " + type + ": " + amount;
	    }
	}



