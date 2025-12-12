package passwordmanager.ui;

import passwordmanager.logic.PasswordValidator;
import passwordmanager.data.DataHandler;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class PasswordManagerApp {
    public static void main(String[] args) {
        // Set the look and feel of the GUI to match the system's design
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Initialize and display the main GUI
        PasswordManagerGUI gui = new PasswordManagerGUI();
        gui.showMainWindow();
    }
}

class PasswordManagerGUI {
    public void showMainWindow() {
        // Create the main application window
        JFrame mainWindow = new JFrame("Password Manager");
        mainWindow.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        mainWindow.setSize(400, 300);
        mainWindow.setLocationRelativeTo(null); // Center the window on the screen
        mainWindow.setLayout(new BoxLayout(mainWindow.getContentPane(), BoxLayout.Y_AXIS)); // Set vertical layout

        // Create buttons for different actions
        JButton createAccountButton = new JButton("Create Account");
        JButton loginButton = new JButton("Login");
        JButton cancelButton = new JButton("Cancel");

        // Set colors for each button for differentiation
        createAccountButton.setBackground(new Color(30, 144, 255)); // Blue
        loginButton.setBackground(new Color(34, 139, 34)); // Green
        cancelButton.setBackground(new Color(220, 20, 60)); // Red

        // Create a panel to hold buttons and set its layout and background
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 20)); // Center aligned buttons with padding
        buttonPanel.setBackground(Color.LIGHT_GRAY);
        buttonPanel.add(createAccountButton); // Add "Create Account" button to the panel
        buttonPanel.add(loginButton); // Add "Login" button to the panel
        buttonPanel.add(cancelButton); // Add "Cancel" button to the panel

        // Add vertical spacing and the button panel to the main window
        mainWindow.add(Box.createVerticalGlue());
        mainWindow.add(buttonPanel);
        mainWindow.add(Box.createVerticalGlue());

        // Add button click actions
        createAccountButton.addActionListener(e -> new CreateAccountWindow().open()); // Open "Create Account" window
        loginButton.addActionListener(e -> new LoginWindow().open()); // Open "Login" window
        cancelButton.addActionListener(e -> mainWindow.dispose()); // Close the application

        // Make the main window visible
        mainWindow.setVisible(true);
    }
}

class CreateAccountWindow {
    public void open() {
        // Create the "Create Account" window
        JFrame createAccountWindow = new JFrame("Create Account");
        createAccountWindow.setSize(400, 250);
        createAccountWindow.setLocationRelativeTo(null); // Center the window on the screen

        // Create and configure the panel for account creation
        JPanel createAccountPanel = new JPanel(new GridBagLayout()); // Use GridBagLayout for flexible layout
        createAccountPanel.setBackground(Color.LIGHT_GRAY); // Set panel background color

        // Configure layout constraints for elements
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10); // Add padding around elements
        gbc.fill = GridBagConstraints.HORIZONTAL; // Ensure elements fill available space horizontally

        // Create labels and input fields for username and password
        JLabel usernameLabel = new JLabel("Username:");
        JTextField usernameInput = new JTextField(15); // Input field for username
        JLabel passwordLabel = new JLabel("Password:");
        JPasswordField passwordInput = new JPasswordField(15); // Input field for password (hidden input)
        JLabel feedbackLabel = new JLabel(""); // Label to display feedback messages
        JButton createAccountActionButton = new JButton("Create Account"); // Button to create account

        // Set color for the "Create Account" button
        createAccountActionButton.setBackground(new Color(0, 191, 255)); // Deep Sky Blue

        // Add functionality to the "Create Account" button
        createAccountActionButton.addActionListener(e -> {
            String username = usernameInput.getText(); // Read username input
            String password = new String(passwordInput.getPassword()); // Read password input

            // Check if the username already exists
            if (DataHandler.doesUsernameExist(username)) {
                feedbackLabel.setText("Username already exists. Please try a different username.");
            }
            // Validate the password strength
            else if (!PasswordValidator.isValidPassword(password)) {
                feedbackLabel.setText("Password must have 9+ characters, 1 uppercase, 1 lowercase, and 1 digit.");
            }
            // Save valid credentials and provide feedback
            else {
                DataHandler.saveCredentials(username, password);
                feedbackLabel.setText("Account successfully created!");
            }
        });

        // Add components to the panel using layout constraints
        gbc.gridx = 0;
        gbc.gridy = 0;
        createAccountPanel.add(usernameLabel, gbc); // Add username label
        gbc.gridx = 1;
        createAccountPanel.add(usernameInput, gbc); // Add username input field
        gbc.gridx = 0;
        gbc.gridy = 1;
        createAccountPanel.add(passwordLabel, gbc); // Add password label
        gbc.gridx = 1;
        createAccountPanel.add(passwordInput, gbc); // Add password input field
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2; // Span the button across 2 columns
        createAccountPanel.add(createAccountActionButton, gbc); // Add "Create Account" button
        gbc.gridy = 3;
        createAccountPanel.add(feedbackLabel, gbc); // Add feedback label

