package services;

import model.Cliente;
import model.Funcion;

import java.util.ArrayList;
import java.util.List;

public class CineService {

    private List<Cliente> clientes = new ArrayList<>();
    private List<Funcion> funciones = new ArrayList<>();

    // ── Agregar ──────────────────────────────────────────────────────────────
    public void agregarCliente(Cliente cliente) {
        clientes.add(cliente);
    }

    public void agregarFuncion(Funcion funcion) {
        funciones.add(funcion);
    }

    // ── Mostrar ──────────────────────────────────────────────────────────────
    public void mostrarClientes() {
        System.out.println("\n=== Clientes registrados ===");
        if (clientes.isEmpty()) {
            System.out.println("No hay clientes registrados.");
            return;
        }
        for (Cliente c : clientes) {
            System.out.println(c);
        }
    }

    public void mostrarFunciones() {
        System.out.println("\n=== Funciones disponibles ===");
        if (funciones.isEmpty()) {
            System.out.println("No hay funciones registradas.");
            return;
        }
        for (Funcion f : funciones) {
            System.out.println(f);
        }
    }

    // ── Getters ───────────────────────────────────────────────────────────────
    public List<Cliente> getClientes() {
        return clientes;
    }

    public List<Funcion> getFunciones() {
        return funciones;
    }
}