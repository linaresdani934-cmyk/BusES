import java.util.ArrayList;
import java.util.List;

public class Ruta {

    private String numeroRuta;
    private String puntoInicio;
    private String puntoDestino;
    private List<Parada> paradas;

    public Ruta(String numeroRuta, String puntoInicio, String puntoDestino) {

        if (numeroRuta == null || numeroRuta.isBlank()) {
            throw new IllegalArgumentException("El número de ruta no puede estar vacío.");
        }

        if (puntoInicio == null || puntoInicio.isBlank()) {
            throw new IllegalArgumentException("El punto de inicio no puede estar vacío.");
        }

        if (puntoDestino == null || puntoDestino.isBlank()) {
            throw new IllegalArgumentException("El punto de destino no puede estar vacío.");
        }

        this.numeroRuta = numeroRuta;
        this.puntoInicio = puntoInicio;
        this.puntoDestino = puntoDestino;
        this.paradas = new ArrayList<>();
    }

    public String mostrarRecorrido() {
        return "Ruta " + numeroRuta + ": "
                + puntoInicio + " -> " + puntoDestino;
    }

    public void agregarParada(Parada parada) {
        if (parada == null) {
            throw new IllegalArgumentException("La parada no puede ser nula.");
        }

        this.paradas.add(parada);
    }

    public String mostrarParadas() {
        if (paradas.isEmpty()) {
            return "La ruta " + numeroRuta + " no tiene paradas registradas.";
        }

        String resultado = "Paradas de la ruta " + numeroRuta + ":\n";

        for (Parada parada : paradas) {
            resultado += "- " + parada.mostrarUbicacion() + "\n";
        }

        return resultado;
    }

    @Override
    public String toString() {
        return "Ruta{" +
                "numeroRuta='" + numeroRuta + '\'' +
                ", puntoInicio='" + puntoInicio + '\'' +
                ", puntoDestino='" + puntoDestino + '\'' +
                ", cantidadParadas=" + paradas.size() +
                '}';
    }
}