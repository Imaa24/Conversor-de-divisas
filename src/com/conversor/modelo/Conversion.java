package src.com.conversor.modelo;

import java.text.DecimalFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Conversion {
    
    private double montoOrigen;
    private String monedaOrigen;
    private double montoDestino;
    private String monedaDestino;
    private LocalDateTime fecha;
    
    public Conversion(double montoOrigen, String monedaOrigen, double montoDestino, String monedaDestino) {
        this.montoOrigen = montoOrigen;
        this.monedaOrigen = monedaOrigen;
        this.montoDestino = montoDestino;
        this.monedaDestino = monedaDestino;
        this.fecha = LocalDateTime.now();
    }
    
    public double getMontoOrigen() {
        return montoOrigen;
    }
    
    public String getMonedaOrigen() {
        return monedaOrigen;
    }
    
    public double getMontoDestino() {
        return montoDestino;
    }
    
    public String getMonedaDestino() {
        return monedaDestino;
    }
    
    public LocalDateTime getFecha() {
        return fecha;
    }
    
    public double getTasaCambio() {
        return montoDestino / montoOrigen;
    }
    
    @Override
    public String toString() {
        DecimalFormat formato = new DecimalFormat("#,##0.00");
        DateTimeFormatter formatoFecha = DateTimeFormatter.ofPattern("dd/MM HH:mm");
        
        return fecha.format(formatoFecha) + " - " + 
               formato.format(montoOrigen) + " " + monedaOrigen + 
               " = " + formato.format(montoDestino) + " " + monedaDestino + "\n";
    }
}