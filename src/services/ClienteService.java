package services;

import model.Cliente;

public class ClienteService {

    private CineService cineService;

    public ClienteService(CineService cineService) {
        this.cineService = cineService;
    }

    public void crearCliente(String nombre, String apellido) {
        Cliente cliente = new Cliente(nombre, apellido);
        cineService.agregarCliente(cliente);
        System.out.println("✔ Cliente agregado: " + cliente);
    }
}