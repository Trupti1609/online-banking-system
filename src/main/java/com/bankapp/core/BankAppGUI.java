package com.bankapp.core;

import bankapp.database.BankDatabase;
import bankapp.model.Account;
import bankapp.model.User;
import bankapp.service.BankService;

import javax.swing.*;
import java.awt.*;

public class BankAppGUI {

    private BankDatabase database;
    private BankService service;
    private User currentUser;

    public BankAppGUI() {
        database = new BankDatabase();
        service = new BankService(database);

        // Pre-create a user for testing
        Account acc = new Account("ACC1001", 1000);
        User user = new User("Trupti", "user1", "pass123", acc);
        database.addUser(user);

        showLoginWindow();
    }

    private void showLoginWindow() {
        JFrame frame = new JFrame("Online Banking Login");
        frame.setSize(400, 250);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(null);

        JLabel userLabel = new JLabel("User ID:");
        userLabel.setBounds(50, 30, 80, 25);
        panel.add(userLabel);

        JTextField userText = new JTextField();
        userText.setBounds(150, 30, 160, 25);
        panel.add(userText);

        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setBounds(50, 70, 80, 25);
        panel.add(passwordLabel);

        JPasswordField passwordText = new JPasswordField();
        passwordText.setBounds(150, 70, 160, 25);
        panel.add(passwordText);

        JButton loginButton = new JButton("Login");
        loginButton.setBounds(150, 120, 100, 25);
        panel.add(loginButton);

        loginButton.addActionListener(e -> {
            String userId = userText.getText();
            String password = String.valueOf(passwordText.getPassword());

            User user = database.authenticate(userId, password);

            if (user != null) {
                currentUser = user;
                JOptionPane.showMessageDialog(frame, "Login successful! Welcome " + user.getName());
                frame.dispose();
                showMainWindow();
            } else {
                JOptionPane.showMessageDialog(frame, "Login failed! Try again.", 
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        frame.add(panel);
        frame.setVisible(true);
    }

    private void showMainWindow() {
        JFrame frame = new JFrame("Online Banking System");
        frame.setSize(500, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(null);

        JLabel welcomeLabel = new JLabel("Welcome, " + currentUser.getName() + "!");
        welcomeLabel.setBounds(150, 20, 300, 25);
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 16));
        panel.add(welcomeLabel);

        JButton depositButton = new JButton("Deposit");
        depositButton.setBounds(50, 80, 150, 40);
        panel.add(depositButton);

        JButton withdrawButton = new JButton("Withdraw");
        withdrawButton.setBounds(250, 80, 150, 40);
        panel.add(withdrawButton);

        JButton balanceButton = new JButton("Check Balance");
        balanceButton.setBounds(50, 150, 150, 40);
        panel.add(balanceButton);

        JButton exitButton = new JButton("Exit");
        exitButton.setBounds(250, 150, 150, 40);
        panel.add(exitButton);

        depositButton.addActionListener(e -> {
            String amountStr = JOptionPane.showInputDialog(frame, "Enter amount to deposit:");
            try {
                double amount = Double.parseDouble(amountStr);
                service.deposit(currentUser, amount);
                JOptionPane.showMessageDialog(frame,
                        "Deposit successful! New balance: " + currentUser.getAccount().getBalance());
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Invalid amount!", 
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        withdrawButton.addActionListener(e -> {
            String amountStr = JOptionPane.showInputDialog(frame, "Enter amount to withdraw:");
            try {
                double amount = Double.parseDouble(amountStr);
                if (currentUser.getAccount().withdraw(amount)) {
                    JOptionPane.showMessageDialog(frame, 
                            "Withdrawal successful! New balance: " + currentUser.getAccount().getBalance());
                } else {
                    JOptionPane.showMessageDialog(frame,
                            "Insufficient funds!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Invalid amount!", 
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        balanceButton.addActionListener(e -> {
            JOptionPane.showMessageDialog(frame,
                    "Current balance: " + currentUser.getAccount().getBalance());
        });

        exitButton.addActionListener(e -> System.exit(0));

        frame.add(panel);
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(BankAppGUI::new);
    }
}

