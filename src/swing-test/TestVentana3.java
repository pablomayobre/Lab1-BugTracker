import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import com.formdev.flatlaf.themes.FlatMacDarkLaf;

import model.User;
import screens.MainWindow;

public class TestVentana3 {  
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            FlatMacDarkLaf.setup();

            MainWindow ventana = new MainWindow();
            ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            ventana.setSize(800, 600);            
            ventana.setLocationRelativeTo(null);
            ventana.setVisible(true);
        });
    }
}