package FideBank.vista;
import javax.swing.*;
import java.awt.*;
import java.awt.print.*;
public class VentanaComprobante extends JFrame {
    private String textoComprobante;
    public VentanaComprobante(String textoComprobante) {
        this.textoComprobante = textoComprobante;
        setTitle("FideBank — Comprobante");
        setSize(380, 360);
        setLocationRelativeTo(null);
        setResizable(false);
        construirUI();
    }
    private void construirUI() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(30, 60, 90));
        JLabel titulo = new JLabel("COMPROBANTE", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 18));
        titulo.setForeground(Color.WHITE);
        titulo.setBorder(BorderFactory.createEmptyBorder(15, 10, 5, 10));
        panel.add(titulo, BorderLayout.NORTH);

        JTextArea areaComprobante = new JTextArea(textoComprobante);
        areaComprobante.setFont(new Font("Monospaced", Font.PLAIN, 12));
        areaComprobante.setBackground(new Color(245, 248, 252));
        areaComprobante.setForeground(new Color(20, 20, 60));
        areaComprobante.setEditable(false);
        areaComprobante.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));

        JScrollPane scroll = new JScrollPane(areaComprobante);
        scroll.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        panel.add(scroll, BorderLayout.CENTER);

        JPanel botones = new JPanel(new FlowLayout());
        botones.setBackground(new Color(30, 60, 90));

        JButton btnImprimir = new JButton("🖨 IMPRIMIR");
        JButton btnCerrar   = new JButton("CERRAR");
        btnImprimir.setBackground(new Color(46, 139, 87));
        btnImprimir.setForeground(Color.WHITE);
        btnCerrar.setBackground(new Color(90, 90, 90));
        btnCerrar.setForeground(Color.WHITE);

        btnImprimir.addActionListener(e -> imprimir(areaComprobante));
        btnCerrar.addActionListener(e -> dispose());

        botones.add(btnImprimir);
        botones.add(btnCerrar);
        panel.add(botones, BorderLayout.SOUTH);
        add(panel);
    }
    private void imprimir(JTextArea area) {
        try {
            area.print();
        } catch (PrinterException ex) {
            JOptionPane.showMessageDialog(this,
                "Error al imprimir: " + ex.getMessage(),
                "Error de impresión", JOptionPane.ERROR_MESSAGE);
        }
    }
}
