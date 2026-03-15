package FideBank.modelo;
import FideBank.excepcion.CuentaNoEncontradaException;
import FideBank.excepcion.PinInvalidoException;
import java.util.ArrayList;
import java.util.List;
public class Cliente extends Persona {

    private int pin;
    private boolean activo;
    private int intentosFallidos;
    private static final int MAX_INTENTOS = 3;
    private List<Cuenta> cuentas;

    public Cliente(int idPersona, String nombre, String cedula,
                   String telefono, String correo, int pin) {
        super(idPersona, nombre, cedula, telefono, correo);
        this.pin = pin;
        this.activo = true;
        this.intentosFallidos = 0;
        this.cuentas = new ArrayList<>();
    }

    public void validarPin(int pinIngresado) throws PinInvalidoException {
        if (!activo) {
            throw new PinInvalidoException("Cuenta bloqueada por exceso de intentos fallidos.");
        }
        if (this.pin != pinIngresado) {
            intentosFallidos++;
            int restantes = MAX_INTENTOS - intentosFallidos;
            if (intentosFallidos >= MAX_INTENTOS) {
                activo = false;
                throw new PinInvalidoException("PIN incorrecto. Cuenta bloqueada por seguridad.");
            }
            throw new PinInvalidoException("PIN incorrecto. Intentos restantes: " + restantes);
        }
        intentosFallidos = 0;
    }

    public void agregarCuenta(Cuenta cuenta) {
        cuentas.add(cuenta);
    }

    public Cuenta buscarCuenta(String numeroCuenta) throws CuentaNoEncontradaException {
        for (Cuenta c : cuentas) {
            if (c.getNumeroCuenta().equals(numeroCuenta)) {
                return c;
            }
        }
        throw new CuentaNoEncontradaException("Cuenta " + numeroCuenta + " no encontrada para este cliente.");
    }

    @Override
    public String getTipo() { return "Cliente"; }

    public List<Cuenta> getCuentas()     { return cuentas; }
    public boolean isActivo()            { return activo; }
    public int getIntentosFallidos()     { return intentosFallidos; }
}
