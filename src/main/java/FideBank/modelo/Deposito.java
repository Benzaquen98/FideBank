package FideBank.modelo;
public class Deposito extends Transaccion {
    private Cuenta cuentaDestino;
    private String medioDeposito;
    public Deposito(double monto, Cuenta cuentaDestino, String medioDeposito) {
        super(monto, "DEPOSITO");
        this.cuentaDestino = cuentaDestino;
        this.medioDeposito = medioDeposito;
    }
    @Override
    public void ejecutar() {
        cuentaDestino.actualizarSaldo(getMonto());
        cuentaDestino.agregarTransaccion(this);
    }
    @Override
    public String generarComprobante() {
        return "========== FIDEBANK ==========\n" +
               "        COMPROBANTE DE DEPÓSITO\n" +
               "------------------------------\n" +
               "ID Transacción : " + getIdTransaccion() + "\n" +
               "Fecha          : " + getFechaFormateada() + "\n" +
               "Cuenta destino : " + cuentaDestino.getNumeroCuenta() + "\n" +
               "Medio          : " + medioDeposito + "\n" +
               "Monto          : " + getMonto() + " " + cuentaDestino.getMoneda() + "\n" +
               "Nuevo saldo    : " + cuentaDestino.consultarSaldo() + " " + cuentaDestino.getMoneda() + "\n" +
               "Estado         : " + getEstado() + "\n" +
               "==============================\n" +
               "     Gracias por su preferencia";
    }
    public Cuenta getCuentaDestino() { return cuentaDestino; }
}