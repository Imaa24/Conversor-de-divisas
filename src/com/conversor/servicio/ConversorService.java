package src.com.conversor.servicio;

import src.com.conversor.modelo.Conversion;
import src.com.conversor.modelo.RespuestaAPI;

public class ConversorService {
    
    private ApiService apiService;
    
    public ConversorService() {
        this.apiService = new ApiService();
    }
    
    public Conversion realizarConversion(String origen, String destino, double monto) throws Exception {
        if (monto <= 0) {
            throw new IllegalArgumentException("El monto debe ser mayor a 0");
        }

        if (origen.equals(destino)) {
            throw new IllegalArgumentException("Las monedas deben ser diferentes");
        }

        double resultado = apiService.convertirMoneda(origen, destino, monto);

        return new Conversion(monto, origen, resultado, destino);
    }
    
    public double obtenerTasaCambio(String origen, String destino) throws Exception {
        RespuestaAPI respuesta = apiService.obtenerTasas(origen);
        Double tasa = respuesta.getConversionRates().get(destino);
        
        if (tasa == null) {
            throw new Exception("Moneda no encontrada");
        }
        
        return tasa;
    }
    
    public String[] obtenerMonedasDisponibles() {
        return new String[] {
            "USD", "ARS", "BOB", "BRL", "CLP", "COP"
        };
    }
    
    public String obtenerNombreMoneda(String codigo) {
        switch (codigo) {
            case "USD":
                return "Dólar estadounidense";
            case "ARS":
                return "Peso argentino";
            case "BOB":
                return "Boliviano boliviano";
            case "BRL":
                return "Real brasileño";
            case "CLP":
                return "Peso chileno";
            case "COP":
                return "Peso colombiano";
            default:
                return codigo;
        }
    }
}