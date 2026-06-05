package net.salesianoslacuesta.pelicula;

public class Pelicula {
  private String titulo;
  private String genero;
  private int duracionMinutos;
  
  public Pelicula(String titulo, String genero, int duracionMinutos) {
    this.titulo = titulo;
    this.genero = genero;
    this.duracionMinutos = duracionMinutos;
  }

  // Getters

  public String getTitulo() {
    return titulo;
  }

  public String getGenero() {
    return genero;
  }

  public int getDuracionMinutos() {
    return duracionMinutos;
  }

  // Setters

  public void setTitulo(String titulo) {
    this.titulo = titulo;
  }

  public void setGenero(String genero) {
    this.genero = genero;
  }

  public void setDuracionMinutos(int duracionMinutos) {
    this.duracionMinutos = duracionMinutos;
  }

  @Override
  public String toString() {
    return titulo + " -- " + genero + " -- " + duracionMinutos + " min";
  }
    
}
