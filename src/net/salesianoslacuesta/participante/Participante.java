package net.salesianoslacuesta.participante;
import java.util.Objects;

public class Participante {
    private String idJugador;
    private String nombre;
    private String categoria;

    public Participante(String idJugador, String nombre, String categoria) {
        this.idJugador = idJugador;
        this.nombre = nombre;
        this.categoria = categoria;
    }
    
}
