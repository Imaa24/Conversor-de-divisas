package src.com.conversor.vista;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.text.DecimalFormat;
import java.util.ArrayList;
import src.com.conversor.modelo.Moneda;
import src.com.conversor.modelo.Conversion;
import src.com.conversor.servicio.ApiService;

public class VentanaPrincipal extends JFrame {
    
    private JComboBox<Moneda> comboOrigen;
    private JComboBox<Moneda> comboDestino;
    private JTextField txtMonto;
    private JLabel lblResultado;
    private JLabel lblTasa;
    private JTextArea txtHistorial;
    private ArrayList<Conversion> historial;
    private src.com.conversor.servicio.ApiService apiService;
    
    public VentanaPrincipal() {
        historial = new ArrayList<>();
        apiService = new ApiService();
        
        configurarVentana();
        crearComponentes();
    }
    
    private void configurarVentana() {
        setTitle("Conversor de Monedas");
        setSize(800, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(15, 15));
        getContentPane().setBackground(new Color(245, 245, 245));
    }
    
    private void crearComponentes() {
        JPanel panelPrincipal = new JPanel();
        panelPrincipal.setLayout(new GridLayout(1, 2, 15, 15));
        panelPrincipal.setBackground(new Color(245, 245, 245));
        panelPrincipal.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        panelPrincipal.add(crearPanelConversor());
        panelPrincipal.add(crearPanelHistorial());
        
        add(crearTitulo(), BorderLayout.NORTH);
        add(panelPrincipal, BorderLayout.CENTER);
    }
    
    private JPanel crearTitulo() {
        JPanel panel = new JPanel();
        panel.setBackground(new Color(245, 245, 245));
        panel.setBorder(new EmptyBorder(20, 20, 10, 20));
        
        JLabel titulo = new JLabel("CONVERSOR DE MONEDAS");
        titulo.setFont(new Font("Arial", Font.BOLD, 28));
        titulo.setForeground(new Color(50, 50, 150));
        
        panel.add(titulo);
        return panel;
    }
    
