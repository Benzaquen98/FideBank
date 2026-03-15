package FideBank.coleccion;
import FideBank.excepcion.CuentaNoEncontradaException;
import FideBank.modelo.Cliente;
import FideBank.modelo.Cuenta;
import FideBank.modelo.CuentaAhorros;
import FideBank.modelo.CuentaCorriente;
import FideBank.modelo.Empleado;
import FideBank.modelo.Transaccion;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
public class BancoDB {

    private static BancoDB instancia;

    private List<Cliente>              clientes;
    private List<Empleado>             empleados;
    private HashMap<String, Cuenta>    cuentas;
    private List<Transaccion>          transacciones;

    private int contadorCliente = 1;
    private int contadorCuenta  = 1000;

    private BancoDB() {
        clientes      = new ArrayList<>();
        empleados     = new ArrayList<>();
        cuentas       = new HashMap<>();
        transacciones = new ArrayList<>();
        cargarDatosDePrueba();
    }

    public static BancoDB getInstancia() {
        if (instancia == null) instancia = new BancoDB();
        return instancia;
    }

    public void registrarCliente(Cliente c) {
        clientes.add(c);
    }

    public Cliente buscarClientePorCedula(String cedula) throws CuentaNoEncontradaException {
        for (Cliente c : clientes) {
            if (c.getCedula().equals(cedula)) return c;
        }
        throw new CuentaNoEncontradaException("No existe un cliente con cédula: " + cedula);
    }

    public List<Cliente> getClientes() { return clientes; }


    public void registrarCuenta(Cuenta cuenta) {
        cuentas.put(cuenta.getNumeroCuenta(), cuenta);
    }

    public Cuenta buscarCuenta(String numeroCuenta) throws CuentaNoEncontradaException {
        Cuenta c = cuentas.get(numeroCuenta); // O(1) gracias a HashMap
        if (c == null)
            throw new CuentaNoEncontradaException("Cuenta no encontrada: " + numeroCuenta);
        return c;
    }

    public void registrarTransaccion(Transaccion t) {
        transacciones.add(0, t);
    }

    public List<Transaccion> getTransacciones() { return transacciones; }

    public String generarNumeroCuenta() {
        return "FB-" + (contadorCuenta++);
    }

    public int generarIdCliente() {
        return contadorCliente++;
    }

    private void cargarDatosDePrueba() {
        Cliente c1 = new Cliente(generarIdCliente(), "Ana García", "1-1111-1111",
                "8888-0001", "ana@mail.com", 1234);
        CuentaAhorros ca1 = new CuentaAhorros(generarNumeroCuenta(), 500000, "CRC", 0.035);
        CuentaCorriente cc1 = new CuentaCorriente(generarNumeroCuenta(), 150000, "CRC", 50000, 3000);
        c1.agregarCuenta(ca1);
        c1.agregarCuenta(cc1);
        registrarCliente(c1);
        registrarCuenta(ca1);
        registrarCuenta(cc1);

        Cliente c2 = new Cliente(generarIdCliente(), "Carlos Mora", "2-2222-2222",
                "8888-0002", "carlos@mail.com", 5678);
        CuentaAhorros ca2 = new CuentaAhorros(generarNumeroCuenta(), 200000, "CRC", 0.035);
        c2.agregarCuenta(ca2);
        registrarCliente(c2);
        registrarCuenta(ca2);
    }
}