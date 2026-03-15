package FideBank.modelo;
import FideBank.excepcion.FondosInsuficientesException;
import FideBank.excepcion.FondosInsuficientesException;
public class Transferencia extends Transaccion {
    private Cuenta cuentaOrigen;
    private Cuenta cuentaDestino;
    private String concepto;
    public Transferencia(double monto, Cuenta cuentaOrigen,
                         Cuenta cuentaDestino, String concepto) {
        super(monto, "TRANSFERENCIA");
        this.cuentaOrigen  = cuentaOrigen;
        this.cuentaDestino = cuentaDestino;
        this.concepto      = concepto;
    }
    @Override
    public void ejecutar() throws FondosInsuficientesException {
        cuentaOrigen.validarFondos(getMonto());
        cuentaOrigen.actualizarSaldo(-getMonto());
        cuentaDestino.actualizarSaldo(getMonto());
        cuentaOrigen.agregarTransaccion(this);
        cuentaDestino.agregarTransaccion(this);
    }
    @Override
    public String generarComprobante() {
        return "========== FIDEBANK ==========\n" +
               "     COMPROBANTE DE TRANSFERENCIA\n" +
               "------------------------------\n" +
               "ID Transacción : " + getIdTransaccion() + "\n" +
               "Fecha          : " + getFechaFormateada() + "\n" +
               "Cuenta origen  : " + cuentaOrigen.getNumeroCuenta() + "\n" +
               "Cuenta destino : " + cuentaDestino.getNumeroCuenta() + "\n" +
               "Concepto       : " + concepto + "\n" +
               "Monto          : " + getMonto() + " " + cuentaOrigen.getMoneda() + "\n" +
               "Saldo origen   : " + cuentaOrigen.consultarSaldo() + " " + cuentaOrigen.getMoneda() + "\n" +
               "Estado         : " + getEstado() + "\n" +
               "==============================\n" +
               "     Gracias por su preferencia";
    }

    public Cuenta getCuentaOrigen()  { return cuentaOrigen; }
    public Cuenta getCuentaDestino() { return cuentaDestino; }
    public String getConcepto()      { return concepto; }
}