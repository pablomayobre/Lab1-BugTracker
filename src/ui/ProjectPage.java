package ui;

import model.Project;
import service.ProjectService;
import service.ServiceException;

import javax.swing.*;

import java.awt.*;

public class ProjectPage extends JPanel {
    private Project currentProject;
    private JLabel projectNameLabel;
    private JLabel projectDescriptionLabel;
    private final MainPane parentMainPane;
    private final DashboardPage parentDashboardPage;
    private final ProjectService projectService;

    public ProjectPage(MainPane parentMainPane, DashboardPage parentDashboardPage, ProjectService projectService) {
        super();
        this.parentMainPane = parentMainPane;
        this.parentDashboardPage = parentDashboardPage;
        this.projectService = projectService;
        initializeComponents();
    }

    private void initializeComponents() {
        this.setLayout(new BorderLayout());

        // Create project info section
        JPanel projectInfoSection = new JPanel(new BorderLayout(0, 2));
        projectNameLabel = new JLabel("Project Name");
        projectNameLabel.setFont(projectNameLabel.getFont().deriveFont(Font.BOLD, 16f));
        projectDescriptionLabel = new JLabel("Project Description");
        projectDescriptionLabel.setFont(projectDescriptionLabel.getFont().deriveFont(Font.ITALIC));

        projectInfoSection.add(projectNameLabel, BorderLayout.NORTH);
        projectInfoSection.add(projectDescriptionLabel, BorderLayout.SOUTH);

        // Create buttons panel for EAST side
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 0));

        JPanel buttonsPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 5, 5));
        JButton editButton = new JButton("Edit");
        JButton deleteButton = new JButton("Delete");

        // Add action listeners
        editButton.addActionListener(e -> openEditDialog());
        deleteButton.addActionListener(e -> openDeleteConfirmation());

        buttonsPanel.add(editButton);
        buttonsPanel.add(deleteButton);

        headerPanel.add(projectInfoSection, BorderLayout.WEST);
        headerPanel.add(buttonsPanel, BorderLayout.EAST);

        // Create tabbed pane
        JTabbedPane tabbedPane = new JTabbedPane();

        // Create Issues tab content
        JPanel issuesTab = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 5));

        // Create Members tab content
        JPanel membersTab = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 5));

        // Add tabs to tabbed pane
        tabbedPane.addTab("Issues", issuesTab);
        tabbedPane.addTab("Members", membersTab);

        // Create main content panel
        this.add(headerPanel, BorderLayout.NORTH);
        this.add(tabbedPane, BorderLayout.CENTER);
    }

    public void setProject(Project project) {
        this.currentProject = project;
        if (project != null) {
            projectNameLabel.setText(project.getName());
            projectDescriptionLabel.setText(project.getDescription());
        } else {
            projectNameLabel.setText("Project Name");
            projectDescriptionLabel.setText("Project Description");
        }

        this.doLayout();
        update(this.getGraphics());
    }

    private void openEditDialog() {
        if (currentProject == null) {
            JOptionPane.showMessageDialog(this, "No project selected to edit.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Create edit dialog
        JDialog editDialog = new JDialog((Frame) SwingUtilities.getWindowAncestor(this), "Edit Project", true);
        editDialog.setLayout(new BorderLayout());
        editDialog.setSize(400, 200);
        editDialog.setLocationRelativeTo(this);

        // Create form panel
        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);

        // Project name field
        gbc.gridx = 0;
        gbc.gridy = 0;
        formPanel.add(new JLabel("Project Name:"), gbc);
        gbc.gridx = 1;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        JTextField nameField = new JTextField(currentProject.getName(), 20);
        formPanel.add(nameField, gbc);

        // Project description field
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        gbc.fill = GridBagConstraints.NONE;
        formPanel.add(new JLabel("Description:"), gbc);
        gbc.gridx = 1;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        JTextArea descriptionArea = new JTextArea(currentProject.getDescription(), 3, 20);
        descriptionArea.setLineWrap(true);
        descriptionArea.setWrapStyleWord(true);
        JScrollPane scrollPane = new JScrollPane(descriptionArea);
        formPanel.add(scrollPane, gbc);

        // Buttons panel
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton saveButton = new JButton("Save");
        JButton cancelButton = new JButton("Cancel");

        saveButton.addActionListener(e -> {
            String newName = nameField.getText().trim();
            String newDescription = descriptionArea.getText().trim();

            if (newName.isEmpty()) {
                JOptionPane.showMessageDialog(editDialog, "Project name cannot be empty.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            try {
                // Update project in database
                currentProject.setName(newName);
                currentProject.setDescription(newDescription);
                Project updatedProject = projectService.update(currentProject);

                // Update UI
                setProject(updatedProject);

                editDialog.dispose();
            } catch (ServiceException ex) {
                JOptionPane.showMessageDialog(editDialog, "Error updating project: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        cancelButton.addActionListener(e -> editDialog.dispose());

        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);

        editDialog.add(formPanel, BorderLayout.CENTER);
        editDialog.add(buttonPanel, BorderLayout.SOUTH);

        editDialog.setVisible(true);
    }

    private void openDeleteConfirmation() {
        if (currentProject == null) {
            JOptionPane.showMessageDialog(this, "No project selected to delete.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int result = JOptionPane.showConfirmDialog(
                this,
                "This action will permanently delete '" + currentProject.getName() + "' and all associated data (issues, members, etc.).\n" +
                        "This action cannot be undone.",
                "Do you want to delete '" + currentProject.getName() + "'?",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (result == JOptionPane.YES_OPTION) {
            try {
                // Delete project from database
                projectService.delete((int) currentProject.getId());

                // Refresh the sidebar to remove the deleted project
                if (parentDashboardPage != null) {
                    parentDashboardPage.refreshProjects();
                }

                // Navigate back to no project page
                if (parentMainPane != null) {
                    parentMainPane.showNoProject();
                }

            } catch (ServiceException ex) {
                JOptionPane.showMessageDialog(this, "Error deleting project: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
