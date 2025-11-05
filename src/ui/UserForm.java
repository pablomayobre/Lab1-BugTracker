package ui;

import model.User;

import javax.swing.*;
import java.awt.*;

public class UserForm extends Box {
    private JTextField usernameField;
    private JTextField emailField;
    private JPasswordField passwordField;
    private JTextField firstNameField;
    private JTextField lastNameField;
    private JCheckBox adminCheckBox;
    private JLabel adminWarningLabel;
    private JButton saveButton;
    private JButton cancelButton;

    private final BaseUserDialog parentDialog;
    private final User userToEdit;

    public UserForm(BaseUserDialog parentDialog) {
        super(BoxLayout.PAGE_AXIS);
        this.parentDialog = parentDialog;
        this.userToEdit = null;
        initializeComponents();
        setupEventListeners();
    }

    public UserForm(BaseUserDialog parentDialog, User userToEdit) {
        super(BoxLayout.PAGE_AXIS);
        this.parentDialog = parentDialog;
        this.userToEdit = userToEdit;
        initializeComponents();
        setupEventListeners();
    }

    private void initializeComponents() {
        int maxWidth = 300;
        Dimension fieldDimension = new Dimension(maxWidth, 40);

        // Create labels and fields
        JLabel usernameLabel = new JLabel("Username");
        usernameField = new JTextField();
        JLabel emailLabel = new JLabel("Email");
        emailField = new JTextField();
        JLabel passwordLabel = new JLabel(userToEdit != null ? "Password (leave blank to keep current)" : "Password");
        passwordField = new JPasswordField();
        JLabel firstNameLabel = new JLabel("First Name");
        firstNameField = new JTextField();
        JLabel lastNameLabel = new JLabel("Last Name");
        lastNameField = new JTextField();

        // Admin checkbox
        adminCheckBox = new JCheckBox("Make this user an administrator");
        adminCheckBox.setForeground(Color.RED);

        // Admin warning label
        adminWarningLabel = new JLabel("<html><font color='red'><b>Warning:</b> Administrators have full access to all projects and can manage other users.</font></html>");
        adminWarningLabel.setVisible(false);
        adminWarningLabel.setMaximumSize(new Dimension(maxWidth, 40));

        // Buttons
        saveButton = new JButton("Save");
        cancelButton = new JButton("Cancel");

        // Create button container with GridLayout for equal expansion
        JPanel buttonContainer = new JPanel(new GridLayout(1, 2, 16, 0));
        buttonContainer.setAlignmentX(Component.LEFT_ALIGNMENT);
        buttonContainer.add(saveButton);
        buttonContainer.add(cancelButton);
        buttonContainer.setMaximumSize(new Dimension(maxWidth, 40));

        // Set alignment
        usernameLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        usernameField.setAlignmentX(Component.LEFT_ALIGNMENT);
        emailLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        emailField.setAlignmentX(Component.LEFT_ALIGNMENT);
        passwordLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        passwordField.setAlignmentX(Component.LEFT_ALIGNMENT);
        firstNameLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        firstNameField.setAlignmentX(Component.LEFT_ALIGNMENT);
        lastNameLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        lastNameField.setAlignmentX(Component.LEFT_ALIGNMENT);
        adminCheckBox.setAlignmentX(Component.LEFT_ALIGNMENT);
        adminWarningLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Set sizes
        usernameField.setMaximumSize(fieldDimension);
        emailField.setMaximumSize(fieldDimension);
        passwordField.setMaximumSize(fieldDimension);
        firstNameField.setMaximumSize(fieldDimension);
        lastNameField.setMaximumSize(fieldDimension);

        // Populate fields if in edit mode
        if (userToEdit != null) {
            System.out.println("User to edit: " + userToEdit.getUsername());
            usernameField.setText(userToEdit.getUsername());
            emailField.setText(userToEdit.getEmail());
            firstNameField.setText(userToEdit.getFirstName());
            lastNameField.setText(userToEdit.getLastName());
            adminCheckBox.setSelected(userToEdit.getIsAdmin());

            // Show admin warning if user is admin
            adminWarningLabel.setVisible(userToEdit.getIsAdmin());

            // Change button text for edit mode
            saveButton.setText("Update");
        }

        // Add components to this Box
        this.add(Box.createRigidArea(new Dimension(0, 20)));
        this.add(usernameLabel);
        this.add(usernameField);
        this.add(Box.createRigidArea(new Dimension(0, 16)));
        this.add(emailLabel);
        this.add(emailField);
        this.add(Box.createRigidArea(new Dimension(0, 16)));
        this.add(passwordLabel);
        this.add(passwordField);
        this.add(Box.createRigidArea(new Dimension(0, 16)));
        this.add(firstNameLabel);
        this.add(firstNameField);
        this.add(Box.createRigidArea(new Dimension(0, 16)));
        this.add(lastNameLabel);
        this.add(lastNameField);
        this.add(Box.createRigidArea(new Dimension(0, 16)));
        this.add(adminCheckBox);
        this.add(adminWarningLabel);
        this.add(Box.createRigidArea(new Dimension(0, 20)));
        this.add(buttonContainer);
        this.add(Box.createRigidArea(new Dimension(0, 20)));

        this.setAlignmentX(Component.CENTER_ALIGNMENT);
    }

    private void setupEventListeners() {
        // Admin checkbox listener
        adminCheckBox.addActionListener(e -> adminWarningLabel.setVisible(adminCheckBox.isSelected()));

        // Save button listener
        saveButton.addActionListener(e -> saveUser());

        // Cancel button listener
        cancelButton.addActionListener(e -> {
            if (parentDialog != null) {
                parentDialog.dispose();
            }
        });
    }

    /**
     * Validates and saves the user by delegating to parent dialog's saveUser method
     */
    public void saveUser() {
        // Get form values
        String username = usernameField.getText().trim();
        String email = emailField.getText().trim();
        String password = new String(passwordField.getPassword());
        String firstName = firstNameField.getText().trim();
        String lastName = lastNameField.getText().trim();
        boolean isAdmin = adminCheckBox.isSelected();

        // Validation
        if (username.isEmpty()) {
            JOptionPane.showMessageDialog(parentDialog, "Username cannot be empty.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (email.isEmpty()) {
            JOptionPane.showMessageDialog(parentDialog, "Email cannot be empty.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Password validation - only required for new users
        if (userToEdit == null && password.isEmpty()) {
            JOptionPane.showMessageDialog(parentDialog, "Password cannot be empty.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (firstName.isEmpty()) {
            JOptionPane.showMessageDialog(parentDialog, "First name cannot be empty.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (lastName.isEmpty()) {
            JOptionPane.showMessageDialog(parentDialog, "Last name cannot be empty.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Basic email validation
        if (!email.contains("@") || !email.contains(".")) {
            JOptionPane.showMessageDialog(parentDialog, "Please enter a valid email address.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // If validation passes, delegate to dialog with validated values
        parentDialog.saveUser(username, email, password, firstName, lastName, isAdmin);
    }
}
