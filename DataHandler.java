package passwordmanager.data;

import java.io.*;
import java.util.*;
import java.util.stream.Collectors; // For easier manipulation

// Class that handles reading, writing, and verifying data
public class DataHandler {
    private static final String USER_FILE = "users.txt"; // usernames/passwords are stored here
    private static final String ENTRY_FILE = "entries.txt"; // other entry data is stored here

    // Save user credentials
    public static void saveCredentials(String username, String password) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(USER_FILE, true))) { // open the users.txt file
            writer.write(username + ":" + password); // format usernames and passwords as "username:password"
            writer.newLine(); // add a new line for separation
        } catch (IOException e) { // if error happens when writing to the file
            e.printStackTrace();
        }
    }

    // Validate user credentials during login
    public static boolean validateCredentials(String username, String password) {
        try (BufferedReader reader = new BufferedReader(new FileReader(USER_FILE))) { // open users.txt and read line by line
            String line;
            while ((line = reader.readLine()) != null) { // read through the file line by line until end is reached
                String[] credentials = line.split(":"); // split at the ":" character into username and password
                if (credentials[0].equals(username) && credentials[1].equals(password)) { // check if username and password match
                    return true; // login successful
                }
            }
        } catch (IOException e) { // handle errors for reading issues
            e.printStackTrace();
        }
        return false; // defaults to false if no match is found
    }

    // Check if username exists (for account creation)
    public static boolean doesUsernameExist(String username) {
        try (BufferedReader reader = new BufferedReader(new FileReader(USER_FILE))) { // load file for reading
            String line;
            while ((line = reader.readLine()) != null) { // read line by line
                String[] credentials = line.split(":"); // delim line to separate username and password
                if (credentials[0].equals(username)) { // check if the username matches
                    return true; // username already exists
                }
            }
        } catch (FileNotFoundException e) {
            return false; // if file not exists, username can't exist
        } catch (IOException e) { // handle reading exceptions
            e.printStackTrace();
        }
        return false; // username does not exist
    }

    // Save new entries for descriptions, usernames, and passwords
    public static boolean saveEntry(String description, String username, String password) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(ENTRY_FILE, true))) {
            writer.write(description + ":" + username + ":" + password);
            writer.newLine(); // creates space between entries
            return true; // Successfully saved the entry
        } catch (IOException e) { // catch file writing errors
            e.printStackTrace();
        }
        return false; // Failure to save entry
    }

    public static boolean deleteEntry(String description) {
        // Sanitize the input description
        description = description.trim();

        // Check if the file exists
        File file = new File(ENTRY_FILE);
        if (!file.exists()) {
            System.out.println("File not found: " + ENTRY_FILE);
            return false;
        }

        // Get all entries and filter out the one to delete
        List<String[]> entries = getAllEntriesSorted();
        String finalDescription = description;
        List<String[]> updatedEntries = entries.stream()
                .filter(entry -> !entry[0].trim().equalsIgnoreCase(finalDescription))
                .collect(Collectors.toList());

        // If the list hasn't changed, return false (no entry was found to delete)
        if (entries.size() == updatedEntries.size()) {
            System.out.println("Entry with description '" + description + "' not found.");
            return false;
        }

        // Try writing the updated entries to the file
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(ENTRY_FILE))) {
            for (String[] entry : updatedEntries) {
                writer.write(String.join(":", entry));
                writer.newLine();
            }
            System.out.println("Entry deleted successfully.");
            return true;
        } catch (IOException e) {
            System.out.println("Error while deleting entry: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }



    // Check if description already exists
    public static boolean doesDescriptionExist(String description) {
        try (BufferedReader reader = new BufferedReader(new FileReader(ENTRY_FILE))) { // open file for reading
            String line;
            while ((line = reader.readLine()) != null) { // read line by line
                String[] entry = line.split(":"); // sort with delim and check existing descriptions
                if (entry[0].equals(description)) {
                    return true; // description found
                }
            }
        } catch (FileNotFoundException e) {
            return false;
        } catch (IOException e) {
            e.printStackTrace();
        }
        return false; // if not found, returns false
    }

    // Return all entries sorted alphabetically by description
    public static List<String[]> getAllEntriesSorted() {  // public to be accessed by other classes, static so part of data handler
        List<String[]> entries = new ArrayList<>(); // create an array list of strings
        try (BufferedReader reader = new BufferedReader(new FileReader(ENTRY_FILE))) { // we read from the entry file
            String line;
            while ((line = reader.readLine()) != null) { // reads one line at a time will return a string or null when it gets to end of file
                String[] entry = line.split(":"); // we want to split it with delimiter as 0 is description, 1 is username, 2 is password
                if (entry.length == 3) { // this makes sure it checks entries that are three long so valid entries.
                    entries.add(entry); // valid entry is then stored
                }
            }
        } catch (IOException e) { // if an error occurs while reading it will catch it
            e.printStackTrace(); // this will log the details of the error that occurred
        }
        entries.sort(Comparator.comparing(e -> e[0].toLowerCase())); // this sorts the entries and compares them by the 0 which is description
        // we make sure it's lowercase so it does not compare capital and lowercase letters, then sorts in ascending order
        return entries;
    }

    // Modify the search method to allow searching by description, username, and password
    public static List<String[]> searchEntries(String description, String username, String password) {
        List<String[]> result = new ArrayList<>();
        // Create a regex for each field if provided
        String regexDescription = description.isEmpty() ? ".*" : "(?i).*" + description + ".*";
        String regexUsername = username.isEmpty() ? ".*" : "(?i).*" + username + ".*";
        String regexPassword = password.isEmpty() ? ".*" : "(?i).*" + password + ".*";

        try (BufferedReader reader = new BufferedReader(new FileReader(ENTRY_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] entry = line.split(":"); // Splitting the entry into description, username, and password
                if (entry.length == 3) {
                    // Check if the description, username, or password matches the respective regex
                    if (entry[0].matches(regexDescription) && entry[1].matches(regexUsername) && entry[2].matches(regexPassword)) {
                        result.add(entry); // If there's a match, add to the result
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace(); // Handle any I/O errors
        }
        return result; // Return the list of matching entries
    }
}
