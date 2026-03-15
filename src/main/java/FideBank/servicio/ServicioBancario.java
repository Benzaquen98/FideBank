package FideBank.servicio;
import FideBank.excepcion.BancoException;
import FideBank.modelo.Transaccion;
import java.util.List;
public interface ServicioBancario {
    void depositar(String numeroCuenta, double monto, String medio) throws BancoException;
    void retirar(String numeroCuenta, double monto) throws BancoException;
    void transferir(String cuentaOrigen, String cuentaDestino, double monto, String concepto) throws BancoException;
    List<Transaccion> consultarHistorial(String numeroCuenta) throws BancoException;
    double consultarSaldo(String numeroCuenta) throws BancoException;
}
