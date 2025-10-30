package ui;

import model.User;
import store.AuthenticationStore;

import javax.swing.*;
import java.awt.*;

public class MainWindow extends JFrame {
    JPanel contentPane;
    CardLayout cards;
    LoginPage loginPage;
    DashboardPage dashboardPage;

    public MainWindow() {
        super();

        this.loginPage = new LoginPage(this);
        this.dashboardPage = new DashboardPage(this);

        this.initializeComponents();
    }

    public void initializeComponents() {
        this.contentPane = new JPanel();
        this.cards = new CardLayout();

        this.contentPane.setLayout(this.cards);
        this.contentPane.add(this.loginPage, "login");
        this.contentPane.add(this.dashboardPage, "dashboard");

        this.setLayout(new BorderLayout());
        this.add(this.contentPane, BorderLayout.CENTER);
    }

    public void loginUser(User user) {
        AuthenticationStore.getInstance().setCurrentUser(user);
        this.dashboardPage.initializeUser();
        this.cards.show(this.contentPane, "dashboard");
    }

    public void logoutUser() {
        AuthenticationStore.getInstance().clearCurrentUser();
        this.cards.show(this.contentPane, "login");
    }
}
