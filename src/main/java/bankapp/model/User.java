package bankapp.model;

public class User {
	
	    private String name;
	    private String userId;
	    private String password;
	    private Account account;

	    public User(String name, String userId, String password, Account account) {
	        this.name = name;
	        this.userId = userId;
	        this.password = password;
	        this.account = account;
	    }

	    // Getters and setters
	    public String getName() { return name; }
	    public String getUserId() { return userId; }
	    public String getPassword() { return password; }
	    public Account getAccount() { return account; }

	    public void setName(String name) { this.name = name; }
	    public void setPassword(String password) { this.password = password; }
	    public void setAccount(Account account) { this.account = account; }
	}