        // Add panel to the window and make it visible
        createAccountWindow.add(createAccountPanel);
        createAccountWindow.setVisible(true);
    }
}

class LoginWindow {
    public void open() {
        // Create the login window frame
        JFrame loginWindow = new JFrame("Login");
        loginWindow.setSize(300, 200); // Set size of the window
        loginWindow.setLocationRelativeTo(null); // Center the window on the screen

        // Create a panel for login form and set its layout
        JPanel loginPanel = new JPanel(new GridBagLayout());
        loginPanel.setBackground(Color.LIGHT_GRAY); // Set background color for the panel

        // Define layout constraints for components
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10); // Add padding around components
        gbc.fill = GridBagConstraints.HORIZONTAL; // Ensure components fill horizontally

        // Create the username label and input field
        JLabel usernameLabel = new JLabel("Username:"); // Label for username
        JTextField usernameInput = new JTextField(15); // Input field for username

        // Create the password label and input field
        JLabel passwordLabel = new JLabel("Password:"); // Label for password
        JPasswordField passwordInput = new JPasswordField(15); // Input field for password (hidden input)

        // Create a label to display feedback messages
        JLabel feedbackLabel = new JLabel("");
        JButton loginActionButton = new JButton("Login");
        // Create the login button and set its background color
        loginActionButton = new JButton("Login");
        loginActionButton.setBackground(new Color(50, 205, 50)); // Set green color for login button

        // Add functionality to the login button
        loginActionButton.addActionListener(e -> {
            String username = usernameInput.getText(); // Get the entered username
            String password = new String(passwordInput.getPassword()); // Get the entered password

            // Validate username and password using DataHandler
            if (DataHandler.validateCredentials(username, password)) {
                feedbackLabel.setText("Login successful!"); // Inform user about success
                loginWindow.dispose(); // Close the login window
                new PasswordManagerWindow().open(); // Open the Password Manager window
            } else {
                feedbackLabel.setText("Invalid username or password."); // Show error message
            }
        });

        // Add username label and input field to the panel
        gbc.gridx = 0; // Position in the first column
        gbc.gridy = 0; // Position in the first row
        loginPanel.add(usernameLabel, gbc); // Add username label
        gbc.gridx = 1; // Position in the second column
        loginPanel.add(usernameInput, gbc); // Add username input field

        // Add password label and input field to the panel
        gbc.gridx = 0; // Position in the first column
        gbc.gridy = 1; // Position in the second row
        loginPanel.add(passwordLabel, gbc); // Add password label
        gbc.gridx = 1; // Position in the second column
        loginPanel.add(passwordInput, gbc); // Add password input field

        // Add login button to the panel
        gbc.gridx = 0; // Position in the first column
        gbc.gridy = 2; // Position in the third row
        gbc.gridwidth = 2; // Span across two columns
        loginPanel.add(loginActionButton, gbc); // Add login button

        // Add feedback label to the panel
        gbc.gridy = 3; // Position in the fourth row
        loginPanel.add(feedbackLabel, gbc); // Add feedback label

        // Add login panel to the window and make it visible
        loginWindow.add(loginPanel); // Add the panel to the frame
        loginWindow.setVisible(true); // Display the frame
    }
}

class PasswordManagerWindow {
    public void open() {
        // Create the main window for the password manager
        JFrame passwordManagerWindow = new JFrame("Password Manager");
        passwordManagerWindow.setSize(500, 350); // Set window size
        passwordManagerWindow.setLocationRelativeTo(null); // Center the window on the screen

        // Create the main panel and set its layout and background color
        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(Color.LIGHT_GRAY);

        // Define layout constraints for components
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10); // Add padding around components
        gbc.fill = GridBagConstraints.HORIZONTAL; // Ensure components fill horizontally

        // Create labels and input fields
        JLabel descriptionLabel = new JLabel("Enter Description/Company:"); // Label for description field
        JTextField descriptionInput = new JTextField(20); // Input field for description
        JLabel usernameLabel = new JLabel("Enter User Name:"); // Label for username field
        JTextField usernameInput = new JTextField(20); // Input field for username
        JLabel passwordLabel = new JLabel("Enter Password:"); // Label for password field
        JPasswordField passwordInput = new JPasswordField(20); // Input field for password
        JLabel feedbackLabel = new JLabel(""); // Label for feedback messages

