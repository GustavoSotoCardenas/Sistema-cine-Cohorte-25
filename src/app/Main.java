package app;

import model.Pelicula;
import services.CineService;
import services.ClienteService;
import services.PeliculaService;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        var cineService     = new CineService();
        var clienteService  = new ClienteService(cineService);
        var peliculaService = new PeliculaService(cineService);

        int opcion = 0;

        do {
            System.out.println(
                    "\n===== CINE SISTEMA =====\n" +
                            "1.- Registrar cliente\n"      +
                            "2.- Registrar película\n"     +
                            "3.- Mostrar clientes\n"       +
                            "4.- Mostrar funciones\n"      +
                            "5.- Salir\n"
            );
            System.out.print("Elección: ");

            try {
                opcion = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("⚠ Ingrese un número válido.");
                continue;
            }

            switch (opcion) {

                case 1:
                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();

                    System.out.print("Apellido: ");
                    String apellido = sc.nextLine();

                    clienteService.crearCliente(nombre, apellido);
                    break;

                case 2:
                    System.out.print("Título de la película: ");
                    String titulo = sc.nextLine();

                    int duracion = 0;
                    try {
                        System.out.print("Duración en minutos: ");
                        duracion = Integer.parseInt(sc.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Duración inválida, ingrese un número.");
                        break;
                    }

                    Pelicula nuevaPelicula = peliculaService.crearPelicula(titulo, duracion);

                    System.out.print("Horario de la función (ej: 20:00): ");
                    String horario = sc.nextLine();

                    int capacidad = 0;
                    try {
                        System.out.print("Capacidad de la sala: ");
                        capacidad = Integer.parseInt(sc.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Capacidad inválida, ingrese un número.");
                        break;
                    }

                    peliculaService.crearFuncion(nuevaPelicula, horario, capacidad);
                    break;

                case 3:
                    cineService.mostrarClientes();
                    break;

                case 4:
                    cineService.mostrarFunciones();
                    break;

                case 5:
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("⚠ Opción no válida, intente nuevamente.");
            }

        } while (opcion != 5);

        sc.close();
    }
}