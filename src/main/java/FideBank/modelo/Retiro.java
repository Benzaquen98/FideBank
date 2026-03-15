package FideBank.modelo;
import FideBank.excepcion.FondosInsuficientesException;
import FideBank.modelo.Cuenta;
public class Retiro extends Transaccion {
    private Cuenta cuentaOrigen;
    public Retiro(double monto, Cuenta cuentaOrigen) {
        super(monto, "RETIRO");
        this.cuentaOrigen = cuentaOrigen;
    }
    @Override
    public void ejecutar() throws FondosInsuficientesException {
        cuentaOrigen.validarFondos(getMonto());
        cuentaOrigen.actualizarSaldo(-getMonto());
        cuentaOrigen.agregarTransaccion(this);
    }
    @Override
    public String generarComprobante() {
        return "========== FIDEBANK ==========\n" +
               "        COMPROBANTE DE RETIRO\n" +
               "------------------------------\n" +
               "ID Transacción : " + getIdTransaccion() + "\n" +
               "Fecha          : " + getFechaFormateada() + "\n" +
               "Cuenta origen  : " + cuentaOrigen.getNumeroCuenta() + "\n" +
               "Monto retirado : " + getMonto() + " " + cuentaOrigen.getMoneda() + "\n" +
               "Saldo restante : " + cuentaOrigen.consultarSaldo() + " " + cuentaOrigen.getMoneda() + "\n" +
               "Estado         : " + getEstado() + "\n" +
               "==============================\n" +
               "     Gracias por su preferencia";
    }
    public Cuenta getCuentaOrigen() { return cuentaOrigen; }
}