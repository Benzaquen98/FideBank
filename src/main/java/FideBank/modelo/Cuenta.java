package FideBank.modelo;
import FideBank.excepcion.FondosInsuficientesException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public abstract class Cuenta {

    private String numeroCuenta;
    private double saldo;
    private String moneda;
    private Date fechaApertura;
    private boolean activa;
    private List<Transaccion> historial;

    public Cuenta(String numeroCuenta, double saldoInicial, String moneda) {
        this.numeroCuenta  = numeroCuenta;
        this.saldo         = saldoInicial;
        this.moneda        = moneda;
        this.fechaApertura = new Date();
        this.activa        = true;
        this.historial     = new ArrayList<>();
    }

    public abstract double calcularInteres();
    public abstract String getTipoCuenta();

    public double consultarSaldo() {
        return saldo;
    }

    public void actualizarSaldo(double monto) {
        this.saldo += monto;
    }

    public boolean tieneFondos(double monto) {
        return saldo >= monto;
    }

    public void validarFondos(double monto) throws FondosInsuficientesException {
        if (!tieneFondos(monto)) {
            throw new FondosInsuficientesException(
                "Fondos insuficientes. Saldo disponible: " + saldo + " " + moneda +
                ". Monto solicitado: " + monto + " " + moneda
            );
        }
    }

    public void agregarTransaccion(Transaccion t) {
        historial.add(0, t);
    }

    public String getNumeroCuenta() { return numeroCuenta; }
    public String getMoneda()       { return moneda; }
    public Date getFechaApertura()  { return fechaApertura; }
    public boolean isActiva()       { return activa; }
    public List<Transaccion> getHistorial() { return historial; }

    @Override
    public String toString() {
        return getTipoCuenta() + " [" + numeroCuenta + "] Saldo: " + saldo + " " + moneda;
    }
}
