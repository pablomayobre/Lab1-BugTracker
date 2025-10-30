package ui;

import model.User;
import sql.UserDAOImpl;

import javax.swing.*;

import dao.DAOException;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class LoginForm extends Box {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;

    private MainWindow mainWindow;

    public LoginForm(MainWindow mainWindow) {
        super(BoxLayout.PAGE_AXIS);
        this.mainWindow = mainWindow;

        this.initializeComponents();
        this.setupEventListeners();
    }

    private void initializeComponents() {
        int maxWidth = 300;
        Dimension fieldDimension = new Dimension(maxWidth, 40);

        JLabel usernameLabel = new JLabel("Username or E-mail");
        usernameField = new JTextField();
        JLabel passwordLabel = new JLabel("Password");
        passwordField = new JPasswordField();
        loginButton = new JButton("Login");

        usernameLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        usernameField.setAlignmentX(Component.LEFT_ALIGNMENT);
        passwordLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        passwordField.setAlignmentX(Component.LEFT_ALIGNMENT);
        loginButton.setAlignmentX(Component.LEFT_ALIGNMENT);

        usernameField.setMaximumSize(fieldDimension);
        passwordField.setMaximumSize(fieldDimension);
        loginButton.setMaximumSize(new Dimension(maxWidth, 60));

        // Add components to this Box
        this.add(Box.createRigidArea(new Dimension(0, 24)));
        this.add(usernameLabel);
        this.add(usernameField);
        this.add(Box.createRigidArea(new Dimension(0, 16)));
        this.add(passwordLabel);
        this.add(passwordField);
        this.add(Box.createRigidArea(new Dimension(0, 16)));
        this.add(loginButton);
        this.add(Box.createRigidArea(new Dimension(0, 20)));

        this.setSize(new Dimension(800, 600));
        this.setAlignmentX(Component.CENTER_ALIGNMENT);
    }

    private void setupEventListeners() {
        // Add Enter key navigation and login functionality
        usernameField.addKeyListener(new KeyListener() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    passwordField.requestFocus();
                }
            }

            @Override
            public void keyReleased(KeyEvent e) {
            }

            @Override
            public void keyTyped(KeyEvent e) {
            }
        });

        passwordField.addKeyListener(new KeyListener() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    performLogin();
                }
            }

            @Override
            public void keyReleased(KeyEvent e) {
            }

            @Override
            public void keyTyped(KeyEvent e) {
            }
        });

        // Add login button action listener
        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                performLogin();
            }
        });
    }

    private void performLogin() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());

        // Validate input
        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(mainWindow, "Please enter both username/email and password", "Login Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            // Attempt login using UserDAOImpl
            UserDAOImpl userDAO = new UserDAOImpl();
            User authenticatedUser = userDAO.login(username, password);

            usernameField.setText("");
            passwordField.setText("");

            // Login successful - switch to authenticated view
            mainWindow.loginUser(authenticatedUser);

        } catch (DAOException e) {
            JOptionPane.showMessageDialog(mainWindow, e.getMessage(), "Login Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(mainWindow, "An unexpected error occurred: " + e.getMessage(), "Login Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
