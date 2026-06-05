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

    @Override
    public String toString() {
        return idJugador + " -- " + nombre + " -- " + categoria;
    }

    @Override
    public boolean equals(Object object) {
        //Convertir object a Participante
        Participante otroParticipante =  (Participante) object; // otro es un participante

        if (idJugador == (otroParticipante.idJugador)) { // Comparamos los idJugador de los participantes
            return true;
        } else {
            return false;
        }
    }

    @Override
    public int hashCode() { // El hascode coge el valor del id Jugador yqs por ejemplo J002 y le aplica una fórmula y devuelve un número entero, ese número es el cajón donde el HashSet va a guardar a ese Participante. Si llega otro Participante con el mismo code al tener el mismo code no lo acepta
        return Objects.hashCode(idJugador);
    }
}
