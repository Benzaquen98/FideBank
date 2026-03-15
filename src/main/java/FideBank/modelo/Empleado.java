package FideBank.modelo;
public class Empleado extends Persona {
    private String cargo;
    private String idEmpleado;
    private String sucursal;

    public Empleado(int idPersona, String nombre, String cedula,
                    String telefono, String correo,
                    String cargo, String idEmpleado, String sucursal) {
        super(idPersona, nombre, cedula, telefono, correo);
        this.cargo      = cargo;
        this.idEmpleado = idEmpleado;
        this.sucursal   = sucursal;
    }
    @Override
    public String getTipo() { return "Empleado"; }
    public String getCargo()      { return cargo; }
    public String getIdEmpleado() { return idEmpleado; }
    public String getSucursal()   { return sucursal; }
}
