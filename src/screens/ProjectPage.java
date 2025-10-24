package screens;

import model.Project;

import java.awt.*;
import javax.swing.*;

public class ProjectPage extends JPanel {
    private Project currentProject;
    private JLabel projectNameLabel;
    private JLabel projectDescriptionLabel;
    private JTabbedPane tabbedPane;
    private JPanel issuesTab;
    private JPanel membersTab;
    
    public ProjectPage() {
        super();
        initializeComponents();
    }
    
    public ProjectPage(Project project) {
        super();
        initializeComponents();
        setProject(project);
    }
    
    private void initializeComponents() {
        this.setLayout(new BorderLayout());
        
        // Create project info section
        JPanel projectInfoSection = new JPanel(new BorderLayout(0, 2));
        projectNameLabel = new JLabel("Project Name");
        projectDescriptionLabel = new JLabel("Project Description");
        projectInfoSection.add(projectNameLabel, BorderLayout.NORTH);
        projectInfoSection.add(projectDescriptionLabel, BorderLayout.SOUTH);
        
        // Create tabbed pane
        tabbedPane = new JTabbedPane();
        
        // Create Issues tab content
        issuesTab = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 5));
        
        // Create Members tab content
        membersTab = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 5));
        
        // Add tabs to tabbed pane
        tabbedPane.addTab("Issues", issuesTab);
        tabbedPane.addTab("Members", membersTab);
        
        // Create main content panel
        this.add(projectInfoSection, BorderLayout.NORTH);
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
    
    public Project getCurrentProject() {
        return currentProject;
    }
}
