package PROYECTO;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        SistemaCitas sistema = new SistemaCitas();
        Scanner sc = new Scanner(System.in);
        int op;

        do {
            System.out.println("\n=== SISTEMA POLICLÍNICO SALUD VIDA ===");
            System.out.println("1. Registrar paciente");
            System.out.println("2. Registrar médico");
            System.out.println("3. Agendar cita");
            System.out.println("4. Listar citas");
            System.out.println("5. Editar cita");
            System.out.println("6. Eliminar cita");
            System.out.println("7. Salir");
            System.out.print("Seleccione una opción: ");
            op = sc.nextInt(); sc.nextLine();

            switch (op) {
                case 1:
                    System.out.print("Nombre: "); String nombre = sc.nextLine();
                    System.out.print("DNI: "); String dni = sc.nextLine();
                    System.out.print("Correo: "); String correo = sc.nextLine();
                    System.out.print("Teléfono: "); String tel = sc.nextLine();
                    try {
                        sistema.registrarPaciente(nombre, dni, correo, tel);
                        System.out.println("Paciente registrado.");
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case 2:
                    System.out.print("Nombre médico: "); String nmed = sc.nextLine();
                    System.out.print("Especialidad: "); String esp = sc.nextLine();
                    System.out.println("Turnos disponibles:");
                    for (int i = 0; i < SistemaCitas.TURNOS.length; i++) System.out.println((i+1) + ". " + SistemaCitas.TURNOS[i]);
                    System.out.print("Seleccione turno (número): "); int t = sc.nextInt(); sc.nextLine();
                    String turno = SistemaCitas.TURNOS[Math.max(0, Math.min(t-1, SistemaCitas.TURNOS.length-1))];
                    sistema.registrarMedico(nmed, esp, turno);
                    System.out.println("Médico registrado.");
                    break;
                case 3:
                    System.out.print("DNI paciente: "); String dp = sc.nextLine();
                    List<String> especialidades = sistema.obtenerEspecialidades();
                    if (especialidades.isEmpty()) { System.out.println("No hay médicos registrados."); break; }
                    System.out.println("Especialidades:");
                    for (int i = 0; i < especialidades.size(); i++) System.out.println((i+1) + ". " + especialidades.get(i));
                    System.out.print("Seleccione especialidad (número): "); int ie = sc.nextInt(); sc.nextLine();
                    String especialidad = especialidades.get(Math.max(0, Math.min(ie-1, especialidades.size()-1)));

                    System.out.println("Turnos:");
                    for (int i = 0; i < SistemaCitas.TURNOS.length; i++) System.out.println((i+1) + ". " + SistemaCitas.TURNOS[i]);
                    System.out.print("Seleccione turno (número): "); int it = sc.nextInt(); sc.nextLine();
                    String turnoSel = SistemaCitas.TURNOS[Math.max(0, Math.min(it-1, SistemaCitas.TURNOS.length-1))];

                    List<Medico> medDisp = sistema.medicosPorEspecialidadYTurno(especialidad, turnoSel);
                    if (medDisp.isEmpty()) { System.out.println("No hay médicos disponibles para esa especialidad/turno."); break; }
                    System.out.println("Médicos disponibles:");
                    for (int i = 0; i < medDisp.size(); i++) System.out.println((i+1) + ". " + medDisp.get(i).getNombre());
                    System.out.print("Seleccione médico (número): "); int im = sc.nextInt(); sc.nextLine();
                    String nombreMed = medDisp.get(Math.max(0, Math.min(im-1, medDisp.size()-1))).getNombre();

                    System.out.print("Fecha (dd/MM/yyyy): "); String fecha = sc.nextLine();
                    String resultado = sistema.agendarCita(dp, especialidad, turnoSel, nombreMed, fecha);
                    System.out.println(resultado);
                    break;
                case 4:
                    List<Cita> citas = sistema.listarCitas();
                    if (citas.isEmpty()) { System.out.println("No hay citas."); break; }
                    for (int i = 0; i < citas.size(); i++) System.out.println((i+1) + ". " + citas.get(i));
                    break;
                case 5:
                    System.out.println("Editar (desde consola no implementado completo). Usa GUI para editar.");
                    break;
                case 6:
                    System.out.println("Eliminar (desde consola no implementado completo). Usa GUI para eliminar.");
                    break;
                case 7:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        } while (op != 7);

        sc.close();
    }
}
