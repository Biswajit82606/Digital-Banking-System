package businessLogic_layer;

import java.io.Serializable;
import java.util.ArrayList;

import controllerlayer.InsufficientBalanceException;

public class Account implements Serializable{


	    private int accNo;
	    private String name;
	    private double balance;
	    private ArrayList<String> transactions = new ArrayList<>();

	    public Account(int accNo, String name, double balance) {
	        this.accNo = accNo;
	        this.name = name;
	        this.balance = balance;
	        transactions.add("Account created with balance: " + balance);
	    }

	    public int getAccNo() {
	        return accNo;
	    }

	    public double getBalance() {
	        return balance;
	    }

	    public void deposit(double amount) {
	        balance += amount;
	        transactions.add("Deposited: " + amount);
	    }

	    public void withdraw(double amount) throws InsufficientBalanceException {
	        if (balance < amount) {
	            throw new InsufficientBalanceException("Insufficient Balance!");
	        }
	        balance -= amount;
	        transactions.add("Withdrawn: " + amount);
	    }

	    public void showTransactions() {
	        for (String t : transactions) {
	            System.out.println(t);
	        }
	    }
	}

