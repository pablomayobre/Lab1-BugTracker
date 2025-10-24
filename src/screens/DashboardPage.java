package screens;

import java.awt.BorderLayout;
import java.util.List;

import javax.swing.JPanel;

import DAO.DAOException;
import model.Project;
import model.User;
import sql.ProjectDAOImpl;

public class DashboardPage extends JPanel {
  MainPane mainPane;
  SidebarPane sidebar;
  MainWindow mainWindow;

  User user;
  List<Project> projects;

  public DashboardPage(MainWindow mainWindow) {
    super();
    this.mainWindow = mainWindow;
    this.initializeComponents();
  }

  private void initializeComponents() {
    this.mainPane = new MainPane();
    this.sidebar = new SidebarPane(this);

    this.setLayout(new BorderLayout());
    this.add(this.sidebar, BorderLayout.WEST);
    this.add(this.mainPane, BorderLayout.CENTER);
  }

  public void refreshProjects() {
    ProjectDAOImpl projectDAO = new ProjectDAOImpl();
    if (user != null) {
      try {
        this.projects = projectDAO.getUserProjects(user);
      } catch (DAOException e) {
        e.printStackTrace();
      }
    } else {
      this.projects = null;
    }
    this.sidebar.setProjects(this.projects);
  }

  public void setUser(User user) {
    this.user = user;
  
    this.refreshProjects();

    this.sidebar.setUser(user);
    this.mainPane.showNoProject();
  }

  public void selectProject(Project project) {
    this.mainPane.showProject(project);
  }

  public void logoutUser() {
    this.sidebar.setUser(null);
    this.mainPane.showNoProject();

    this.mainWindow.logoutUser();
  }
}
