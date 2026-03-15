package FideBank.vista;
import FideBank.modelo.Cliente;
import FideBank.modelo.Cuenta;
import javax.swing.*;
import java.awt.*;
public class VentanaMenu extends JFrame {
    private Cliente clienteActual;
    public VentanaMenu(Cliente cliente) {
        this.clienteActual = cliente;
        setTitle("FideBank — Menú Principal");
        setSize(420, 380);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        construirUI();
    }
    private void construirUI() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(30, 60, 90));
        JLabel bienvenida = new JLabel(
            "<html><center>Bienvenido/a,<br><b>" + clienteActual.getNombre() + "</b></center></html>",
            SwingConstants.CENTER);
        bienvenida.setForeground(Color.WHITE);
        bienvenida.setFont(new Font("Arial", Font.PLAIN, 14));
        bienvenida.setBorder(BorderFactory.createEmptyBorder(20, 10, 10, 10));
        panel.add(bienvenida, BorderLayout.NORTH);
        JPanel grid = new JPanel(new GridLayout(3, 2, 12, 12));
        grid.setBackground(new Color(30, 60, 90));
        grid.setBorder(BorderFactory.createEmptyBorder(10, 30, 10, 30));
        JButton btnDeposito      = boton("DEPÓSITO",      new Color(46, 139, 87));
        JButton btnRetiro        = boton("RETIRO",         new Color(178, 34, 34));
        JButton btnTransferencia = boton("TRANSFERENCIA",  new Color(70, 130, 180));
        JButton btnHistorial     = boton("HISTORIAL",      new Color(100, 100, 160));
        JButton btnSaldo         = boton("CONSULTAR SALDO",new Color(80, 120, 80));
        JButton btnSalir         = boton("SALIR",          new Color(90, 90, 90));
        grid.add(btnDeposito);
        grid.add(btnRetiro);
        grid.add(btnTransferencia);
        grid.add(btnHistorial);
        grid.add(btnSaldo);
        grid.add(btnSalir);
        panel.add(grid, BorderLayout.CENTER);
        JPanel sur = new JPanel(new FlowLayout());
        sur.setBackground(new Color(30, 60, 90));
        JLabel lblCuenta = new JLabel("Cuenta activa:");
        lblCuenta.setForeground(Color.WHITE);
        JComboBox<String> comboCuentas = new JComboBox<>();
        for (Cuenta c : clienteActual.getCuentas()) {
            comboCuentas.addItem(c.getNumeroCuenta() + " [" + c.getTipoCuenta() + "]");
        }
        sur.add(lblCuenta);
        sur.add(comboCuentas);
        panel.add(sur, BorderLayout.SOUTH);
        btnDeposito.addActionListener(e -> {
            String seleccion = (String) comboCuentas.getSelectedItem();
            String numCuenta = seleccion.split(" ")[0];
            new VentanaDeposito(numCuenta, clienteActual).setVisible(true);
        });
        btnRetiro.addActionListener(e -> {
            String seleccion = (String) comboCuentas.getSelectedItem();
            String numCuenta = seleccion.split(" ")[0];
            new VentanaRetiro(numCuenta, clienteActual).setVisible(true);
        });
        btnTransferencia.addActionListener(e -> {
            String seleccion = (String) comboCuentas.getSelectedItem();
            String numCuenta = seleccion.split(" ")[0];
            new VentanaTransferencia(numCuenta, clienteActual).setVisible(true);
        });
        btnHistorial.addActionListener(e -> {
            String seleccion = (String) comboCuentas.getSelectedItem();
            String numCuenta = seleccion.split(" ")[0];
            new VentanaHistorial(numCuenta).setVisible(true);
        });
        btnSaldo.addActionListener(e -> {
            String seleccion = (String) comboCuentas.getSelectedItem();
            String numCuenta = seleccion.split(" ")[0];
            try {
                Cuenta c = clienteActual.buscarCuenta(numCuenta);
                JOptionPane.showMessageDialog(this,
                    "Saldo disponible: " + c.consultarSaldo() + " " + c.getMoneda(),
                    "Consulta de Saldo", JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        btnSalir.addActionListener(e -> {
            dispose();
            new VentanaLogin().setVisible(true);
        });
        add(panel);
    }
    private JButton boton(String texto, Color color) {
        JButton btn = new JButton(texto);
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Arial", Font.BOLD, 12));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(10, 5, 10, 5));
        return btn;
    }
}