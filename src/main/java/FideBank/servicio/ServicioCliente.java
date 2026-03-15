package FideBank.servicio;
import FideBank.coleccion.BancoDB;
import FideBank.excepcion.BancoException;
import FideBank.modelo.*;
import java.util.List;
public class ServicioCliente implements ServicioBancario {
    private BancoDB db;
    public ServicioCliente() {
        this.db = BancoDB.getInstancia();
    }
    @Override
    public void depositar(String numeroCuenta, double monto, String medio) throws BancoException {
        Cuenta cuenta = db.buscarCuenta(numeroCuenta);
        Deposito dep  = new Deposito(monto, cuenta, medio);
        dep.ejecutar();
        db.registrarTransaccion(dep);
    }
    @Override
    public void retirar(String numeroCuenta, double monto) throws BancoException {
        Cuenta cuenta = db.buscarCuenta(numeroCuenta);
        Retiro ret    = new Retiro(monto, cuenta);
        ret.ejecutar();
        db.registrarTransaccion(ret);
    }
    @Override
    public void transferir(String numOrigen, String numDestino,
                           double monto, String concepto) throws BancoException {
        Cuenta origen  = db.buscarCuenta(numOrigen);
        Cuenta destino = db.buscarCuenta(numDestino);
        Transferencia tf = new Transferencia(monto, origen, destino, concepto);
        tf.ejecutar();
        db.registrarTransaccion(tf);
    }
    @Override
    public List<Transaccion> consultarHistorial(String numeroCuenta) throws BancoException {
        Cuenta cuenta = db.buscarCuenta(numeroCuenta);
        return cuenta.getHistorial();
    }
    @Override
    public double consultarSaldo(String numeroCuenta) throws BancoException {
        return db.buscarCuenta(numeroCuenta).consultarSaldo();
    }
      public String obtenerUltimoComprobante(String numeroCuenta) throws BancoException {
        List<Transaccion> historial = consultarHistorial(numeroCuenta);
        if (historial.isEmpty()) return "Sin transacciones registradas.";
        return historial.get(0).generarComprobante();
    }
}
