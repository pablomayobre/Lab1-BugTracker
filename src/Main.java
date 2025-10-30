import com.formdev.flatlaf.themes.FlatMacDarkLaf;

import ui.MainWindow;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            FlatMacDarkLaf.setup();

            MainWindow ventana = new MainWindow();
            ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            ventana.setSize(1000, 800);
            ventana.setLocationRelativeTo(null);
            ventana.setTitle("Bug Tracker - Pablo Mayobre");
            ventana.setVisible(true);
        });
    }
}