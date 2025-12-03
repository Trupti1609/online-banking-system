package com.bankapp.core;

//import bankapp.model.Account;
//import bankapp.model.User;
//import bankapp.database.BankDatabase;
//import bankapp.service.BankService;
//import java.util.Scanner;
//
//
//public class BankApp {
//
//    // ANSI color codes for terminal
//    public static final String RESET = "\u001B[0m";
//    public static final String GREEN = "\u001B[32m";
//    public static final String RED = "\u001B[31m";
//    public static final String BLUE = "\u001B[34m";
//    public static final String CYAN = "\u001B[36m";
//
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        BankDatabase database = new BankDatabase();
//        BankService service = new BankService(database);
//
//        // Pre-create a user
//        Account acc = new Account("ACC1001", 1000);
//        User user = new User("Trupti", "user1", "pass123", acc);
//        database.addUser(user);
//
//        printHeader("Welcome to Online Banking System");
//
//        System.out.print("Enter User ID: ");
//        String userId = sc.nextLine();
//        System.out.print("Enter Password: ");
//        String password = sc.nextLine();
//
//        User currentUser = database.authenticate(userId, password);
//
//        if (currentUser == null) {
//            System.out.println(RED + "\nLogin failed! Please try again." + RESET);
//            return;
//        }
//
//        System.out.println(GREEN + "\nLogin successful! Welcome, " + currentUser.getName() + "!" + RESET);
//
//        int choice = 0;
//        do {
//            printMenu();
//            System.out.print("Enter your choice: ");
//            while (!sc.hasNextInt()) {
//                System.out.println(RED + "Invalid input! Enter a number." + RESET);
//                sc.next(); // consume invalid input
//            }
//            choice = sc.nextInt();
//
//            switch (choice) {
//                case 1:
//                    System.out.print(CYAN + "Enter amount to deposit: " + RESET);
//                    double depositAmount = sc.nextDouble();
//                    service.deposit(currentUser, depositAmount);
//                    break;
//                case 2:
//                    System.out.print(CYAN + "Enter amount to withdraw: " + RESET);
//                    double withdrawAmount = sc.nextDouble();
//                    service.withdraw(currentUser, withdrawAmount);
//                    break;
//                case 3:
//                    service.checkBalance(currentUser);
//                    break;
//                case 4:
//                    System.out.println(BLUE + "\nThank you for using our service!" + RESET);
//                    break;
//                default:
//                    System.out.println(RED + "Invalid choice! Try again." + RESET);
//            }
//        } while (choice != 4);
//    }
//
//    private static void printHeader(String text) {
//        System.out.println("======================================");
//        System.out.println(text);
//        System.out.println("======================================\n");
//    }
//
//    private static void printMenu() {
//        System.out.println("\n********** MENU **********");
//        System.out.println("1. Deposit");
//        System.out.println("2. Withdraw");
//        System.out.println("3. Check Balance");
//        System.out.println("4. Exit");
//        System.out.println("**************************");
//    }
//}
//
//
//	
//	
