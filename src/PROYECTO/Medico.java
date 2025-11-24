package PROYECTO;

public class Medico {
    private String nombre;
    private String especialidad;
    private String horario; // ejemplo: "Mañana (08:00-12:00)"
    private boolean ocupado = false;

    public Medico(String nombre, String especialidad, String horario) {
        this.nombre = nombre;
        this.especialidad = especialidad;
        this.horario = horario;
    }

    public String getNombre() { return nombre; }
    public String getEspecialidad() { return especialidad; }
    public String getHorario() { return horario; }
    public boolean isOcupado() { return ocupado; }
    public void setOcupado(boolean v) { ocupado = v; }

    @Override
    public String toString() {
        return nombre + " - " + especialidad + " - " + horario + (ocupado ? " (Ocupado)" : "");
    }
}
