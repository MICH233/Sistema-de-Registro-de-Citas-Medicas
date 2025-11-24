package PROYECTO;

import java.util.Stack;
public class PilaHistorial  {
    private Stack<Cita> pila = new Stack<>();

    public void push(Cita c) {
        pila.push(c);
    }

    public Cita pop() {
        return pila.isEmpty() ? null : pila.pop();
    }

    public java.util.List<Cita> listar() {
        return new java.util.ArrayList<>(pila);
    }
}
