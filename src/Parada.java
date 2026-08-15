public class Parada {

    private String nombre;
    private String direccion;
    private String municipio;

    public Parada(String nombre, String direccion, String municipio) {

        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre de la parada no puede estar vacío.");
        }

        if (direccion == null || direccion.isBlank()) {
            throw new IllegalArgumentException("La dirección no puede estar vacía.");
        }

        if (municipio == null || municipio.isBlank()) {
            throw new IllegalArgumentException("El municipio no puede estar vacío.");
        }

        this.nombre = nombre;
        this.direccion = direccion;
        this.municipio = municipio;
    }

    public String mostrarUbicacion() {
        return "Parada: " + nombre +
                " | Dirección: " + direccion +
                " | Municipio: " + municipio;
    }

    public String mostrarRutas() {
        return "La parada " + nombre + " pertenece a una ruta registrada.";
    }

    @Override
    public String toString() {
        return "Parada{" +
                "nombre='" + nombre + '\'' +
                ", direccion='" + direccion + '\'' +
                ", municipio='" + municipio + '\'' +
                '}';
    }
}
