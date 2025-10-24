package screens;

import javax.swing.*;

import java.awt.BorderLayout;
import java.awt.CardLayout;

import model.User;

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
    this.dashboardPage.setUser(user);
    this.cards.show(this.contentPane, "dashboard");
  }

  public void logoutUser() {
    this.dashboardPage.setUser(null);
    this.cards.show(this.contentPane, "login");
  }
}
