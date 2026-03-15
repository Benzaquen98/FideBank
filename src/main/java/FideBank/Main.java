package FideBank;
import FideBank.vista.VentanaLogin;
import javax.swing.*;
public class Main {
    /*
     * Repositorio GitHub: https://github.com/Benzaquen98/FideBank
     * USUARIOS DE PRUEBA:
     * Cedula: 1-1111-1111  |  PIN: 1234  (Ana Garcia)
     * Cedula: 2-2222-2222  |  PIN: 5678  (Carlos Mora)
     */
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}
        SwingUtilities.invokeLater(() -> new VentanaLogin().setVisible(true));
    }
}