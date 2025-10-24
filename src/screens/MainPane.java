package screens;

import model.Project;

import java.awt.*;
import javax.swing.*;

public class MainPane extends JPanel {  
    private CardLayout cardLayout;
    private NoProjectPage noProjectPage;
    private ProjectPage projectPage;
    
    public MainPane() {
        super();
        initializeComponents();
        this.showNoProject();
    }
    
    private void initializeComponents() {
        cardLayout = new CardLayout();
        this.setLayout(cardLayout);
        
        // Create the two pages
        noProjectPage = new NoProjectPage();
        projectPage = new ProjectPage();
        
        // Add pages to card layout
        this.add(noProjectPage, "no_project");
        this.add(projectPage, "project");
    }

    public void showNoProject() {
        cardLayout.show(this, "no_project");
    }

    public void showProject(Project project) {
        projectPage.setProject(project);
        cardLayout.show(this, "project");
    }
}
