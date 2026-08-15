# Diagrama de clases - BusES

```mermaid
classDiagram

    class Bus {
        -String placa
        -int capacidad
        -String estado
        +Bus(String placa, int capacidad, String estado)
        +iniciarRecorrido() void
        +finalizarRecorrido() void
        +toString() String
    }

    class Ruta {
        -String numeroRuta
        -String puntoInicio
        -String puntoDestino
        -List~Parada~ paradas
        +Ruta(String numeroRuta, String puntoInicio, String puntoDestino)
        +mostrarRecorrido() String
        +agregarParada(Parada parada) void
        +mostrarParadas() String
        +toString() String
    }

    class Parada {
        -String nombre
        -String direccion
        -String municipio
        +Parada(String nombre, String direccion, String municipio)
        +mostrarUbicacion() String
        +mostrarRutas() String
        +toString() String
    }

    Ruta "1" --> "0..*" Parada : tiene