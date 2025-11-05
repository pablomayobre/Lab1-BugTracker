package ui;

import model.User;
import service.ServiceException;
import service.UserService;

import javax.swing.*;

public class AddUserDialog extends BaseUserDialog {
    private final UserService userService;

    public AddUserDialog(java.awt.Frame parent, UsersPage parentUsersPage, UserService userService) {
        super(parent, "Add New User", parentUsersPage);
        this.userService = userService;
        this.initializeComponents();
    }

    @Override
    protected UserForm createUserForm() {
        return new UserForm(this);
    }

    @Override
    public void saveUser(String username, String email, String password, String firstName, String lastName, boolean isAdmin) {
        // Validation is already done in the form before calling this method
        try {
            // Create new user
            User newUser = new User(username, email, password, firstName, lastName, isAdmin, true);

            User savedUser = userService.add(newUser);

            // Refresh the users table
            if (parentUsersPage != null) {
                parentUsersPage.refreshUsersTable();
            }

            JOptionPane.showMessageDialog(this, "User '" + savedUser.getUsername() + "' has been created successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
            this.dispose();

        } catch (ServiceException ex) {
            JOptionPane.showMessageDialog(this, "Error creating user: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
