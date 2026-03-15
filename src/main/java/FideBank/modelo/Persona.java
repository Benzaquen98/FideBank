package FideBank.modelo;

public abstract class Persona {

    private int idPersona;
    private String nombre;
    private String cedula;
    private String telefono;
    private String correo;

    public Persona(int idPersona, String nombre, String cedula, 
                   String telefono, String correo) {
        this.idPersona = idPersona;
        this.nombre    = nombre;
        this.cedula    = cedula;
        this.telefono  = telefono;
        this.correo    = correo;
    }

    public abstract String getTipo();

    public int    getIdPersona()  { return idPersona; }
    public String getNombre()     { return nombre; }
    public String getCedula()     { return cedula; }
    public String getTelefono()   { return telefono; }
    public String getCorreo()     { return correo; }

    public void setNombre(String nombre)     { this.nombre    = nombre; }
    public void setTelefono(String telefono) { this.telefono  = telefono; }
    public void setCorreo(String correo)     { this.correo    = correo; }

    @Override
    public String toString() {
        return "[" + getTipo() + "] " + nombre + " | Cedula: " + cedula;
    }
}