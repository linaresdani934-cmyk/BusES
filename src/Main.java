public class Main {

    public static void main(String[] args) {

        // Crear 2 buses
        Bus bus1 = new Bus("AB-12345", 50, "Disponible");
        Bus bus2 = new Bus("CD-67890", 40, "Disponible");

        // Crear 2 rutas
        Ruta ruta1 = new Ruta(
                "102",
                "Ahuachapán",
                "San Salvador"
        );

        Ruta ruta2 = new Ruta(
                "202",
                "Santa Ana",
                "San Salvador"
        );

        // Crear 2 paradas
        Parada parada1 = new Parada(
                "Parque Central",
                "Calle Principal",
                "Ahuachapán"
        );

        Parada parada2 = new Parada(
                "Terminal de Occidente",
                "Avenida Independencia",
                "Santa Ana"
        );

        // Relacionar las paradas con la ruta
        ruta1.agregarParada(parada1);
        ruta1.agregarParada(parada2);

        // Mostrar buses
        System.out.println("===== BUSES =====");
        System.out.println(bus1);
        System.out.println(bus2);

        bus1.iniciarRecorrido();

        System.out.println("Bus 1 después de iniciar recorrido:");
        System.out.println(bus1);

        bus1.finalizarRecorrido();

        System.out.println("Bus 1 después de finalizar recorrido:");
        System.out.println(bus1);

        // Mostrar rutas
        System.out.println("\n===== RUTAS =====");
        System.out.println(ruta1);
        System.out.println(ruta2);

        System.out.println(ruta1.mostrarRecorrido());
        System.out.println(ruta2.mostrarRecorrido());

        System.out.println(ruta1.mostrarParadas());

        // Mostrar paradas
        System.out.println("\n===== PARADAS =====");
        System.out.println(parada1);
        System.out.println(parada2);

        System.out.println(parada1.mostrarUbicacion());
        System.out.println(parada2.mostrarUbicacion());

        System.out.println(parada1.mostrarRutas());
    }
}