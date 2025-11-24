package PROYECTO;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class MainGUI {
    private SistemaCitas sistema = new SistemaCitas();

    public MainGUI() {
        JFrame frame = new JFrame("=== SISTEMA POLICLÍNICO SALUD VIDA ===");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(700, 520);
        frame.setLocationRelativeTo(null);


        JPanel header = new JPanel();
        header.setBackground(new Color(30, 144, 255));
        JLabel title = new JLabel("Policlínico Salud Vida");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        header.add(title);


        JPanel botones = new JPanel(new GridLayout(7, 1, 8, 8));
        botones.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JButton bRegistrarPaciente = new JButton("1. Registrar paciente");
        JButton bRegistrarMedico  = new JButton("2. Registrar médico");
        JButton bAgendarCita      = new JButton("3. Agendar cita");
        JButton bListarCitas      = new JButton("4. Listar citas");
        JButton bEditarCita       = new JButton("5. Editar cita");
        JButton bEliminarCita     = new JButton("6. Eliminar cita");
        JButton bCerrar           = new JButton("7. Cerrar");

        Font fbtn = new Font("Segoe UI", Font.PLAIN, 16);
        for (JButton b : new JButton[]{bRegistrarPaciente,bRegistrarMedico,bAgendarCita,bListarCitas,bEditarCita,bEliminarCita,bCerrar}) {
            b.setFont(fbtn);
            b.setBackground(new Color(240, 248, 255));
        }

        botones.add(bRegistrarPaciente);
        botones.add(bRegistrarMedico);
        botones.add(bAgendarCita);
        botones.add(bListarCitas);
        botones.add(bEditarCita);
        botones.add(bEliminarCita);
        botones.add(bCerrar);

        frame.setLayout(new BorderLayout());
        frame.add(header, BorderLayout.NORTH);
        frame.add(botones, BorderLayout.CENTER);


        bRegistrarPaciente.addActionListener(e -> mostrarRegistrarPaciente(frame));
        bRegistrarMedico.addActionListener(e -> mostrarRegistrarMedico(frame));
        bAgendarCita.addActionListener(e -> mostrarAgendarCita(frame));
        bListarCitas.addActionListener(e -> mostrarListarCitas(frame));
        bEditarCita.addActionListener(e -> mostrarEditarCita(frame));
        bEliminarCita.addActionListener(e -> mostrarEliminarCita(frame));
        bCerrar.addActionListener(e -> frame.dispose());

        frame.setVisible(true);
    }

    private void mostrarRegistrarPaciente(Component parent) {
        JTextField nombre = new JTextField();
        JTextField dni = new JTextField();
        JTextField correo = new JTextField();
        JTextField telefono = new JTextField();
        Object[] campos = {
                "Nombre:", nombre,
                "DNI:", dni,
                "Correo:", correo,
                "Teléfono:", telefono
        };
        int res = JOptionPane.showConfirmDialog(parent, campos, "Registrar Paciente", JOptionPane.OK_CANCEL_OPTION);
        if (res == JOptionPane.OK_OPTION) {
            try {
                sistema.registrarPaciente(nombre.getText().trim(), dni.getText().trim(), correo.getText().trim(), telefono.getText().trim());
                JOptionPane.showMessageDialog(parent, "Paciente registrado.");
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(parent, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void mostrarRegistrarMedico(Component parent) {
        JTextField nombre = new JTextField();
        JTextField especialidad = new JTextField();
        JComboBox<String> cbTurnos = new JComboBox<>(SistemaCitas.TURNOS);
        Object[] campos = {
                "Nombre:", nombre,
                "Especialidad:", especialidad,
                "Turno:", cbTurnos
        };
        int res = JOptionPane.showConfirmDialog(parent, campos, "Registrar Médico", JOptionPane.OK_CANCEL_OPTION);
        if (res == JOptionPane.OK_OPTION) {
            sistema.registrarMedico(nombre.getText().trim(), especialidad.getText().trim(), cbTurnos.getSelectedItem().toString());
            JOptionPane.showMessageDialog(parent, "Médico registrado.");
        }
    }

    private void mostrarAgendarCita(Component parent) {

        List<Paciente> listaPac = sistema.listarPacientes();
        if (listaPac.isEmpty()) {
            JOptionPane.showMessageDialog(parent, "No hay pacientes registrados.", "Atención", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        String[] arrPac = listaPac.stream().map(p -> p.getDni() + " - " + p.getNombre()).toArray(String[]::new);
        JComboBox<String> cbPac = new JComboBox<>(arrPac);

        List<String> especialidades = sistema.obtenerEspecialidades();
        if (especialidades.isEmpty()) {
            JOptionPane.showMessageDialog(parent, "No hay médicos registrados.", "Atención", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        JComboBox<String> cbEsp = new JComboBox<>(especialidades.toArray(new String[0]));

        JComboBox<String> cbTurno = new JComboBox<>(SistemaCitas.TURNOS);
        JComboBox<String> cbMed = new JComboBox<>(new String[]{"-- seleccione especialidad --"});


        Runnable actualizarMedicos = () -> {
            String esp = cbEsp.getSelectedItem().toString();
            String turno = cbTurno.getSelectedItem().toString();
            java.util.List<Medico> meds = sistema.medicosPorEspecialidadYTurno(esp, turno);
            cbMed.removeAllItems();
            for (Medico m : meds) cbMed.addItem(m.getNombre() + (m.isOcupado() ? " (Ocupado)" : ""));
            if (meds.isEmpty()) cbMed.addItem("No disponible");
        };
        cbEsp.addActionListener(e -> actualizarMedicos.run());
        cbTurno.addActionListener(e -> actualizarMedicos.run());
        actualizarMedicos.run();

        JTextField fecha = new JTextField();
        Object[] campos = {
                "Paciente:", cbPac,
                "Especialidad:", cbEsp,
                "Turno:", cbTurno,
                "Médico:", cbMed,
                "Fecha (dd/MM/yyyy):", fecha
        };
        int res = JOptionPane.showConfirmDialog(parent, campos, "Agendar Cita", JOptionPane.OK_CANCEL_OPTION);
        if (res == JOptionPane.OK_OPTION) {
            String pacSel = cbPac.getSelectedItem().toString();
            String dni = pacSel.split(" - ")[0].trim();
            String espSel = cbEsp.getSelectedItem().toString();
            String turnoSel = cbTurno.getSelectedItem().toString();
            String medSelRaw = (String) cbMed.getSelectedItem();
            if (medSelRaw == null || medSelRaw.equals("No disponible")) {
                JOptionPane.showMessageDialog(parent, "No hay médico disponible para esa especialidad/turno.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            String nombreMed = medSelRaw.replace(" (Ocupado)", "");
            String fechaStr = fecha.getText().trim();
            String resultado = sistema.agendarCita(dni, espSel, turnoSel, nombreMed, fechaStr);
            JOptionPane.showMessageDialog(parent, resultado);
        }
    }

    private void mostrarListarCitas(Component parent) {
        List<Cita> citas = sistema.listarCitas();
        if (citas.isEmpty()) {
            JOptionPane.showMessageDialog(parent, "No hay citas registradas.");
            return;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < citas.size(); i++) {
            sb.append((i+1) + ". " + citas.get(i).toString() + "\n");
        }
        JTextArea area = new JTextArea(sb.toString());
        area.setEditable(false);
        JScrollPane sp = new JScrollPane(area);
        sp.setPreferredSize(new Dimension(600, 300));
        JOptionPane.showMessageDialog(parent, sp, "Lista de Citas", JOptionPane.INFORMATION_MESSAGE);
    }

    private void mostrarEditarCita(Component parent) {
        List<Cita> citas = sistema.listarCitas();
        if (citas.isEmpty()) { JOptionPane.showMessageDialog(parent, "No hay citas para editar."); return; }
        String[] arr = new String[citas.size()];
        for (int i = 0; i < citas.size(); i++) arr[i] = (i+1) + ". " + citas.get(i).toString();
        JComboBox<String> cb = new JComboBox<>(arr);

        JComboBox<String> cbEstado = new JComboBox<>(new String[]{"Pendiente", "Confirmada", "Cancelada"});
        JTextField fecha = new JTextField();
        JComboBox<String> cbTurno = new JComboBox<>(SistemaCitas.TURNOS);
        Object[] campos = {
                "Seleccione cita:", cb,
                "Nueva fecha (dd/MM/yyyy):", fecha,
                "Nuevo turno:", cbTurno,
                "Nuevo estado:", cbEstado
        };
        int res = JOptionPane.showConfirmDialog(parent, campos, "Editar Cita", JOptionPane.OK_CANCEL_OPTION);
        if (res == JOptionPane.OK_OPTION) {
            int idx = cb.getSelectedIndex();
            Cita seleccion = citas.get(idx);
            String nuevaFecha = fecha.getText().trim().isEmpty() ? seleccion.getFecha() : fecha.getText().trim();
            String nuevoTurno = cbTurno.getSelectedItem().toString();
            String nuevoEstado = cbEstado.getSelectedItem().toString();

            List<Medico> meds = sistema.medicosPorEspecialidadYTurno(seleccion.getMedico().getEspecialidad(), nuevoTurno);
            Medico nuevoMed = null;
            if (!meds.isEmpty()) {

                for (Medico m : meds) if (!m.isOcupado()) { nuevoMed = m; break; }
            }
            sistema.editarCita(seleccion, nuevaFecha, nuevoTurno, nuevoMed, nuevoEstado);
            JOptionPane.showMessageDialog(parent, "Cita actualizada.");
        }
    }

    private void mostrarEliminarCita(Component parent) {
        List<Cita> citas = sistema.listarCitas();
        if (citas.isEmpty()) { JOptionPane.showMessageDialog(parent, "No hay citas para eliminar."); return; }
        String[] arr = new String[citas.size()];
        for (int i = 0; i < citas.size(); i++) arr[i] = (i+1) + ". " + citas.get(i).toString();
        JComboBox<String> cb = new JComboBox<>(arr);
        int res = JOptionPane.showConfirmDialog(parent, cb, "Seleccione cita a eliminar", JOptionPane.OK_CANCEL_OPTION);
        if (res == JOptionPane.OK_OPTION) {
            int idx = cb.getSelectedIndex();
            Cita seleccion = citas.get(idx);
            seleccion.getMedico().setOcupado(false);
            java.util.List<Cita> lista = new java.util.ArrayList<>(citas);
            lista.remove(seleccion);
            boolean ok = sistema.eliminarCita(seleccion);
            JOptionPane.showMessageDialog(parent, ok ? "Cita eliminada." : "Error al eliminar cita (puede necesitar reiniciar).");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MainGUI app = new MainGUI();
            app.sistema.registrarMedico("Dra. Ana Pérez", "Pediatría", SistemaCitas.TURNOS[0]);
            app.sistema.registrarMedico("Dr. Julio Torres", "Cardiología", SistemaCitas.TURNOS[1]);
        });
    }
}