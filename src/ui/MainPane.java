package ui;

import model.Project;
import service.ProjectService;
import service.UserService;

import javax.swing.*;
import java.awt.*;

public class MainPane extends JPanel {
    private CardLayout cardLayout;
    private ProjectPage projectPage;
    private final DashboardPage parentDashboardPage;
    private final UserService userService;
    private final ProjectService projectService;

    public MainPane(DashboardPage parentDashboardPage, UserService userService, ProjectService projectService) {
        super();
        this.parentDashboardPage = parentDashboardPage;
        this.userService = userService;
        this.projectService = projectService;
        initializeComponents();
        this.showNoProject();
    }

    private void initializeComponents() {
        cardLayout = new CardLayout();
        this.setLayout(cardLayout);
        this.setBorder(BorderFactory.createMatteBorder(0, 2, 0, 0, Color.DARK_GRAY));

        // Create the two pages
        NoProjectPage noProjectPage = new NoProjectPage();
        UsersPage usersPage = new UsersPage(userService);

        projectPage = new ProjectPage(this, parentDashboardPage, projectService);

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