        // Create buttons for actions
        JButton updateButton = new JButton("Update"); // Button to add or update an entry
        JButton searchButton = new JButton("Search"); // Button for future search functionality
        JButton displayAllButton = new JButton("Display All"); // Button to display all entries

        // Set background colors for buttons
        updateButton.setBackground(new Color(255, 165, 0)); // Orange
        searchButton.setBackground(new Color(70, 130, 180)); // Steel Blue
        displayAllButton.setBackground(new Color(128, 0, 128)); // Purple

        // Add functionality to the "Update" button
        updateButton.addActionListener(e -> {
            String description = descriptionInput.getText(); // Get the entered description
            String username = usernameInput.getText(); // Get the entered username
            String password = new String(passwordInput.getPassword()); // Get the entered password

            // Check if all fields are filled
            if (description.isEmpty() || username.isEmpty() || password.isEmpty()) {
                feedbackLabel.setText("All fields are required."); // Display error message
                return;
            }

            // Check if description already exists
            if (DataHandler.doesDescriptionExist(description)) {
                feedbackLabel.setText("Description already exists. Please use a unique description."); // Show error message
            } else {
                DataHandler.saveEntry(description, username, password); // Save the new entry
                feedbackLabel.setText("Entry successfully updated!"); // Provide a success message
            }
        });

        // Add functionality to the "Display All" button
        displayAllButton.addActionListener(e -> {
            List<String[]> entries = DataHandler.getAllEntriesSorted(); // Retrieve and sort all entries
            JFrame displayWindow = new JFrame("Data Display"); // Create a new window for displaying entries
            displayWindow.setSize(600, 400); // Set size for the display window
            displayWindow.setLocationRelativeTo(null); // Center the display window on the screen
            displayWindow.getContentPane().setBackground(new Color(240, 248, 255)); // Set background color for the window

            // Define column names for the table
            String[] columnNames = {"Business", "Username", "Password"};
            // Prepare data for the table
            String[][] rowData = new String[entries.size()][3];
            for (int i = 0; i < entries.size(); i++) {
                rowData[i] = entries.get(i);
            }

            // Create a table to display the data
            JTable table = new JTable(rowData, columnNames);
            table.setBackground(new Color(245, 245, 220)); // Set background color for the table
            table.setGridColor(new Color(211, 211, 211)); // Set grid color for the table
            table.setShowGrid(true); // Ensure the table grid is shown

            // Add a scroll pane to contain the table
            JScrollPane scrollPane = new JScrollPane(table);
            scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS); // Always show vertical scrollbar
            scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED); // Show horizontal scrollbar as needed
            scrollPane.getViewport().setBackground(new Color(245, 245, 220)); // Set background color for the scrollable area

            // Create a panel to hold the scroll pane
            JPanel panel = new JPanel(new BorderLayout());
            panel.setBackground(new Color(224, 255, 255)); // Set panel background color
            panel.add(scrollPane, BorderLayout.CENTER); // Add the scroll pane to the panel

