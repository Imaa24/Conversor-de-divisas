package src.com.conversor;

import javax.swing.SwingUtilities;
import src.com.conversor.vista.VentanaPrincipal;

public class Main {
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            VentanaPrincipal ventana = new VentanaPrincipal();
            ventana.setVisible(true);
        });
    }
}