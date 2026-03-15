package FideBank.modelo;
import FideBank.excepcion.BancoException;
import java.text.SimpleDateFormat;
import java.util.Date;
public abstract class Transaccion {
    private static int contadorId = 1;
    private int idTransaccion;
    private Date fecha;
    private double monto;
    private String tipo;
    private String estado;
    public Transaccion(double monto, String tipo) {
        this.idTransaccion = contadorId++;
        this.fecha         = new Date();
        this.monto         = monto;
        this.tipo          = tipo;
        this.estado        = "EXITOSA";
    }
    public abstract String generarComprobante();
    public abstract void ejecutar() throws BancoException;
    public String getFechaFormateada() {
        return new SimpleDateFormat("dd/MM/yyyy HH:mm:ss").format(fecha);
    }
    public void marcarFallida() { this.estado = "FALLIDA"; }
    public int    getIdTransaccion() { return idTransaccion; }
    public Date   getFecha()         { return fecha; }
    public double getMonto()         { return monto; }
    public String getTipo()          { return tipo; }
    public String getEstado()        { return estado; }
}
