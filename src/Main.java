import java.util.ArrayList; // Para guardar todos los vehículos y recorrerlos con el ciclo for

public class Main {
    public static void main(String[] args) {

        // 1. DEMOSTRACIÓN DE HERENCIA, ENCAPSULAMIENTO Y COLECCIONES

        // Auto muy común en México: Nissan Versa
        Auto miAuto = new Auto(
                "Nissan", "Versa", "Blanco",
                (byte) 4, (short) 2023, 42000, 3182938475612L,
                41.0f, 340000.00, true, 'A', 5
        );

        // Método HEREDADO de Vehiculo (ArrayList)
        miAuto.agregarMantenimiento("Verificación vehicular");
        miAuto.agregarMantenimiento("Cambio de aceite y afinación");

        // Método PROPIO de Auto (LinkedList) con rutas locales
        miAuto.agregarRuta("Satélite -> Reforma");
        miAuto.agregarRuta("Reforma -> Polanco");

        // ENCAPSULAMIENTO: modificamos atributo public directo y private con setter
        miAuto.color = "Gris Oxford";
        miAuto.setKilometraje_primitivo(43500);

        // Motocicleta más común en México: Italika FT150
        Motocicleta miMoto = new Motocicleta(
                "Italika", "FT150", "Rojo con Negro",
                (byte) 2, (short) 2024, 9500, 9876543210987L,
                13.5f, 24999.00, false, 'M', 149
        );
        miMoto.agregarAccesorio("Casco certificado");
        miMoto.agregarAccesorio("Impermeable");
        miMoto.agregarAccesorio("Casco certificado"); // Duplicado: el HashSet lo ignora

        // Camión repartidor muy común en ciudades de México: Isuzu ELF
        Camion miCamion = new Camion(
                "Isuzu", "ELF 400", "Blanco",
                (byte) 6, (short) 2022, 115000, 5556667778889L,
                100.0f, 980000.00, true, 'C', 4.5
        );
        miCamion.agregarCarga("Abarrotes", 1850.5);
        miCamion.agregarCarga("Refrescos y agua", 2100.0);

        // 2. DEMOSTRACIÓN DE POLIMORFISMO

        // Variables declaradas como PADRE (Vehiculo), pero construidas con HIJAS
        Vehiculo v1 = new Auto(
                "Volkswagen", "Jetta", "Plata",
                (byte) 4, (short) 2024, 12000, 1112223334445L,
                50.0f, 430000.00, true, 'A', 5
        );

        Vehiculo v2 = new Motocicleta(
                "Honda", "Cargo 150", "Blanco",
                (byte) 2, (short) 2023, 18000, 2223334445556L,
                12.0f, 44900.00, true, 'M', 149
        );

        Vehiculo v3 = new Camion(
                "Kenworth", "T680", "Azul",
                (byte) 10, (short) 2021, 240000, 3334445556667L,
                550.0f, 2900000.00, false, 'C', 32.0
        );

        // Lista polimórfica que agrupa a todos como Vehiculo
        ArrayList<Vehiculo> flota = new ArrayList<>();
        flota.add(miAuto);
        flota.add(miMoto);
        flota.add(miCamion);
        flota.add(v1);
        flota.add(v2);
        flota.add(v3);

        // 3. CICLO FOR EJECUTANDO EL MÉTODO POLIMÓRFICO

        System.out.println("=== EJECUTANDO POLIMORFISMO CON CICLO FOR ===");
        for (int i = 0; i < flota.size(); i++) {
            flota.get(i).conducir();
        }

        // 4. MOSTRANDO DATOS DE ENCAPSULAMIENTO Y COLECCIONES EN CONSOLA

        System.out.println("\n=== DATOS Y COLECCIONES ===");
        System.out.println("Auto (public color): " + miAuto.color +
                " | Kilometraje (getter): " + miAuto.getKilometraje_primitivo());
        System.out.println("Mantenimientos (ArrayList heredado): " + miAuto.getHistorialMantenimientos());
        System.out.println("Rutas (LinkedList en Auto): " + miAuto.getRutasRecientes());
        System.out.println("Accesorios sin repetir (HashSet en Moto): " + miMoto.getAccesoriosSeguridad());
        System.out.println("Carga (HashMap en Camion): " + miCamion.getInventarioCarga());
    }
}