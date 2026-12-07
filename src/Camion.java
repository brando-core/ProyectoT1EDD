import java.util.HashMap; // Importamos HashMap

// Camion es la tercera clase hija que hereda de Vehiculo
public class Camion extends Vehiculo {

    // Atributo propio de Camion
    private double capacidadCargaToneladas;

    // COLECCIÓN HashMap: asocia una clave (tipo de mercancía) con un valor (peso en kg)
    private HashMap<String, Double> inventarioCarga;

    // Constructor de Camion
    public Camion(String marca, String modelo, String color, byte ruedas, short anio,
                  int kilometraje, long numeroSerie, float capacidadTanque,
                  double precio, boolean encendido, char categoria, double capacidadCargaToneladas) {

        // Llamamos al constructor del padre Vehiculo
        super(marca, modelo, color, ruedas, anio, kilometraje, numeroSerie,
                capacidadTanque, precio, encendido, categoria);

        this.capacidadCargaToneladas = capacidadCargaToneladas;
        this.inventarioCarga = new HashMap<>(); // Inicializamos el HashMap vacío
    }

    // POLIMORFISMO: reinterpretamos conducir() para un camión pesado
    @Override
    public void conducir() {
        System.out.println("El camión " + getMarca() + " " + modelo + " transporta carga pesada " +
                "(capacidad máx: " + capacidadCargaToneladas + " toneladas).");
    }

    // Método para registrar mercancía y su peso en el HashMap usando .put(clave, valor)
    public void agregarCarga(String mercancia, Double pesoKg) {
        inventarioCarga.put(mercancia, pesoKg);
    }

    // Getters y Setter
    public double getCapacidadCargaToneladas() {
        return capacidadCargaToneladas;
    }

    public void setCapacidadCargaToneladas(double capacidadCargaToneladas) {
        this.capacidadCargaToneladas = capacidadCargaToneladas;
    }

    public HashMap<String, Double> getInventarioCarga() {
        return inventarioCarga;
    }
}