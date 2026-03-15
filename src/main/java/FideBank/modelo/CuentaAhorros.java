package FideBank.modelo;
public class CuentaAhorros extends Cuenta {
    private double tasaInteres;
    public CuentaAhorros(String numeroCuenta, double saldoInicial,
                         String moneda, double tasaInteres) {
        super(numeroCuenta, saldoInicial, moneda);
        this.tasaInteres = tasaInteres;
    }
    @Override
    public double calcularInteres() {
        return consultarSaldo() * tasaInteres;
    }
    @Override
    public boolean tieneFondos(double monto) {
        return consultarSaldo() >= monto;
    }
    @Override
    public String getTipoCuenta() { return "Ahorros"; }
    public double getTasaInteres() { return tasaInteres; }
}
