import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class TestVentana {
    public static void main(String[] args) {
        // Crear ventana
        JFrame ventana = new JFrame("Mi Primera Ventana");
        ventana.setSize(400, 300);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        ventana.setLayout(new FlowLayout());
        
        JLabel label = new JLabel("Nombre: ");
        JTextField campoTexto = new JTextField(20);
        JButton boton = new JButton("Enviar");
        JLabel resultado = new JLabel("");

        boton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String nombre = campoTexto.getText();
                resultado.setText("Hola, " + nombre + "!");
            }
        });
        
        ventana.add(label);
        ventana.add(campoTexto);
        ventana.add(boton);
        ventana.add(resultado);
        
        // Hacer visible
        ventana.setLocationRelativeTo(null); // Centrar
        SwingUtilities.invokeLater(() -> {
            ventana.setVisible(true);
        });
    }
}
