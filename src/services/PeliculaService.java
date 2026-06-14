package services;

import model.Funcion;
import model.Pelicula;

public class PeliculaService {

    private CineService cineService;

    public PeliculaService(CineService cineService) {
        this.cineService = cineService;
    }

    public Pelicula crearPelicula(String titulo, int duracionMinutos) {
        Pelicula pelicula = new Pelicula(titulo, duracionMinutos);
        System.out.println("✔ Película creada: " + titulo);
        return pelicula;
    }

    public void crearFuncion(Pelicula pelicula, String horario, int capacidadSala) {
        Funcion funcion = new Funcion(pelicula, horario, capacidadSala);
        cineService.agregarFuncion(funcion);
        System.out.println("✔ Función registrada: " + funcion);
    }
}