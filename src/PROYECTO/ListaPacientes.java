package PROYECTO;

public class ListaPacientes {
    private static class Nodo {
        Paciente p;
        Nodo siguiente;
        Nodo(Paciente p) { this.p = p; }
    }
    private Nodo inicio;

    public void agregar(Paciente p) {
        if (inicio == null) {
            inicio = new Nodo(p); return;
        }
        Nodo nuevo = inicio;
        while (nuevo.siguiente != null) nuevo = nuevo.siguiente;
        nuevo.siguiente = new Nodo(p);
    }

    public Paciente buscarPorDni(String dni) {
        Nodo nuevo = inicio;
        while (nuevo != null) {
            if (nuevo.p.getDni().equals(dni)) return nuevo.p;
            nuevo = nuevo.siguiente;
        }
        return null;
    }

    public java.util.List<Paciente> listarTodos() {
        java.util.List<Paciente> list = new java.util.ArrayList<>();
        Nodo nuevo = inicio;
        while (nuevo != null) {
            list.add(nuevo.p);
            nuevo = nuevo.siguiente;
        }
        return list;
    }
}
