package PROYECTO;

import java.util.LinkedList;
import java.util.Queue;

public class ColaCitas {
    private Queue<Cita> cola = new LinkedList<>();

    public void encolar(Cita c) {
        cola.add(c);
    }

    public Cita desencolar() {
        return cola.poll();
    }

    public boolean estaVacia(){
        return cola.isEmpty();
    }

    public java.util.List<Cita> listar() {
        return new java.util.ArrayList<>(cola);
    }
}