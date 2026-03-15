package FideBank.modelo;
public class CuentaCorriente extends Cuenta {
    private double limiteDescubierto;
    private double cargoMantenimiento;
    public CuentaCorriente(String numeroCuenta, double saldoInicial,
                           String moneda, double limiteDescubierto,
                           double cargoMantenimiento) {
        super(numeroCuenta, saldoInicial, moneda);
        this.limiteDescubierto   = limiteDescubierto;
        this.cargoMantenimiento  = cargoMantenimiento;
    }
    @Override
    public double calcularInteres() { return 0; }
    @Override
    public boolean tieneFondos(double monto) {
        return (consultarSaldo() + limiteDescubierto) >= monto;
    }
    @Override
    public String getTipoCuenta() { return "Corriente"; }
    public double getLimiteDescubierto()  { return limiteDescubierto; }
    public double getCargoMantenimiento() { return cargoMantenimiento; }
}
