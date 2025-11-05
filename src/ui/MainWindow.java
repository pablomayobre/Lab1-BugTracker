package ui;

import store.AuthenticationStore;
import service.*;
import sql.*;

import javax.swing.*;
import java.awt.*;

public class MainWindow extends JFrame {
    private JPanel contentPane;
    private CardLayout cards;
    private final LoginPage loginPage;
    private final DashboardPage dashboardPage;

    public MainWindow() {
        super();

        UserService userService = new UserService(new UserDAOImpl());
        ProjectService projectService = new ProjectService(new ProjectDAOImpl());
        AuthenticationStore.initialize(userService);

        this.loginPage = new LoginPage(this);
        this.dashboardPage = new DashboardPage(this, userService, projectService);

        this.initializeComponents();
    }

    private void initializeComponents() {
        this.contentPane = new JPanel();
        this.cards = new CardLayout();

        this.contentPane.setLayout(this.cards);
        this.contentPane.add(this.loginPage, "login");
        this.contentPane.add(this.dashboardPage, "dashboard");

        this.setLayout(new BorderLayout());
        this.add(this.contentPane, BorderLayout.CENTER);
    }

    public void loginUser() {
        this.dashboardPage.initializeUser();
        this.cards.show(this.contentPane, "dashboard");
    }

    public void logoutUser() {
        AuthenticationStore.logout();
        this.cards.show(this.contentPane, "login");
    }
}
