package model;

import java.util.ArrayList;
import java.util.List;

public class Cliente extends Persona{

    List<Entrada> entradas = new ArrayList<>();

    public Cliente(String nombre, String apellido) {
        super(nombre);
    }

    public void agregarEntrada(Entrada entrada){
        entradas.add(entrada);
    }

    public List<Entrada> getEntradas(){
        return entradas;
    }

    @Override
    public String toString() {
        return "Nombre cliente: " + getNombre();
    }
}

