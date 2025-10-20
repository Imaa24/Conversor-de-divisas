package src.com.conversor.modelo;

public class Moneda {
    
    private String codigo;
    private String nombre;
    
    public Moneda(String codigo, String nombre) {
        this.codigo = codigo;
        this.nombre = nombre;
    }
    
    public String getCodigo() {
        return codigo;
    }
    
    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    @Override
    public String toString() {
        return codigo + " - " + nombre;
    }

    public static Moneda[] obtenerMonedasDisponibles() {
        return new Moneda[] {
            new Moneda("USD", "Dólar Estadounidense"),
            new Moneda("ARS", "Peso Argentino"),
            new Moneda("EUR", "Euro"),
            new Moneda("BRL", "Real Brasileño"),
            new Moneda("GBP", "Libra Esterlina"),
            new Moneda("JPY", "Yen Japonés"),
            new Moneda("CAD", "Dólar Canadiense"),
            new Moneda("AUD", "Dólar Australiano"),
            new Moneda("MXN", "Peso Mexicano"),
            new Moneda("CLP", "Peso Chileno"),
            new Moneda("COP", "Peso Colombiano"),
            new Moneda("PEN", "Sol Peruano"),
            new Moneda("UYU", "Peso Uruguayo")
        };
    }
}