package ui;

import model.Project;
import model.User;
import service.ProjectService;
import service.ServiceException;
import service.UserService;
import store.AuthenticationStore;

import javax.swing.*;

import java.awt.*;
import java.util.List;

public class DashboardPage extends JPanel {
    private MainPane mainPane;
    private SidebarPane sidebar;
    private final MainWindow mainWindow;
    private final ProjectService projectService;
    private final UserService userService;

    private List<Project> projects;

    public DashboardPage(MainWindow mainWindow, UserService userService, ProjectService projectService) {
        super();
        this.mainWindow = mainWindow;
        this.userService = userService;
        this.projectService = projectService;
        this.initializeComponents();
    }

    private void initializeComponents() {
        this.mainPane = new MainPane(this, userService, projectService);
        this.sidebar = new SidebarPane(this);

        this.setLayout(new BorderLayout());
        this.add(this.sidebar, BorderLayout.WEST);
        this.add(this.mainPane, BorderLayout.CENTER);
    }

    public void showManageUsers() {
        this.mainPane.showManageUsers();
    }

    public void refreshProjects() {
        User currentUser = AuthenticationStore.getUser();
        if (currentUser != null) {
            try {
                this.projects = projectService.getUserProjects(currentUser);
            } catch (ServiceException e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error loading projects: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            this.projects = null;
        }
        this.sidebar.setProjects(this.projects);
    }
    
    public ProjectService getProjectService() {
        return projectService;
    }

    public void initializeUser() {
        this.refreshProjects();
        this.sidebar.refreshUser();
        this.mainPane.showNoProject();
    }

    public void selectProject(Project project) {
        this.mainPane.showProject(project);
    }

    public void logoutUser() {
        this.sidebar.refreshUser();
        this.mainPane.showNoProject();

        this.mainWindow.logoutUser();
    }
}
