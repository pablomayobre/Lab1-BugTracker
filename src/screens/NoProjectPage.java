package screens;

import java.awt.*;
import javax.swing.*;

public class NoProjectPage extends JPanel {
    
    public NoProjectPage() {
        super();
        initializeComponents();
    }
    
    private void initializeComponents() {
        this.setLayout(new BorderLayout());
        
        JPanel noProjectPanel = new JPanel(new GridBagLayout());
        JLabel noProjectLabel = new JLabel("No project selected");
        noProjectLabel.setHorizontalAlignment(JLabel.CENTER);
        
        noProjectPanel.add(noProjectLabel);
        this.add(noProjectPanel, BorderLayout.CENTER);
    }
}
