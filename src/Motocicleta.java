import java.util.HashSet; // Importamos HashSet

// Motocicleta también hereda de Vehiculo
public class Motocicleta extends Vehiculo {

    // Atributo propio de Motocicleta
    private int cilindradaCC;

    // COLECCIÓN HashSet: almacena accesorios de seguridad sin permitir elementos repetidos
    private HashSet<String> accesoriosSeguridad;

    // Constructor de Motocicleta
    public Motocicleta(String marca, String modelo, String color, byte ruedas, short anio,
                       int kilometraje, long numeroSerie, float capacidadTanque,
                       double precio, boolean encendido, char categoria, int cilindradaCC) {

        // Enviamos los datos base al constructor de Vehiculo
        super(marca, modelo, color, ruedas, anio, kilometraje, numeroSerie,
                capacidadTanque, precio, encendido, categoria);

        this.cilindradaCC = cilindradaCC;
        this.accesoriosSeguridad = new HashSet<>(); // Inicializamos el HashSet vacío
    }

    // POLIMORFISMO: reinterpretamos conducir() para el comportamiento de una motocicleta
    @Override
    public void conducir() {
        System.out.println("La motocicleta " + getMarca() + " " + modelo + " de " + cilindradaCC +
                "cc acelera ágilmente entre el tráfico.");
    }

    // Método para agregar un accesorio al HashSet (si ya existe, lo ignora automáticamente)
    public void agregarAccesorio(String accesorio) {
        accesoriosSeguridad.add(accesorio);
    }

    // Getters y Setter
    public int getCilindradaCC() {
        return cilindradaCC;
    }

    public void setCilindradaCC(int cilindradaCC) {
        this.cilindradaCC = cilindradaCC;
    }

    public HashSet<String> getAccesoriosSeguridad() {
        return accesoriosSeguridad;
    }
}