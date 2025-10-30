package ui;

import model.User;
import sql.UserDAOImpl;

import javax.swing.*;

import dao.DAOException;
import dao.UserDAO;

public class AddUserDialog extends BaseUserDialog {

    public AddUserDialog(java.awt.Frame parent, UsersPage parentUsersPage) {
        super(parent, "Add New User", parentUsersPage);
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
            UserDAO userDAO = new UserDAOImpl();

            // Create new user
            User newUser = new User(username, email, password, firstName, lastName, isAdmin, true);

            User savedUser = userDAO.add(newUser);

            // Refresh the users table
            if (parentUsersPage != null) {
                parentUsersPage.refreshUsersTable();
            }

            JOptionPane.showMessageDialog(this, "User '" + savedUser.getUsername() + "' has been created successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
            this.dispose();

        } catch (DAOException ex) {
            JOptionPane.showMessageDialog(this, "Error creating user: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
