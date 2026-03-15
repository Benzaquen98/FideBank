package FideBank.vista;
import FideBank.excepcion.BancoException;
import FideBank.modelo.Cliente;
import FideBank.modelo.Cuenta;
import FideBank.servicio.ServicioCliente;
import javax.swing.*;
import java.awt.*;
public class VentanaRetiro extends JFrame {
    private String numeroCuenta;
    private Cliente cliente;
    private JTextField campoMonto;
    private JLabel lblSaldo;
    private JLabel lblMensaje;
    public VentanaRetiro(String numeroCuenta, Cliente cliente) {
        this.numeroCuenta = numeroCuenta;
        this.cliente      = cliente;
        setTitle("FideBank — Retiro");
        setSize(380, 280);
        setLocationRelativeTo(null);
        setResizable(false);
        construirUI();
    }
    private void construirUI() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(30, 60, 90));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 10, 8, 10);
        gbc.fill   = GridBagConstraints.HORIZONTAL;
        JLabel titulo = new JLabel("RETIRO", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 20));
        titulo.setForeground(Color.WHITE);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panel.add(titulo, gbc);
        String saldoTexto = "N/D";
        try {
            Cuenta c = cliente.buscarCuenta(numeroCuenta);
            saldoTexto = String.format("%.2f %s", c.consultarSaldo(), c.getMoneda());
        } catch (BancoException ignored) {}

        lblSaldo = new JLabel("Saldo disponible: " + saldoTexto, SwingConstants.CENTER);
        lblSaldo.setForeground(new Color(180, 220, 255));
        gbc.gridy = 1;
        panel.add(lblSaldo, gbc);
        gbc.gridy = 2; gbc.gridwidth = 1;
        panel.add(etiqueta("Monto a retirar:"), gbc);
        gbc.gridx = 1;
        campoMonto = new JTextField(12);
        panel.add(campoMonto, gbc);
        lblMensaje = new JLabel(" ", SwingConstants.CENTER);
        lblMensaje.setForeground(new Color(255, 100, 100));
        lblMensaje.setFont(new Font("Arial", Font.PLAIN, 11));
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        panel.add(lblMensaje, gbc);
        JPanel botones = new JPanel(new FlowLayout());
        botones.setBackground(new Color(30, 60, 90));
        JButton btnRetirar  = new JButton("RETIRAR");
        JButton btnCancelar = new JButton("CANCELAR");
        btnRetirar.setBackground(new Color(178, 34, 34));
        btnRetirar.setForeground(Color.WHITE);
        btnCancelar.setBackground(new Color(90, 90, 90));
        btnCancelar.setForeground(Color.WHITE);
        botones.add(btnRetirar);
        botones.add(btnCancelar);
        gbc.gridy = 4;
        panel.add(botones, gbc);
        btnRetirar.addActionListener(e -> realizarRetiro());
        btnCancelar.addActionListener(e -> dispose());
        add(panel);
    }
    private void realizarRetiro() {
        try {
            double monto = Double.parseDouble(campoMonto.getText().trim());
            if (monto <= 0) { lblMensaje.setText("El monto debe ser mayor a 0."); return; }
            ServicioCliente servicio = new ServicioCliente();
            servicio.retirar(numeroCuenta, monto);
            String comprobante = servicio.obtenerUltimoComprobante(numeroCuenta);
            dispose();
            new VentanaComprobante(comprobante).setVisible(true);
        } catch (NumberFormatException ex) {
            lblMensaje.setText("Ingrese un monto numérico válido.");
        } catch (BancoException ex) {
            lblMensaje.setText("<html><center>" + ex.getMessage() + "</center></html>");
        }
    }
    private JLabel etiqueta(String texto) {
        JLabel lbl = new JLabel(texto, SwingConstants.RIGHT);
        lbl.setForeground(Color.WHITE);
        lbl.setFont(new Font("Arial", Font.PLAIN, 13));
        return lbl;
    }
}
