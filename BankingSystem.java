package SemesterTwoProject;

import java.io.*;
	import java.util.*;

	// Main class to represent a bank account
	class BankAccount {
	    private String accountNumber;
	    private String accountHolderName;
	    private String accountType;
	    private double balance;

	    // Constructor to create new account
	    public BankAccount(String number, String name, String type, double initialBalance) {
	        this.accountNumber = number;
	        this.accountHolderName = name;
	        this.accountType = type;
	        this.balance = initialBalance;
	    }

	    // Add money to account
	    public void addMoney(double amount) {
	        if (amount > 0) {
	            balance += amount;
	            System.out.println("Successfully added: $" + amount);
	        } else {
	            System.out.println("Please enter a positive amount");
	        }
	    }

	    // Take money from account
	    public boolean takeMoney(double amount) {
	        if (amount > 0 && amount <= balance) {
	            balance -= amount;
	            System.out.println("Successfully withdrew: $" + amount);
	            return true;
	        } else {
	            System.out.println("Insufficient funds or invalid amount");
	            return false;
	        }
	    }

	    // Get current balance
	    public double getCurrentBalance() {
	        return balance;
	    }

	    // Display account information
	    public void displayAccountInfo() {
	        System.out.println("\n--- Account Details ---");
	        System.out.println("Account Number: " + accountNumber);
	        System.out.println("Holder Name: " + accountHolderName);
	        System.out.println("Account Type: " + accountType);
	        System.out.println("Current Balance: $" + balance);
	        System.out.println("------------------------\n");
	    }

	    // Convert account to string for file storage
	    public String toFileString() {
	        return accountNumber + "," + accountHolderName + "," + accountType + "," + balance;
	    }

	    // Get account number
	    public String getAccountNumber() {
	        return accountNumber;
	    }
	}

	// Class to manage all bank operations
	class BankManager {
	    private ArrayList<BankAccount> allAccounts = new ArrayList<>();

	    // Create a new bank account
	    public boolean createNewAccount(String name, String type, double initialDeposit) {
	        if (initialDeposit < 0) {
	            System.out.println("Initial deposit cannot be negative");
	            return false;
	        }

	        String newAccountNumber = generateAccountNumber();
	        BankAccount newAccount = new BankAccount(newAccountNumber, name, type, initialDeposit);
	        allAccounts.add(newAccount);
	        System.out.println("Account created successfully!");
	        System.out.println("Your new account number is: " + newAccountNumber);
	        return true;
	    }

	    // Generate unique account number
	    private String generateAccountNumber() {
	        Random random = new Random();
	        return "ACC" + (100000 + random.nextInt(900000));
	    }

	    // Find account by number
	    private BankAccount findAccountByNumber(String accountNumber) {
	        for (BankAccount account : allAccounts) {
	            if (account.getAccountNumber().equals(accountNumber)) {
	                return account;
	            }
	        }
	        return null;
	    }

	    // Add money to specific account
	    public boolean addMoneyToAccount(String accountNumber, double amount) {
	        BankAccount account = findAccountByNumber(accountNumber);
	        if (account != null) {
	            account.addMoney(amount);
	            return true;
	        }
	        System.out.println("Account not found");
	        return false;
	    }

	    // Withdraw money from account
	    public boolean withdrawFromAccount(String accountNumber, double amount) {
	        BankAccount account = findAccountByNumber(accountNumber);
	        if (account != null) {
	            return account.takeMoney(amount);
	        }
	        System.out.println("Account not found");
	        return false;
	    }

	    // Check account balance
	    public void checkAccountBalance(String accountNumber) {
	        BankAccount account = findAccountByNumber(accountNumber);
	        if (account != null) {
	            System.out.println("Current balance: $" + account.getCurrentBalance());
	        } else {
	            System.out.println("Account not found");
	        }
	    }

	    // Show account details
	    public void showAccountDetails(String accountNumber) {
	        BankAccount account = findAccountByNumber(accountNumber);
	        if (account != null) {
	            account.displayAccountInfo();
	        } else {
	            System.out.println("Account not found");
	        }
	    }

	    // Save all accounts to file
	    public void saveAccountsToFile() {
	        try (PrintWriter writer = new PrintWriter(new FileWriter("bank_data.txt"))) {
	            for (BankAccount account : allAccounts) {
	                writer.println(account.toFileString());
	            }
	            System.out.println("All account data saved successfully!");
	        } catch (IOException e) {
	            System.out.println("Error saving data: " + e.getMessage());
	        }
	    }

	    // Load accounts from file
	    public void loadAccountsFromFile() {
	        File dataFile = new File("bank_data.txt");
	        if (!dataFile.exists()) {
	            System.out.println("No existing data found. Starting fresh.");
	            return;
	        }

	        try (BufferedReader reader = new BufferedReader(new FileReader(dataFile))) {
	            String line;
	            while ((line = reader.readLine()) != null) {
	                String[] parts = line.split(",");
	                if (parts.length == 4) {
	                    String number = parts[0];
	                    String name = parts[1];
	                    String type = parts[2];
	                    double balance = Double.parseDouble(parts[3]);
	                    
	                    BankAccount account = new BankAccount(number, name, type, balance);
	                    allAccounts.add(account);
	                }
	            }
	            System.out.println("Previous account data loaded successfully!");
	        } catch (IOException e) {
	            System.out.println("Error loading data: " + e.getMessage());
	        }
	    }

	    // Get total number of accounts
	    public int getTotalAccounts() {
	        return allAccounts.size();
	    }
	}

	// Main application class
	public class SimpleBankingApp {
	    private BankManager bankManager = new BankManager();
	    private Scanner inputScanner = new Scanner(System.in);

	    public static void main(String[] args) {
	        SimpleBankingApp app = new SimpleBankingApp();
	        app.startApplication();
	    }

	    // Start the banking application
	    public void startApplication() {
	        System.out.println("🏦 Welcome to Simple Banking System!");
	        System.out.println("====================================\n");
	        
	        // Load existing data
	        bankManager.loadAccountsFromFile();
	        
	        // Show main menu
	        displayMainMenu();
	        
	        // Close scanner when done
	        inputScanner.close();
	    }

	    // Display main menu options
	    private void displayMainMenu() {
	        while (true) {
	            System.out.println("\nPlease choose an option:");
	            System.out.println("1. Create New Account");
	            System.out.println("2. Add Money to Account");
	            System.out.println("3. Withdraw Money");
	            System.out.println("4. Check Balance");
	            System.out.println("5. View Account Details");
	            System.out.println("6. Exit");
	            System.out.print("Enter your choice (1-6): ");

	            String choice = inputScanner.nextLine().trim();

	            switch (choice) {
	                case "1":
	                    createAccountProcess();
	                    break;
	                case "2":
	                    depositProcess();
	                    break;
	                case "3":
	                    withdrawProcess();
	                    break;
	                case "4":
	                    checkBalanceProcess();
	                    break;
	                case "5":
	                    viewDetailsProcess();
	                    break;
	                case "6":
	                    exitProcess();
	                    return;
	                default:
	                    System.out.println("Invalid choice. Please try again.");
	            }
	        }
	    }

	    // Process for creating new account
	    private void createAccountProcess() {
	        System.out.println("\n--- Create New Account ---");
	        
	        System.out.print("Enter full name: ");
	        String name = inputScanner.nextLine().trim();
	        
	        if (name.isEmpty()) {
	            System.out.println("Name cannot be empty");
	            return;
	        }

	        System.out.print("Enter account type (Savings/Current): ");
	        String type = inputScanner.nextLine().trim();
	        
	        if (!type.equalsIgnoreCase("Savings") && !type.equalsIgnoreCase("Current")) {
	            System.out.println("Please enter either 'Savings' or 'Current'");
	            return;
	        }

	        System.out.print("Enter initial deposit amount: $");
	        try {
	            double deposit = Double.parseDouble(inputScanner.nextLine());
	            bankManager.createNewAccount(name, type, deposit);
	        } catch (NumberFormatException e) {
	            System.out.println("Invalid amount format. Please enter numbers only.");
	        }
	    }

	    // Process for depositing money
	    private void depositProcess() {
	        System.out.println("\n--- Add Money to Account ---");
	        System.out.print("Enter account number: ");
	        String accNumber = inputScanner.nextLine().trim();
	        
	        System.out.print("Enter amount to deposit: $");
	        try {
	            double amount = Double.parseDouble(inputScanner.nextLine());
	            bankManager.addMoneyToAccount(accNumber, amount);
	        } catch (NumberFormatException e) {
	            System.out.println("Invalid amount format. Please enter numbers only.");
	        }
	    }

	    // Process for withdrawing money
	    private void withdrawProcess() {
	        System.out.println("\n--- Withdraw Money ---");
	        System.out.print("Enter account number: ");
	        String accNumber = inputScanner.nextLine().trim();
	        
	        System.out.print("Enter amount to withdraw: $");
	        try {
	            double amount = Double.parseDouble(inputScanner.nextLine());
	            bankManager.withdrawFromAccount(accNumber, amount);
	        } catch (NumberFormatException e) {
	            System.out.println("Invalid amount format. Please enter numbers only.");
	        }
	    }

	    // Process for checking balance
	    private void checkBalanceProcess() {
	        System.out.println("\n--- Check Balance ---");
	        System.out.print("Enter account number: ");
	        String accNumber = inputScanner.nextLine().trim();
	        bankManager.checkAccountBalance(accNumber);
	    }

	    // Process for viewing account details
	    private void viewDetailsProcess() {
	        System.out.println("\n--- View Account Details ---");
	        System.out.print("Enter account number: ");
	        String accNumber = inputScanner.nextLine().trim();
	        bankManager.showAccountDetails(accNumber);
	    }

	    // Process for exiting application
	    private void exitProcess() {
	        System.out.println("\nSaving your data...");
	        bankManager.saveAccountsToFile();
	        System.out.println("Thank you for using Simple Banking System!");
	        System.out.println("Goodbye! 👋");
	    }
	}


