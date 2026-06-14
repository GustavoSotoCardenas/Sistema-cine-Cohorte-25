package model;

public class Pelicula {

    private String titulo;
    private int duracionMinutos;

    public Pelicula(String titulo, int duracionMinutos) {
        this.titulo = titulo;
        this.duracionMinutos = duracionMinutos;
    }

    public String getTitulo() {
        return titulo;
    }

    public int getDuracionMinutos() {
        return duracionMinutos;
    }

    public void mostrarInfo() {
        System.out.println("  Película : " + titulo);
        System.out.println("  Duración : " + duracionMinutos + " min");
    }

}
