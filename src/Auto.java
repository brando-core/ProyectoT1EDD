import java.util.LinkedList; // Importamos LinkedList

// 'extends Vehiculo' indica que Auto hereda atributos y métodos de la clase padre Vehiculo
public class Auto extends Vehiculo {

    // Atributo propio y privado de Auto (encapsulamiento)
    private int numeroAsientos;

    // COLECCIÓN LinkedList: guarda las rutas recientes del auto en orden de llegada
    private LinkedList<String> rutasRecientes;

    // Constructor de Auto: recibe los datos del Vehiculo padre más los propios de Auto
    public Auto(String marca, String modelo, String color, byte ruedas, short anio,
                int kilometraje, long numeroSerie, float capacidadTanque,
                double precio, boolean encendido, char categoria, int numeroAsientos) {

        // 'super(...)' llama obligatoriamente al constructor de la clase padre (Vehiculo)
        super(marca, modelo, color, ruedas, anio, kilometraje, numeroSerie,
                capacidadTanque, precio, encendido, categoria);

        this.numeroAsientos = numeroAsientos;
        this.rutasRecientes = new LinkedList<>(); // Inicializamos la LinkedList vacía
    }

    // POLIMORFISMO: @Override indica que estamos reinterpretando el método conducir() del padre
    @Override
    public void conducir() {
        // Usamos getMarca() porque 'marca' es private en el padre,
        // pero 'modelo' y 'anio_primitivo' se usan directo porque son protected en el padre
        System.out.println("El auto " + getMarca() + " " + modelo + " (" + anio_primitivo +
                ") avanza suavemente en carretera con " + numeroAsientos + " asientos.");
    }

    // Método para agregar una ruta al LinkedList
    public void agregarRuta(String ruta) {
        rutasRecientes.add(ruta);
    }

    // Getter y Setter propios de Auto
    public int getNumeroAsientos() {
        return numeroAsientos;
    }

    public void setNumeroAsientos(int numeroAsientos) {
        this.numeroAsientos = numeroAsientos;
    }

    public LinkedList<String> getRutasRecientes() {
        return rutasRecientes;
    }
}