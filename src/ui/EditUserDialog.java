package ui;

import model.User;
import service.ServiceException;
import service.UserService;

import javax.swing.*;

public class EditUserDialog extends BaseUserDialog {
    private final User userToEdit;
    private final UserService userService;

    public EditUserDialog(java.awt.Frame parent, UsersPage parentUsersPage, User userToEdit, UserService userService) {
        super(parent, "Edit User", parentUsersPage);
        System.out.println("EditUserDialog constructor called with userToEdit: " + userToEdit);
        this.userToEdit = userToEdit;
        this.userService = userService;
        this.initializeComponents();
    }

    @Override
    protected UserForm createUserForm() {
        System.out.println("createUserForm called with userToEdit: " + userToEdit);
        return new UserForm(this, userToEdit);
    }

    @Override
    public void saveUser(String username, String email, String password, String firstName, String lastName, boolean isAdmin) {
        // Validation is already done in the form before calling this method
        try {
            // Update existing user
            userToEdit.setUsername(username);
            userToEdit.setEmail(email);
            userToEdit.setFirstName(firstName);
            userToEdit.setLastName(lastName);
            userToEdit.setIsAdmin(isAdmin);

            // Only update password if a new one was provided
            if (!password.isEmpty()) {
                userToEdit.setPasswordHash(password);
            }

            User updatedUser = userService.update(userToEdit);

            // Refresh the users table
            if (parentUsersPage != null) {
                parentUsersPage.refreshUsersTable();
            }

            JOptionPane.showMessageDialog(this, "User '" + updatedUser.getUsername() + "' has been updated successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
            this.dispose();

        } catch (ServiceException ex) {
            JOptionPane.showMessageDialog(this, "Error updating user: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
