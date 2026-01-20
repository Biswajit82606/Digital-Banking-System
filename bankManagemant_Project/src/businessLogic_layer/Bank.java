package businessLogic_layer;

import java.util.HashMap;

import controllerlayer.InsufficientBalanceException;
import persistance_layer.FileUtil;

public class Bank {

	

	    public HashMap<Integer, Account> accounts;

	    public Bank() {
	        accounts = FileUtil.load(); // load data at startup
	    }

	    public void createAccount(int accNo, String name, double balance) {
	        accounts.put(accNo, new Account(accNo, name, balance));
	        FileUtil.save(accounts);
	        System.out.println("Account created successfully!");
	    }

	    public Account getAccount(int accNo) {
	        return accounts.get(accNo);
	    }

	    // Multithreading + synchronization
	    public synchronized void transfer(int fromAcc, int toAcc, double amount)
	            throws InsufficientBalanceException {

	        Account from = accounts.get(fromAcc);
	        Account to = accounts.get(toAcc);

	        from.withdraw(amount);
	        to.deposit(amount);

	        FileUtil.save(accounts);
	        System.out.println("Transfer successful!");
	    }
	}

