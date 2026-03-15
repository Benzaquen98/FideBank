package FideBank.excepcion;
public class FondosInsuficientesException extends BancoException {
    public FondosInsuficientesException(String mensaje) { super(mensaje); }
}