package FideBank.vista;
import FideBank.excepcion.BancoException;
import FideBank.modelo.Cliente;
import FideBank.servicio.Autenticacion;
import javax.swing.*;
import java.awt.*;
public class VentanaLogin extends JFrame {
    private JTextField campoCedula;
    private JPasswordField campoPin;
    private JButton btnIngresar;
    private JLabel lblMensaje;
    public VentanaLogin() {
        setTitle("FideBank — Acceso");
        setSize(380, 280);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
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

        JLabel titulo = new JLabel("FIDEBANK", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 26));
        titulo.setForeground(Color.WHITE);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panel.add(titulo, gbc);

        gbc.gridy = 1; gbc.gridwidth = 1;
        panel.add(etiqueta("Cédula:"), gbc);
        gbc.gridx = 1;
        campoCedula = new JTextField(12);
        panel.add(campoCedula, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(etiqueta("PIN:"), gbc);
        gbc.gridx = 1;
        campoPin = new JPasswordField(12);
        panel.add(campoPin, gbc);

        lblMensaje = new JLabel(" ", SwingConstants.CENTER);
        lblMensaje.setForeground(new Color(255, 100, 100));
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        panel.add(lblMensaje, gbc);

        btnIngresar = new JButton("INGRESAR");
        btnIngresar.setBackground(new Color(70, 130, 180));
        btnIngresar.setForeground(Color.WHITE);
        btnIngresar.setFont(new Font("Arial", Font.BOLD, 13));
        btnIngresar.setFocusPainted(false);
        gbc.gridy = 4;
        panel.add(btnIngresar, gbc);

        btnIngresar.addActionListener(e -> intentarLogin());
        campoPin.addActionListener(e -> intentarLogin());

        add(panel);
    }

    private void intentarLogin() {
        String cedula = campoCedula.getText().trim();
        String pinStr = new String(campoPin.getPassword()).trim();
        if (cedula.isEmpty() || pinStr.isEmpty()) {
            lblMensaje.setText("Complete todos los campos.");
            return;
        }
        try {
            int pin = Integer.parseInt(pinStr);
            Autenticacion auth = new Autenticacion();
            Cliente cliente    = auth.autenticar(cedula, pin);

            dispose();
            new VentanaMenu(cliente).setVisible(true);
        } catch (NumberFormatException ex) {
            lblMensaje.setText("El PIN debe ser numérico.");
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
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new VentanaLogin().setVisible(true));
    }
}