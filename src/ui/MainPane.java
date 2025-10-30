package ui;

import model.Project;

import javax.swing.*;
import java.awt.*;

public class MainPane extends JPanel {
    private CardLayout cardLayout;
    private NoProjectPage noProjectPage;
    private ProjectPage projectPage;
    private UsersPage usersPage;
    private DashboardPage parentDashboardPage;

    public MainPane() {
        super();
        initializeComponents();
        this.showNoProject();
    }

    public MainPane(DashboardPage parentDashboardPage) {
        super();
        this.parentDashboardPage = parentDashboardPage;
        initializeComponents();
        this.showNoProject();
    }

    private void initializeComponents() {
        cardLayout = new CardLayout();
        this.setLayout(cardLayout);
        this.setBorder(BorderFactory.createMatteBorder(0, 2, 0, 0, Color.DARK_GRAY));

        // Create the two pages
        noProjectPage = new NoProjectPage();
        projectPage = new ProjectPage(this, parentDashboardPage);
        usersPage = new UsersPage();

        // Add pages to card layout
        this.add(noProjectPage, "no_project");
        this.add(projectPage, "project");
        this.add(usersPage, "users");
    }

    public void showNoProject() {
        cardLayout.show(this, "no_project");
    }

    public void showProject(Project project) {
        projectPage.setProject(project);
        cardLayout.show(this, "project");
    }

    public void showManageUsers() {
        cardLayout.show(this, "users");
    }
}
