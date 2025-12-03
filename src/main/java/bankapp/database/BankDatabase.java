package bankapp.database;

import bankapp.model.User;
import java.util.HashMap;

public class BankDatabase {

	    // Store users with userId as key
	    private HashMap<String, User> users;

	    public BankDatabase() {
	        users = new HashMap<>();
	    }

	    // Add a new user
	    public void addUser(User user) {
	        users.put(user.getUserId(), user);
	    }

	    // Authenticate user
	    public User authenticate(String userId, String password) {
	        User user = users.get(userId);
	        if(user != null && user.getPassword().equals(password)) {
	            return user;
	        }
	        return null; // login failed
	    }

	    // Get user by ID
	    public User getUser(String userId) {
	        return users.get(userId);
	    }
	}

	

