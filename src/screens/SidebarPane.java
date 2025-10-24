package screens;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

import model.Project;
import model.User;

public class SidebarPane extends JPanel {
  private User user;
  private DashboardPage dashboardPage;
  private JLabel userLabel;
  private JButton newProjectButton;
  private JList<Project> projectsList;

  public SidebarPane(DashboardPage dashboardPage) {
    super();
    this.dashboardPage = dashboardPage;
    this.initializeComponents();
  }

  private void initializeComponents() {
    this.setLayout(new BorderLayout());
    
    // Create top section with "Projects" label and "New Project" button
    JPanel topSection = new JPanel(new FlowLayout(FlowLayout.LEFT, 16, 5));
    JLabel projectsLabel = new JLabel("Projects");
    this.newProjectButton = new JButton("+ New Project");
    this.newProjectButton.setVisible(false);
    
    // Add action listener to new project button
    this.newProjectButton.addActionListener(new ActionListener() {
      @Override
      public void actionPerformed(ActionEvent e) {
        showNewProjectDialog();
      }
    });

    topSection.add(projectsLabel);
    topSection.add(this.newProjectButton);
    
    // Create scroll pane for projects list
    projectsList = new JList<>();
    projectsList.setCellRenderer(new ProjectCellRenderer());
    
    // Add selection listener to handle project clicks
    this.projectsList.addListSelectionListener(new ListSelectionListener() {
      @Override
      public void valueChanged(ListSelectionEvent e) {
        if (!e.getValueIsAdjusting()) {
          Project selectedProject = projectsList.getSelectedValue();
          if (selectedProject != null) {
            dashboardPage.selectProject(selectedProject);
          }
        }
      }
    });
    
    // Create bottom section (empty for now)
    JPanel bottomSection = new JPanel(new BorderLayout());

    this.userLabel = new JLabel(user != null ? user.getUsername() : "Guest");

    JButton logoutButton = new JButton("Logout");
    logoutButton.addActionListener(new ActionListener() {
      @Override
      public void actionPerformed(ActionEvent e) {
        dashboardPage.logoutUser();
      }
    });
    bottomSection.add(userLabel, BorderLayout.WEST);
    bottomSection.add(logoutButton, BorderLayout.EAST);
    
    // Add components to left sidebar
    this.add(topSection, BorderLayout.NORTH);
    this.add(projectsList, BorderLayout.CENTER);
    this.add(bottomSection, BorderLayout.SOUTH);
  }

  public void setProjects(List<Project> projects) {
    DefaultListModel<Project> listModel = new DefaultListModel<>();

    if (projects != null) {
      for (Project project : projects) {
        listModel.addElement(project);
      }
    }
    this.projectsList.setModel(listModel);
  }

  public void setUser(User user) {
    this.user = user;
    if (user != null && user.getIsAdmin()) {
      this.newProjectButton.setVisible(true);
    } else {
      this.newProjectButton.setVisible(false);
    }
    this.userLabel.setText(user != null ? user.getUsername() : "Guest");
  }
  
  public User getUser() {
    return this.user;
  }

  public void selectProject(Project project) {
    this.projectsList.setSelectedValue(project, true);
  }

  public void addProject(Project project) {
    System.out.println("Adding project to sidebar: " + project.getName() + " (ID: " + project.getId() + ")");
    
    DefaultListModel<Project> listModel;
    
    // Check if the current model is a DefaultListModel, if not create one
    if (this.projectsList.getModel() instanceof DefaultListModel) {
      listModel = (DefaultListModel<Project>) this.projectsList.getModel();
      System.out.println("Using existing DefaultListModel with " + listModel.getSize() + " elements");
    } else {
      System.out.println("Creating new DefaultListModel");
      listModel = new DefaultListModel<>();
      this.projectsList.setModel(listModel);
    }
    
    listModel.addElement(project);
    System.out.println("Project added to model. New size: " + listModel.getSize());
  }
  
  private void showNewProjectDialog() {
    NewProjectDialog dialog = new NewProjectDialog(
      (Frame) SwingUtilities.getWindowAncestor(this), 
      this
    );
    dialog.setVisible(true);
  }
}
