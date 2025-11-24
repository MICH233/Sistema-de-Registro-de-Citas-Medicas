package PROYECTO;

public class Paciente {
    private String nombre;
    private String dni;
    private String correo;
    private String telefono;
    private PilaHistorial historial =new PilaHistorial();
    //Constructor
    public Paciente(String nombre, String dni, String correo, String telefono) {
        this.nombre = nombre;
        this.dni = dni;
        this.correo = correo;
        this.telefono = telefono;
    }

    public String getNombre() {return nombre;}
    public String getDni() {return dni;}
    public String getCorreo() {return correo;}
    public String getTelefono() {return telefono;}
    public PilaHistorial getHistorial() {return historial;}

    @Override
    public String toString() {
        return nombre + " (DNI: " + dni + ")";
    }
}
