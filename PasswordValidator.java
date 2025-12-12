package passwordmanager.logic;

import java.util.regex.*; // regex for password validation

// This class checks our passwords and makes sure they have all the requirements
public class PasswordValidator {
    public static boolean isValidPassword(String password) {
        String regex = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d).{9,}$"; 
        // ^ is start of string, (?=.*[a-z]) ensures at least 1 lowercase letter, (?=.*[A-Z]) checks for at least 1 uppercase letter,
        // (?=.*\\d) ensures at least 1 digit, and .{9,}$ checks for a minimum of 9 characters ending the string.
        return Pattern.compile(regex).matcher(password).matches(); 
        // Creates a Pattern object, checks the string with that pattern, and returns true if there is a match
    }
}