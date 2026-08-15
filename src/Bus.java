public class Bus {

    private String placa;
    private int capacidad;
    private String estado;

    public Bus(String placa, int capacidad, String estado) {

        if (placa == null || placa.isBlank()) {
            throw new IllegalArgumentException("La placa no puede estar vacía.");
        }

        if (capacidad <= 0) {
            throw new IllegalArgumentException("La capacidad debe ser mayor que 0.");
        }

        if (estado == null || estado.isBlank()) {
            throw new IllegalArgumentException("El estado no puede estar vacío.");
        }

        this.placa = placa;
        this.capacidad = capacidad;
        this.estado = estado;
    }

    public void iniciarRecorrido() {
        this.estado = "En recorrido";
    }

    public void finalizarRecorrido() {
        this.estado = "Disponible";
    }

    @Override
    public String toString() {
        return "Bus{" +
                "placa='" + placa + '\'' +
                ", capacidad=" + capacidad +
                ", estado='" + estado + '\'' +
                '}';
    }
}