            // Add the panel to the display window and make it visible
            displayWindow.add(panel);
            displayWindow.setVisible(true);
        });

        // Add components to the main panel with layout constraints
        gbc.gridx = 0; // Set column position
        gbc.gridy = 0; // Set row position
        mainPanel.add(descriptionLabel, gbc); // Add description label
        gbc.gridx = 1; // Move to the next column
        mainPanel.add(descriptionInput, gbc); // Add description input field
        gbc.gridx = 0; // Move back to the first column
        gbc.gridy = 1; // Move to the second row
        mainPanel.add(usernameLabel, gbc); // Add username label
        gbc.gridx = 1; // Move to the next column
        mainPanel.add(usernameInput, gbc); // Add username input field
        gbc.gridx = 0; // Move back to the first column
        gbc.gridy = 2; // Move to the third row
        mainPanel.add(passwordLabel, gbc); // Add password label
        gbc.gridx = 1; // Move to the next column
        mainPanel.add(passwordInput, gbc); // Add password input field
        gbc.gridx = 0; // Move back to the first column
        gbc.gridy = 3; // Move to the fourth row
        gbc.gridwidth = 2; // Span two columns
        mainPanel.add(updateButton, gbc); // Add the "Update" button
        gbc.gridy = 4; // Move to the fifth row
        mainPanel.add(searchButton, gbc); // Add the "Search" button
        gbc.gridy = 5; // Move to the sixth row
        mainPanel.add(displayAllButton, gbc); // Add the "Display All" button
        gbc.gridy = 6; // Move to the seventh row
        mainPanel.add(feedbackLabel, gbc); // Add feedback label

        searchButton.addActionListener(e -> {
            JFrame searchWindow = new JFrame("Search Entries");
            searchWindow.setSize(500, 300);
            searchWindow.setLocationRelativeTo(null);
            searchWindow.setLayout(new GridBagLayout());
            searchWindow.getContentPane().setBackground(new Color(245, 255, 250));

            GridBagConstraints gbcSearch = new GridBagConstraints();
            gbcSearch.insets = new Insets(10, 10, 10, 10);
            gbcSearch.fill = GridBagConstraints.HORIZONTAL;

            JLabel descLabel = new JLabel("Description:");
            JTextField descField = new JTextField(15);
            JLabel userLabel = new JLabel("Username:");
            JTextField userField = new JTextField(15);
            JLabel passLabel = new JLabel("Password:");
            JTextField passField = new JTextField(15);

            JButton executeSearch = new JButton("Search");
            executeSearch.setBackground(new Color(100, 149, 237)); // Cornflower blue
            JButton doneButtonSearch = new JButton("Done");
            JLabel resultLabel = new JLabel("");

            // Layout fields
            gbcSearch.gridx = 0; gbcSearch.gridy = 0;
            searchWindow.add(descLabel, gbcSearch);
            gbcSearch.gridx = 1;
            searchWindow.add(descField, gbcSearch);

            gbcSearch.gridx = 0; gbcSearch.gridy = 1;
            searchWindow.add(userLabel, gbcSearch);
            gbcSearch.gridx = 1;
            searchWindow.add(userField, gbcSearch);

            gbcSearch.gridx = 0; gbcSearch.gridy = 2;
            searchWindow.add(passLabel, gbcSearch);
            gbcSearch.gridx = 1;
            searchWindow.add(passField, gbcSearch);

            gbcSearch.gridx = 0; gbcSearch.gridy = 3; gbcSearch.gridwidth = 2;
            searchWindow.add(executeSearch, gbcSearch);

            gbcSearch.gridy = 4;
            searchWindow.add(resultLabel, gbcSearch);

            gbcSearch.gridy = 5;
            searchWindow.add(doneButtonSearch, gbcSearch);

            // Done button closes search window
            doneButtonSearch.addActionListener(ev -> searchWindow.dispose());

            // Perform the search
            executeSearch.addActionListener(ev -> {
                String description = descField.getText();
                String username = userField.getText();
                String password = passField.getText();

                List<String[]> results = DataHandler.searchEntries(description, username, password);

                if (results.isEmpty()) {
                    resultLabel.setText("No matching entries found.");
                } else {
                    // Display results
                    JFrame resultsWindow = new JFrame("Search Results");
                    resultsWindow.setSize(650, 350);
                    resultsWindow.setLocationRelativeTo(null);
                    resultsWindow.setLayout(new BorderLayout());

                    String[] columns = {"Description", "Username", "Password"};
                    String[][] data = new String[results.size()][3];
                    for (int i = 0; i < results.size(); i++) {
                        data[i] = results.get(i);
                    }

                    DefaultTableModel model = new DefaultTableModel(data, columns);
                    JTable table = new JTable(model);

                    table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
                    JScrollPane scrollPane = new JScrollPane(table);

                    JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
                    JButton deleteButton = new JButton("Delete Selected Entry");
                    deleteButton.setBackground(new Color(220, 20, 60)); // Crimson
                    JButton doneButtonResults = new JButton("Done");

                    bottomPanel.add(deleteButton);
                    bottomPanel.add(doneButtonResults);

                    deleteButton.addActionListener(delEv -> {
                        int selectedRow = table.getSelectedRow();
                        if (selectedRow != -1) {
                            String descToDelete = table.getValueAt(selectedRow, 0).toString();
                            boolean deleted = DataHandler.deleteEntry(descToDelete);

                            if (deleted) {
                                JOptionPane.showMessageDialog(resultsWindow, "Entry deleted successfully.");
                                ((DefaultTableModel) table.getModel()).removeRow(selectedRow);
                            } else {
                                JOptionPane.showMessageDialog(resultsWindow, "Failed to delete entry.");
                            }
                        } else {
                            JOptionPane.showMessageDialog(resultsWindow, "Please select a row to delete.");
                        }
                    });

                    doneButtonResults.addActionListener(closeEv -> resultsWindow.dispose());

                    resultsWindow.add(scrollPane, BorderLayout.CENTER);
                    resultsWindow.add(bottomPanel, BorderLayout.SOUTH);
                    resultsWindow.setVisible(true);
                }
            });

            searchWindow.setVisible(true);
        });



        // Add the main panel to the window and make it visible
        passwordManagerWindow.add(mainPanel);
        passwordManagerWindow.setVisible(true);
    }
}