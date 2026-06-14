package model;

public class Entrada{

    private Cliente cliente;
    private Funcion funcion;
    private int numeroAsiento;

    public Entrada(Cliente cliente, Funcion funcion, int numeroAsiento) {
        this.cliente = cliente;
        this.funcion = funcion;
        this.numeroAsiento = numeroAsiento;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Funcion getFuncion() {
        return funcion;
    }

    public int getNumeroAsiento() {
        return numeroAsiento;
    }

    @Override
    public String toString() {
        return "Cliente: " + cliente + "\nFuncion: " + funcion + "\nAsiento: " + numeroAsiento;
    }
}
