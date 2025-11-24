package PROYECTO;

import java.util.ArrayList;
import java.util.List;

public class SistemaCitas {
    private ListaPacientes pacientes = new ListaPacientes();
    private List<Medico> medicos = new ArrayList<>();
    private ColaCitas cola = new ColaCitas();

    public static final String[] TURNOS = {
            "Mañana (08:00-12:00)",
            "Tarde (14:00-18:00)",
            "Noche (18:00-20:00)"
    };

    public void registrarPaciente(String nombre, String dni, String correo, String telefono) {
        if (pacientes.buscarPorDni(dni) != null) throw new IllegalArgumentException("Paciente ya existe");
        pacientes.agregar(new Paciente(nombre, dni, correo, telefono));
    }

    public void registrarMedico(String nombre, String especialidad, String horario) {
        medicos.add(new Medico(nombre, especialidad, horario));
    }

    public List<String> obtenerEspecialidades() {
        java.util.Set<String> set = new java.util.LinkedHashSet<>();
        for (Medico m : medicos) set.add(m.getEspecialidad());
        return new ArrayList<>(set);
    }

    public List<Medico> medicosPorEspecialidadYTurno(String especialidad, String turno) {
        List<Medico> resultado = new ArrayList<>();
        for (Medico m : medicos) {
            if (m.getEspecialidad().equals(especialidad) && m.getHorario().equals(turno)) resultado.add(m);
        }
        return resultado;
    }

    public String agendarCita(String dniPaciente, String especialidad, String turno, String nombreMedico, String fecha) {
        Paciente p = pacientes.buscarPorDni(dniPaciente);
        if (p == null) return "Paciente no registrado";
        Medico med = null;
        for (Medico m : medicos) {
            if (m.getNombre().equals(nombreMedico) && m.getEspecialidad().equals(especialidad) && m.getHorario().equals(turno)) {
                med = m; break;
            }
        }
        if (med == null) return "Médico no encontrado o no disponible en esa especialidad/turno";
        if (med.isOcupado()) return "El médico está ocupado";

        med.setOcupado(true);
        Cita c = new Cita(p, med, fecha, turno);
        cola.encolar(c);
        p.getHistorial().push(c);
        return "Cita agendada correctamente";
    }

    public List<Cita> listarCitas() {
        return cola.listar();
    }

    public List<Paciente> listarPacientes() {
        return pacientes.listarTodos();
    }

    public boolean editarCita(Cita cita, String nuevaFecha, String nuevoTurno, Medico nuevoMedico, String nuevoEstado) {
        cita.setFecha(nuevaFecha);
        cita.setTurno(nuevoTurno);
        cita.setEstado(nuevoEstado);
        if (nuevoMedico != null) {
            cita.getMedico().setOcupado(false);
            cita.setMedico(nuevoMedico);
            nuevoMedico.setOcupado(true);
        }
        return true;
    }

    public boolean eliminarCita(Cita c) {
        List<Cita> lista = new ArrayList<>(cola.listar());
        boolean removed = lista.remove(c);
        if (!removed) return false;
        c.getMedico().setOcupado(false);
        ColaCitas nueva = new ColaCitas();
        for (Cita it : lista) nueva.encolar(it);
        return true;
    }
}
