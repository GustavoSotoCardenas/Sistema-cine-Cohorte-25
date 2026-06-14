package model;

public class Funcion {

    private Pelicula pelicula;
    private String horario;
    private int capacidadSala;
    private int asientoDisponible;

    public Funcion(Pelicula pelicula, String horario, int capacidadSala) {
        this.pelicula = pelicula;
        this.horario = horario;
        this.capacidadSala = capacidadSala;
        this.asientoDisponible = capacidadSala;
    }

    public Pelicula getPelicula() {
        return pelicula;
    }

    public String getHorario() {
        return horario;
    }

    public int getAsientoDisponible() {
        return asientoDisponible;
    }

    public int ventaEntrada() {
        if (asientoDisponible > 0) {
            int asientoAsignado = capacidadSala - asientoDisponible + 1;
            asientoDisponible--;
            return asientoAsignado;
        }
        System.out.println("⚠ Sala llena, no hay asientos disponibles.");
        return -1;
    }

    @Override
    public String toString() {
        return "Película: " + pelicula.getTitulo() +
                " | Horario: " + horario +
                " | Asientos disponibles: " + asientoDisponible + "/" + capacidadSala;
    }
}