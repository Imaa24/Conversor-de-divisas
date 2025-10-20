package src.com.conversor.servicio;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import com.google.gson.Gson;
import src.com.conversor.modelo.RespuestaAPI;

public class ApiService {
    
    private static final String API_KEY = "103d9562464d1fad77b8428a";
    private static final String BASE_URL = "https://v6.exchangerate-api.com/v6/";
    private HttpClient client;
    private Gson gson;
    
    public ApiService() {
        this.client = HttpClient.newHttpClient();
        this.gson = new Gson();
    }
    
    public RespuestaAPI obtenerTasas(String codigoMoneda) throws Exception {
        String url = BASE_URL + API_KEY + "/latest/" + codigoMoneda;
        
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();
        
        HttpResponse<String> response = client.send(request, 
                HttpResponse.BodyHandlers.ofString());
        
        if (response.statusCode() != 200) {
            throw new Exception("Error en la solicitud: " + response.statusCode());
        }
        
        RespuestaAPI respuesta = gson.fromJson(response.body(), RespuestaAPI.class);
        
        if (!respuesta.getResult().equals("success")) {
            throw new Exception("Error en la respuesta de la API");
        }
        
        return respuesta;
    }
    
    public double convertirMoneda(String origen, String destino, double monto) throws Exception {
        RespuestaAPI respuesta = obtenerTasas(origen);
        
        Double tasaDestino = respuesta.getConversionRates().get(destino);
        
        if (tasaDestino == null) {
            throw new Exception("Moneda de destino no encontrada");
        }
        
        return monto * tasaDestino;
    }
}