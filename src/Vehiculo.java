import java.util.ArrayList; // Importamos ArrayList para poder usarlo como lista dinamica

// Clase padre (superclase) de la que heredarán Auto, Motocicleta y Camion
public class Vehiculo {

    // =========================================================
    // 1. ENCAPSULAMIENTO: Atributos private, protected y public
    // =========================================================

    // 'private': solo se puede acceder dentro de esta misma clase Vehiculo (requiere getter/setter)
    private String marca;

    // 'protected': accesible en Vehiculo y también directamente en sus clases hijas
    protected String modelo;

    // 'public': accesible desde cualquier parte del proyecto, incluido Main
    public String color;

    // 2. VARIABLES PRIMITIVAS Y NO PRIMITIVAS (ENVOLVENTES) INTERCALADAS (8 tipos)

    // Tipo 1: byte / Byte (números enteros muy pequeños, de -128 a 127)
    private byte ruedas_primitiva;
    private Byte ruedas_objeto;

    // Tipo 2: short / Short (números enteros medianos, ideal para años)
    protected short anio_primitivo;
    protected Short anio_objeto;

    // Tipo 3: int / Integer (números enteros estándar)
    private int kilometraje_primitivo;
    private Integer kilometraje_objeto;

    // Tipo 4: long / Long (números enteros muy grandes, llevan 'L' al final)
    private long numeroSerie_primitivo;
    private Long numeroSerie_objeto;

    // Tipo 5: float / Float (decimales de precisión simple, llevan 'f' al final)
    protected float capacidadTanque_primitiva;
    protected Float capacidadTanque_objeto;

    // Tipo 6: double / Double (decimales de doble precisión)
    private double precio_primitivo;
    private Double precio_objeto;

    // Tipo 7: boolean / Boolean (verdadero o falso)
    public boolean encendido_primitivo;
    public Boolean encendido_objeto;

    // Tipo 8: char / Character (un solo carácter entre comillas simples)
    protected char categoria_primitiva;
    protected Character categoria_objeto;


    // 3. COLECCIÓN ArrayList

    // Lista dinámica para guardar el historial de mantenimientos del vehículo
    protected ArrayList<String> historialMantenimientos;


    // 4. CONSTRUCTOR

    // Se ejecuta automáticamente al crear un objeto con 'new' e inicializa sus valores
    public Vehiculo(String marca, String modelo, String color, byte ruedas, short anio,
                    int kilometraje, long numeroSerie, float capacidadTanque,
                    double precio, boolean encendido, char categoria) {
        this.marca = marca;
        this.modelo = modelo;
        this.color = color;

        // Asignamos el mismo valor tanto a la variable primitiva como a la no primitiva
        this.ruedas_primitiva = ruedas;
        this.ruedas_objeto = ruedas; // Autoboxing: Java convierte el primitivo a objeto automáticamente

        this.anio_primitivo = anio;
        this.anio_objeto = anio;

        this.kilometraje_primitivo = kilometraje;
        this.kilometraje_objeto = kilometraje;

        this.numeroSerie_primitivo = numeroSerie;
        this.numeroSerie_objeto = numeroSerie;

        this.capacidadTanque_primitiva = capacidadTanque;
        this.capacidadTanque_objeto = capacidadTanque;

        this.precio_primitivo = precio;
        this.precio_objeto = precio;

        this.encendido_primitivo = encendido;
        this.encendido_objeto = encendido;

        this.categoria_primitiva = categoria;
        this.categoria_objeto = categoria;

        // Inicializamos el ArrayList vacío para evitar errores (NullPointerException) al usarlo
        this.historialMantenimientos = new ArrayList<>();
    }

    // 5. MÉTODO PARA POLIMORFISMO

    // Este método será reinterpretado (sobrescrito con @Override) por cada clase hija
    public void conducir() {
        System.out.println("El vehículo " + marca + " " + modelo + " está avanzando.");
    }

    // Método auxiliar para agregar registros al ArrayList
    public void agregarMantenimiento(String servicio) {
        historialMantenimientos.add(servicio);
    }

    // 6. MÉTODOS GETTER Y SETTER (Encapsulamiento)

    // Permiten leer (get) y modificar (set) atributos privados de forma controlada

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getKilometraje_primitivo() {
        return kilometraje_primitivo;
    }

    // En el setter podemos validar datos antes de guardarlos (ventaja del encapsulamiento)
    public void setKilometraje_primitivo(int kilometraje) {
        if (kilometraje >= 0) {
            this.kilometraje_primitivo = kilometraje;
            this.kilometraje_objeto = kilometraje;
        }
    }

    public double getPrecio_primitivo() {
        return precio_primitivo;
    }

    public void setPrecio_primitivo(double precio) {
        if (precio > 0) {
            this.precio_primitivo = precio;
            this.precio_objeto = precio;
        }
    }

    public ArrayList<String> getHistorialMantenimientos() {
        return historialMantenimientos;
    }
}