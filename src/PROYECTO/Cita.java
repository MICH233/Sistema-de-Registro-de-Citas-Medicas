package PROYECTO;

public class Cita {

    private Paciente paciente;
    private Medico medico;
    private String fecha;
    private String turno;
    private String estado;

    public Cita(Paciente paciente, Medico medico, String fecha, String turno) {
        this.paciente = paciente;
        this.medico = medico;
        this.fecha = fecha;
        this.turno = turno;
        this.estado = "Pendiente";
    }

//Getters - Setters
    public Paciente getPaciente() { return paciente; }
    public Medico getMedico() { return medico; }
    public String getFecha() { return fecha; }
    public String getTurno() { return turno; }
    public String getEstado() { return estado; }

    public void setFecha(String fecha) { this.fecha = fecha; }
    public void setTurno(String turno) { this.turno = turno; }
    public void setMedico(Medico m) { this.medico = m; }
    public void setEstado(String e) { this.estado = e; }

    @Override
    public String toString() {
        return "Paciente: " + paciente.getNombre()
                + " | Médico: " + medico.getNombre()
                + " | Esp: " + medico.getEspecialidad()
                + " | Turno: " + turno
                + " | Fecha: " + fecha
                + " | Estado: " + estado;
    }
}