    private JPanel crearPanelConversor() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(220, 220, 220)),
            new EmptyBorder(20, 20, 20, 20)
        ));
        
        JLabel titulo = new JLabel("Convertir");
        titulo.setFont(new Font("Arial", Font.BOLD, 16));
        titulo.setAlignmentX(LEFT_ALIGNMENT);
        panel.add(titulo);
        panel.add(Box.createVerticalStrut(20));

        panel.add(crearEtiqueta("Moneda de origen:"));
        comboOrigen = new JComboBox<>(Moneda.obtenerMonedasDisponibles());
        configurarCombo(comboOrigen);
        panel.add(comboOrigen);
        panel.add(Box.createVerticalStrut(15));

        panel.add(crearEtiqueta("Monto:"));
        txtMonto = new JTextField();
        txtMonto.setMaximumSize(new Dimension(Integer.MAX_VALUE, 35));
        txtMonto.setAlignmentX(LEFT_ALIGNMENT);
        txtMonto.setFont(new Font("Arial", Font.PLAIN, 14));
        panel.add(txtMonto);
        panel.add(Box.createVerticalStrut(15));

        JButton btnInvertir = new JButton("Invertir monedas");
        btnInvertir.setAlignmentX(LEFT_ALIGNMENT);
        btnInvertir.setBackground(new Color(230, 230, 230));
        btnInvertir.setFocusPainted(false);
        btnInvertir.addActionListener(e -> invertirMonedas());
        panel.add(btnInvertir);
        panel.add(Box.createVerticalStrut(15));

        panel.add(crearEtiqueta("Moneda de destino:"));
        comboDestino = new JComboBox<>(Moneda.obtenerMonedasDisponibles());
        comboDestino.setSelectedIndex(1);
        configurarCombo(comboDestino);
        panel.add(comboDestino);
        panel.add(Box.createVerticalStrut(20));

        JButton btnConvertir = new JButton("CONVERTIR");
        btnConvertir.setAlignmentX(LEFT_ALIGNMENT);
        btnConvertir.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        btnConvertir.setBackground(new Color(70, 130, 180));
        btnConvertir.setForeground(Color.WHITE);
        btnConvertir.setFont(new Font("Arial", Font.BOLD, 14));
        btnConvertir.setFocusPainted(false);
        btnConvertir.addActionListener(e -> convertir());
        panel.add(btnConvertir);
        panel.add(Box.createVerticalStrut(20));

        panel.add(crearPanelResultado());
        
        return panel;
    }
    
    private JPanel crearPanelResultado() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(new Color(240, 248, 255));
        panel.setBorder(new EmptyBorder(15, 15, 15, 15));
        panel.setAlignmentX(LEFT_ALIGNMENT);
        
        lblResultado = new JLabel("Resultado: --");
        lblResultado.setFont(new Font("Arial", Font.BOLD, 18));
        lblResultado.setForeground(new Color(0, 128, 0));
        lblResultado.setAlignmentX(LEFT_ALIGNMENT);
        
        lblTasa = new JLabel("Tasa: --");
        lblTasa.setFont(new Font("Arial", Font.PLAIN, 12));
        lblTasa.setForeground(Color.GRAY);
        lblTasa.setAlignmentX(LEFT_ALIGNMENT);
        
        panel.add(lblResultado);
        panel.add(Box.createVerticalStrut(5));
        panel.add(lblTasa);
        
        return panel;
    }
    
    private JPanel crearPanelHistorial() {
        JPanel panel = new JPanel(new BorderLayout(0, 10));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(220, 220, 220)),
            new EmptyBorder(20, 20, 20, 20)
        ));
        
        JPanel panelTitulo = new JPanel(new BorderLayout());
        panelTitulo.setBackground(Color.WHITE);
        
        JLabel titulo = new JLabel("Historial");
        titulo.setFont(new Font("Arial", Font.BOLD, 16));
        
        JButton btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setBackground(new Color(230, 230, 230));
        btnLimpiar.setFocusPainted(false);
        btnLimpiar.addActionListener(e -> limpiarHistorial());
        
        panelTitulo.add(titulo, BorderLayout.WEST);
        panelTitulo.add(btnLimpiar, BorderLayout.EAST);
        
        txtHistorial = new JTextArea();
        txtHistorial.setEditable(false);
        txtHistorial.setFont(new Font("Monospaced", Font.PLAIN, 12));
        txtHistorial.setBackground(new Color(250, 250, 250));
        txtHistorial.setBorder(new EmptyBorder(10, 10, 10, 10));
        
        JScrollPane scroll = new JScrollPane(txtHistorial);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(220, 220, 220)));
        
        panel.add(panelTitulo, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JLabel crearEtiqueta(String texto) {
        JLabel label = new JLabel(texto);
        label.setAlignmentX(LEFT_ALIGNMENT);
        return label;
    }
    
    private void configurarCombo(JComboBox<Moneda> combo) {
        combo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 35));
        combo.setAlignmentX(LEFT_ALIGNMENT);
    }
    
    private void invertirMonedas() {
        int temp = comboOrigen.getSelectedIndex();
        comboOrigen.setSelectedIndex(comboDestino.getSelectedIndex());
        comboDestino.setSelectedIndex(temp);
    }
    
    private void convertir() {
        try {
            String montoStr = txtMonto.getText().trim();
            
            if (montoStr.isEmpty()) {
                mostrarError("Ingresa un monto");
                return;
            }
            
            double monto = Double.parseDouble(montoStr);
            
            if (monto <= 0) {
                mostrarError("El monto debe ser mayor a 0");
                return;
            }
            
            Moneda origen = (Moneda) comboOrigen.getSelectedItem();
            Moneda destino = (Moneda) comboDestino.getSelectedItem();
            
            if (origen.getCodigo().equals(destino.getCodigo())) {
                mostrarError("Selecciona monedas diferentes");
                return;
            }

            double resultado = apiService.convertirMoneda(
                origen.getCodigo(), 
                destino.getCodigo(), 
                monto
            );
            
            mostrarResultado(monto, origen.getCodigo(), resultado, destino.getCodigo());
            
        } catch (NumberFormatException e) {
            mostrarError("Monto inválido");
        } catch (Exception e) {
            mostrarError("Error al conectar con la API: " + e.getMessage());
        }
    }
    
    private void mostrarResultado(double monto, String origen, double resultado, String destino) {
        DecimalFormat formato = new DecimalFormat("#,##0.00");
        
        lblResultado.setText(formato.format(resultado) + " " + destino);
        
        double tasa = resultado / monto;
        lblTasa.setText("1 " + origen + " = " + formato.format(tasa) + " " + destino);

        Conversion conversion = new Conversion(monto, origen, resultado, destino);
        historial.add(0, conversion);
        actualizarHistorial();
    }
    
    private void actualizarHistorial() {
        StringBuilder texto = new StringBuilder();
        int limite = Math.min(historial.size(), 15);
        
        for (int i = 0; i < limite; i++) {
            texto.append(historial.get(i).toString());
        }
        
        txtHistorial.setText(texto.toString());
    }
    
    private void limpiarHistorial() {
        historial.clear();
        txtHistorial.setText("");
    }
    
    private void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
    }
}