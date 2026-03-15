package FideBank.servicio;
import FideBank.coleccion.BancoDB;
import FideBank.excepcion.BancoException;
import FideBank.excepcion.PinInvalidoException;
import FideBank.modelo.Cliente;
public class Autenticacion {
    private BancoDB db;
    public Autenticacion() {
        this.db = BancoDB.getInstancia();
    }
    public Cliente autenticar(String cedula, int pin) throws BancoException {
        Cliente cliente = db.buscarClientePorCedula(cedula);
        cliente.validarPin(pin);
        return cliente;
    }
}
