

````markdown
# Password Manager  

A simple Java-based password manager with a graphical user interface (GUI) to securely store, manage, and search for passwords. This project demonstrates skills in **Java GUI development, data handling, and basic cybersecurity principles**.  

## Features  

- **Account Management**: Create new accounts and login with username and password.  
- **Password Validation**: Enforces strong passwords (minimum 9 characters, at least 1 uppercase, 1 lowercase, and 1 digit).  
- **Password Storage**: Save entries with a description, username, and password.  
- **Search and Display**: Search for entries by description, username, or password. Display all entries in a sorted table.  
- **Entry Management**: Update, delete, and manage password entries easily.  
- **Sorting and Filtering**: Entries are alphabetically sorted by description for easy access.  

## Technologies Used  

- **Java** (Swing for GUI)  
- **File Handling** for data storage (`users.txt` and `entries.txt`)  
- **Regex** for password validation  

## Security Considerations  

- Passwords are validated for strength using regex.  
- In a **production environment**, passwords would be stored using **hashed and salted formats** to enhance security.  
- This project is intended as a **learning and demonstration tool** for Java programming, GUI development, and basic cybersecurity concepts.  

## Getting Started  

1. **Clone the repository**:  
   ```bash
   git clone https://github.com/<your-username>/password-manager.git
````

2. **Compile and run the application** using your Java IDE or terminal:

   ```bash
   javac -d bin src/passwordmanager/ui/*.java src/passwordmanager/data/*.java src/passwordmanager/logic/*.java
   java -cp bin passwordmanager.ui.PasswordManagerApp
   ```
3. **Files**:

   * `users.txt`: Stores usernames and passwords.
   * `entries.txt`: Stores password entries for different accounts.

## Future Improvements

* Implement **hashed and salted password storage** for enhanced security.
* Add **encryption** for storing entries in the file.
* Integrate with **databases** instead of text files.
* Expand search functionality to include **partial matches and multiple criteria**.

## Learnings & Skills Demonstrated

* Java GUI development (Swing, layout managers, event handling)
* Data manipulation and file handling
* Password validation using regex
* Sorting, searching, and filtering data
* Awareness of cybersecurity best practices
