package FideBank.vista;

import FideBank.excepcion.BancoException;
import FideBank.modelo.Cliente;
import FideBank.servicio.ServicioCliente;
import javax.swing.*;
import java.awt.*;
public class VentanaDeposito extends JFrame {
    private String numeroCuenta;
    private Cliente cliente;
    private JTextField campoMonto;
    private JComboBox<String> comboMedio;
    private JLabel lblMensaje;
    public VentanaDeposito(String numeroCuenta, Cliente cliente) {
        this.numeroCuenta = numeroCuenta;
        this.cliente      = cliente;
        setTitle("FideBank — Depósito");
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

        JLabel titulo = new JLabel("DEPÓSITO", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 20));
        titulo.setForeground(Color.WHITE);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panel.add(titulo, gbc);

        JLabel lblCuenta = new JLabel("Cuenta: " + numeroCuenta, SwingConstants.CENTER);
        lblCuenta.setForeground(new Color(180, 220, 255));
        gbc.gridy = 1;
        panel.add(lblCuenta, gbc);

        gbc.gridy = 2; gbc.gridwidth = 1;
        panel.add(etiqueta("Monto:"), gbc);
        gbc.gridx = 1;
        campoMonto = new JTextField(12);
        panel.add(campoMonto, gbc);

        gbc.gridx = 0; gbc.gridy = 3;
        panel.add(etiqueta("Medio:"), gbc);
        gbc.gridx = 1;
        comboMedio = new JComboBox<>(new String[]{"EFECTIVO", "CHEQUE"});
        panel.add(comboMedio, gbc);

        lblMensaje = new JLabel(" ", SwingConstants.CENTER);
        lblMensaje.setForeground(new Color(255, 100, 100));
        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
        panel.add(lblMensaje, gbc);
        
        JPanel botones = new JPanel(new FlowLayout());
        botones.setBackground(new Color(30, 60, 90));
        JButton btnDepositar = new JButton("DEPOSITAR");
        JButton btnCancelar  = new JButton("CANCELAR");
        btnDepositar.setBackground(new Color(46, 139, 87));
        btnDepositar.setForeground(Color.WHITE);
        btnCancelar.setBackground(new Color(90, 90, 90));
        btnCancelar.setForeground(Color.WHITE);
        botones.add(btnDepositar);
        botones.add(btnCancelar);
        gbc.gridy = 5;
        panel.add(botones, gbc);

        btnDepositar.addActionListener(e -> realizarDeposito());
        btnCancelar.addActionListener(e -> dispose());

        add(panel);
    }
    private void realizarDeposito() {
        try {
            double monto = Double.parseDouble(campoMonto.getText().trim());
            if (monto <= 0) { lblMensaje.setText("El monto debe ser mayor a 0."); return; }

            String medio = (String) comboMedio.getSelectedItem();
            ServicioCliente servicio = new ServicioCliente();
            servicio.depositar(numeroCuenta, monto, medio);

            String comprobante = servicio.obtenerUltimoComprobante(numeroCuenta);
            dispose();
            new VentanaComprobante(comprobante).setVisible(true);

        } catch (NumberFormatException ex) {
            lblMensaje.setText("Ingrese un monto numérico válido.");
        } catch (BancoException ex) {
            lblMensaje.setText(ex.getMessage());
        }
    }
    private JLabel etiqueta(String texto) {
        JLabel lbl = new JLabel(texto, SwingConstants.RIGHT);
        lbl.setForeground(Color.WHITE);
        lbl.setFont(new Font("Arial", Font.PLAIN, 13));
        return lbl;
    }
}
