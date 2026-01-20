package persistance_layer;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.HashMap;

import businessLogic_layer.Account;

public class FileUtil {

	

	    private static final String FILE_NAME = "accounts.dat";

	    // Save data to file
	    public static void save(HashMap<Integer, Account> accounts) {
	        try (ObjectOutputStream oos =
	                     new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
	            oos.writeObject(accounts);
	        } catch (IOException e) {
	            System.out.println("File save error");
	        }
	    }

	    // Load data from file
	    @SuppressWarnings("unchecked")
	    public static HashMap<Integer, Account> load() {
	        try (ObjectInputStream ois =
	                     new ObjectInputStream(new FileInputStream(FILE_NAME))) {
	            return (HashMap<Integer, Account>) ois.readObject();
	        } catch (Exception e) {
	            return new HashMap<>();
	        }
	    }
	}

