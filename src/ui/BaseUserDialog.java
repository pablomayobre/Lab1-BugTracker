package ui;

import javax.swing.*;
import java.awt.*;

public abstract class BaseUserDialog extends JDialog {
    protected UsersPage parentUsersPage;

    public BaseUserDialog(Frame parent, String title, UsersPage parentUsersPage) {
        super(parent, title, true);
        this.parentUsersPage = parentUsersPage;
        initializeComponents();
    }

    protected void initializeComponents() {
        this.setLayout(new BorderLayout());
        this.setSize(500, 500);
        this.setLocationRelativeTo(getParent());

        // Create the form component
        UserForm addUserForm = createUserForm();

        // Create container panel similar to LoginPage
        Box verticalPanel = Box.createHorizontalBox();
        verticalPanel.setSize(new Dimension(450, 400));
        verticalPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        verticalPanel.add(Box.createRigidArea(new Dimension(20, 0)));
        verticalPanel.add(addUserForm);
        verticalPanel.add(Box.createRigidArea(new Dimension(20, 0)));

        JPanel horizontalPanel = new JPanel();
        horizontalPanel.setLayout(new BoxLayout(horizontalPanel, BoxLayout.Y_AXIS));
        horizontalPanel.add(Box.createVerticalGlue());
        horizontalPanel.add(verticalPanel);
        horizontalPanel.add(Box.createVerticalGlue());

        this.add(horizontalPanel, BorderLayout.CENTER);
    }

    /**
     * Creates the user form. Subclasses implement this to provide the appropriate form.
     */
    protected abstract UserForm createUserForm();

    /**
     * Saves the user with the validated form values.
     * Subclasses implement this to provide their specific save logic.
     */
    public abstract void saveUser(String username, String email, String password, String firstName, String lastName, boolean isAdmin);
}
