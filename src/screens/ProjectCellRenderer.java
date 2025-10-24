package screens;

import java.awt.Component;
import model.Project;
import javax.swing.*;

public class ProjectCellRenderer extends DefaultListCellRenderer {
    
    @Override
    public Component getListCellRendererComponent(JList<?> list, Object value, int index, 
                                                  boolean isSelected, boolean cellHasFocus) {
        super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
        
        if (value instanceof Project) {
            Project project = (Project) value;
            setText(project.getName());
        }
        
        return this;
    }
}
