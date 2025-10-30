package ui;

import model.Project;
import model.User;
import store.AuthenticationStore;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class SidebarPane extends JPanel {
    private final DashboardPage dashboardPage;
    private JLabel userLabel;
    private JButton newProjectButton;
    private JButton manageUsersButton;
    private JList<Project> projectsList;

    public SidebarPane(DashboardPage dashboardPage) {
        super();
        this.dashboardPage = dashboardPage;
        this.initializeComponents();
    }

    private void initializeComponents() {
        this.setLayout(new BorderLayout());
        this.setBorder(BorderFactory.createEmptyBorder(0, 8, 0, 8));

        // Create top section with "Projects" label and "New Project" button
        JPanel topSection = new JPanel(new BorderLayout(8, 0));
        topSection.setBorder(BorderFactory.createEmptyBorder(8, 0, 8, 0));
        JLabel projectsLabel = new JLabel("Projects");
        this.newProjectButton = new JButton("+ New Project");
        this.newProjectButton.setVisible(false);

        // Add action listener to new project button
        this.newProjectButton.addActionListener(e -> showNewProjectDialog());

        topSection.add(projectsLabel, BorderLayout.WEST);
        topSection.add(this.newProjectButton, BorderLayout.EAST);

        // Create scroll pane for projects list
        projectsList = new JList<>();
        projectsList.setCellRenderer(new ProjectCellRenderer());

        // Add selection listener to handle project clicks
        this.projectsList.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                Project selectedProject = projectsList.getSelectedValue();
                if (selectedProject != null) {
                    dashboardPage.selectProject(selectedProject);
                }
            }
        });

        // Create bottom section (empty for now)
        JPanel bottomSection = new JPanel(new BorderLayout(0, 2));
        bottomSection.setBorder(BorderFactory.createEmptyBorder(8, 0, 8, 0));

        JPanel userInfoPanel = new JPanel(new BorderLayout(8, 0));

        this.userLabel = new JLabel("Guest");

        JButton logoutButton = new JButton("Logout");
        logoutButton.addActionListener(e -> dashboardPage.logoutUser());
        userInfoPanel.add(userLabel, BorderLayout.WEST);
        userInfoPanel.add(logoutButton, BorderLayout.EAST);

        manageUsersButton = new JButton("Manage Users");
        manageUsersButton.setVisible(false);
        manageUsersButton.addActionListener(e -> dashboardPage.showManageUsers());
        bottomSection.add(manageUsersButton, BorderLayout.NORTH);
        bottomSection.add(userInfoPanel, BorderLayout.SOUTH);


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

    public void refreshUser() {
        User user = AuthenticationStore.getInstance().getCurrentUser();
        if (user != null && user.getIsAdmin()) {
            this.newProjectButton.setVisible(true);
            this.manageUsersButton.setVisible(true);
        } else {
            this.newProjectButton.setVisible(false);
            this.manageUsersButton.setVisible(false);
        }
        this.userLabel.setText(user != null ? user.getUsername() : "Guest");
    }

    public void selectProject(Project project) {
        // Find project in list with same id and select it
        ListModel<Project> model = this.projectsList.getModel();
        for (int i = 0; i < model.getSize(); i++) {
            Project p = model.getElementAt(i);
            if (p.getId() == project.getId()) {
                this.projectsList.setSelectedIndex(i);
                this.projectsList.ensureIndexIsVisible(i);
                break;
            }
        }
    }

    private void showNewProjectDialog() {
        NewProjectDialog dialog = new NewProjectDialog(
                (Frame) SwingUtilities.getWindowAncestor(this),
                this.dashboardPage,
                this
        );
        dialog.setVisible(true);
    }
}
