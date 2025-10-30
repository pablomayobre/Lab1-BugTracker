package ui;

import model.Project;
import model.User;
import sql.ProjectDAOImpl;
import store.AuthenticationStore;

import javax.swing.*;

import dao.DAOException;

import java.awt.*;
import java.util.List;

public class DashboardPage extends JPanel {
    MainPane mainPane;
    SidebarPane sidebar;
    MainWindow mainWindow;

    List<Project> projects;

    public DashboardPage(MainWindow mainWindow) {
        super();
        this.mainWindow = mainWindow;
        this.initializeComponents();
    }

    private void initializeComponents() {
        this.mainPane = new MainPane(this);
        this.sidebar = new SidebarPane(this);

        this.setLayout(new BorderLayout());
        this.add(this.sidebar, BorderLayout.WEST);
        this.add(this.mainPane, BorderLayout.CENTER);
    }

    public void showManageUsers() {
        this.mainPane.showManageUsers();
    }

    public void refreshProjects() {
        ProjectDAOImpl projectDAO = new ProjectDAOImpl();
        User currentUser = AuthenticationStore.getInstance().getCurrentUser();
        if (currentUser != null) {
            try {
                this.projects = projectDAO.getUserProjects(currentUser);
            } catch (DAOException e) {
                e.printStackTrace();
            }
        } else {
            this.projects = null;
        }
        this.sidebar.setProjects(this.projects);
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
