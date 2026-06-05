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
    
    // Getters
    public String getIdJugador() {
        return idJugador;
    }
    public String getNombre() {
        return nombre;
    }
    public String getCategoria() {
        return categoria;
    }

    // Setters
    public void setIdJugador(String idJugador) {
        this.idJugador = idJugador;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public void setCategoria(String categoria) {
        this.categoria = categoria
    }
}
