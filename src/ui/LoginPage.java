package ui;

import com.formdev.flatlaf.ui.FlatRoundBorder;

import javax.swing.*;
import java.awt.*;

public class LoginPage extends JPanel {
    private final MainWindow mainWindow;

    public LoginPage(MainWindow mainWindow) {
        super();
        this.mainWindow = mainWindow;
        this.initializeComponents();
    }

    private void initializeComponents() {
        LoginForm loginForm = new LoginForm(this.mainWindow);

        Box verticalPanel = Box.createHorizontalBox();
        verticalPanel.setSize(new Dimension(800, 600));
        verticalPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        verticalPanel.setBorder(new FlatRoundBorder());
        verticalPanel.add(Box.createRigidArea(new Dimension(20, 0)));
        verticalPanel.add(loginForm);
        verticalPanel.add(Box.createRigidArea(new Dimension(20, 0)));

        JPanel horizontalPanel = new JPanel();
        horizontalPanel.setLayout(new BoxLayout(horizontalPanel, BoxLayout.Y_AXIS));
        horizontalPanel.add(Box.createVerticalGlue());
        horizontalPanel.add(verticalPanel);
        horizontalPanel.add(Box.createVerticalGlue());

        this.setLayout(new BorderLayout());
        this.add(horizontalPanel, BorderLayout.CENTER);
    }
}
