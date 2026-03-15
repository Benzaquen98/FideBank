package FideBank.vista;
import FideBank.excepcion.BancoException;
import FideBank.modelo.Cliente;
import FideBank.servicio.ServicioCliente;
import javax.swing.*;
import java.awt.*;
public class VentanaTransferencia extends JFrame {
    private String numeroCuentaOrigen;
    private Cliente cliente;
    private JTextField campoCuentaDestino;
    private JTextField campoMonto;
    private JTextField campoConcepto;
    private JLabel lblMensaje;
    public VentanaTransferencia(String numeroCuentaOrigen, Cliente cliente) {
        this.numeroCuentaOrigen = numeroCuentaOrigen;
        this.cliente            = cliente;
        setTitle("FideBank — Transferencia");
        setSize(420, 340);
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

        JLabel titulo = new JLabel("TRANSFERENCIA", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 20));
        titulo.setForeground(Color.WHITE);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panel.add(titulo, gbc);

        JLabel lblOrigen = new JLabel("Cuenta origen: " + numeroCuentaOrigen, SwingConstants.CENTER);
        lblOrigen.setForeground(new Color(180, 220, 255));
        gbc.gridy = 1;
        panel.add(lblOrigen, gbc);

        gbc.gridy = 2; gbc.gridwidth = 1;
        panel.add(etiqueta("Cuenta destino:"), gbc);
        gbc.gridx = 1;
        campoCuentaDestino = new JTextField(12);
        panel.add(campoCuentaDestino, gbc);

        gbc.gridx = 0; gbc.gridy = 3;
        panel.add(etiqueta("Monto:"), gbc);
        gbc.gridx = 1;
        campoMonto = new JTextField(12);
        panel.add(campoMonto, gbc);

        gbc.gridx = 0; gbc.gridy = 4;
        panel.add(etiqueta("Concepto:"), gbc);
        gbc.gridx = 1;
        campoConcepto = new JTextField(12);
        panel.add(campoConcepto, gbc);
        
        lblMensaje = new JLabel(" ", SwingConstants.CENTER);
        lblMensaje.setForeground(new Color(255, 100, 100));
        lblMensaje.setFont(new Font("Arial", Font.PLAIN, 11));
        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 2;
        panel.add(lblMensaje, gbc);

        JPanel botones = new JPanel(new FlowLayout());
        botones.setBackground(new Color(30, 60, 90));
        JButton btnTransferir = new JButton("TRANSFERIR");
        JButton btnCancelar   = new JButton("CANCELAR");
        btnTransferir.setBackground(new Color(70, 130, 180));
        btnTransferir.setForeground(Color.WHITE);
        btnCancelar.setBackground(new Color(90, 90, 90));
        btnCancelar.setForeground(Color.WHITE);
        botones.add(btnTransferir);
        botones.add(btnCancelar);
        gbc.gridy = 6;
        panel.add(botones, gbc);

        btnTransferir.addActionListener(e -> realizarTransferencia());
        btnCancelar.addActionListener(e -> dispose());
        add(panel);
    }
    private void realizarTransferencia() {
        try {
            String destino  = campoCuentaDestino.getText().trim();
            double monto    = Double.parseDouble(campoMonto.getText().trim());
            String concepto = campoConcepto.getText().trim();

            if (destino.isEmpty()) { lblMensaje.setText("Ingrese la cuenta destino."); return; }
            if (monto <= 0)        { lblMensaje.setText("El monto debe ser mayor a 0."); return; }
            if (concepto.isEmpty()) concepto = "Transferencia";
            ServicioCliente servicio = new ServicioCliente();
            servicio.transferir(numeroCuentaOrigen, destino, monto, concepto);
            String comprobante = servicio.obtenerUltimoComprobante(numeroCuentaOrigen);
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