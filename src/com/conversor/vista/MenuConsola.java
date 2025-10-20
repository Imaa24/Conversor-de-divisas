package src.com.conversor.vista;

import java.util.Scanner;
import src.com.conversor.modelo.Conversion;
import src.com.conversor.servicio.ConversorService;

public class MenuConsola {
    
    private Scanner scanner;
    private ConversorService conversorService;
    
    public MenuConsola() {
        this.scanner = new Scanner(System.in);
        this.conversorService = new ConversorService();
    }
    
    public void iniciar() {
        mostrarBienvenida();
        
        boolean continuar = true;
        
        while (continuar) {
            mostrarMenu();
            int opcion = leerOpcion();
            
            if (opcion == 7) {
                System.out.println("\nGracias por usar el Conversor de Monedas");
                System.out.println("Hasta pronto.");
                continuar = false;
            } else if (opcion >= 1 && opcion <= 6) {
                procesarConversion(opcion);
            } else {
                System.out.println("\n Opción inválida. Por favor elija una opción válida.\n");
            }
        }
        
        scanner.close();
    }
    
    private void mostrarBienvenida() {
        System.out.println("*******************************************");
        System.out.println("B   ienvenido al Conversor de Monedas ");
        System.out.println("*******************************************\n");
    }
    
    private void mostrarMenu() {
        System.out.println("1) Dólar =>> Peso argentino");
        System.out.println("2) Peso argentino =>> Dólar");
        System.out.println("3) Dólar =>> Real brasileño");
        System.out.println("4) Real brasileño =>> Dólar");
        System.out.println("5) Dólar =>> Peso colombiano");
        System.out.println("6) Peso colombiano =>> Dólar");
        System.out.println("7) Salir");
        System.out.print("Elija una opción válida: ");
    }
    
    private int leerOpcion() {
        try {
            return scanner.nextInt();
        } catch (Exception e) {
            scanner.nextLine();
            return -1;
        }
    }
    
    private void procesarConversion(int opcion) {
        String origen = "";
        String destino = "";
        
        switch (opcion) {
            case 1:
                origen = "USD";
                destino = "ARS";
                break;
            case 2:
                origen = "ARS";
                destino = "USD";
                break;
            case 3:
                origen = "USD";
                destino = "BRL";
                break;
            case 4:
                origen = "BRL";
                destino = "USD";
                break;
            case 5:
                origen = "USD";
                destino = "COP";
                break;
            case 6:
                origen = "COP";
                destino = "USD";
                break;
        }
        
        System.out.print("Ingrese el valor que desea convertir: ");
        double monto = 0;
        
        try {
            monto = scanner.nextDouble();
            
            System.out.println("\nRealizando conversión...");
            Conversion conversion = conversorService.realizarConversion(origen, destino, monto);
            
            mostrarResultado(conversion);
            
        } catch (IllegalArgumentException e) {
            System.out.println("\n Error: " + e.getMessage() + "\n");
        } catch (Exception e) {
            System.out.println("\n Error al realizar la conversión: " + e.getMessage() + "\n");
        }
    }
    
    private void mostrarResultado(Conversion conversion) {
        System.out.println("\n****************************************");
        System.out.printf("El valor %.2f [%s] corresponde al valor final de =>>> %.2f [%s]\n",
                conversion.getMontoOrigen(),
                conversion.getMonedaOrigen(),
                conversion.getMontoDestino(),
                conversion.getMonedaDestino());
        System.out.println("****************************************\n");
    }
}