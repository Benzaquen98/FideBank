package FideBank.vista;
import FideBank.excepcion.BancoException;
import FideBank.modelo.Transaccion;
import FideBank.servicio.ServicioCliente;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
public class VentanaHistorial extends JFrame {
    private String numeroCuenta;
    public VentanaHistorial(String numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
        setTitle("FideBank — Historial de Movimientos");
        setSize(600, 400);
        setLocationRelativeTo(null);
        construirUI();
    }
    private void construirUI() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(30, 60, 90));

        JLabel titulo = new JLabel("HISTORIAL — Cuenta: " + numeroCuenta, SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 16));
        titulo.setForeground(Color.WHITE);
        titulo.setBorder(BorderFactory.createEmptyBorder(15, 10, 10, 10));
        panel.add(titulo, BorderLayout.NORTH);

        String[] columnas = {"ID", "Fecha", "Tipo", "Monto", "Estado"};
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };

        try {
            ServicioCliente servicio = new ServicioCliente();
            List<Transaccion> historial = servicio.consultarHistorial(numeroCuenta);

            if (historial.isEmpty()) {
                modelo.addRow(new Object[]{"—", "—", "Sin transacciones", "—", "—"});
            } else {
                for (Transaccion t : historial) {
                    modelo.addRow(new Object[]{
                        t.getIdTransaccion(),
                        t.getFechaFormateada(),
                        t.getTipo(),
                        String.format("%.2f", t.getMonto()),
                        t.getEstado()
                    });
                }
            }
        } catch (BancoException ex) {
            modelo.addRow(new Object[]{"Error", ex.getMessage(), "", "", ""});
        }
        JTable tabla = new JTable(modelo);
        tabla.setRowHeight(28);
        tabla.setFont(new Font("Arial", Font.PLAIN, 12));
        tabla.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        tabla.getTableHeader().setBackground(new Color(30, 60, 90));
        tabla.getTableHeader().setForeground(Color.WHITE);
        tabla.setSelectionBackground(new Color(70, 130, 180));

        JScrollPane scroll = new JScrollPane(tabla);
        panel.add(scroll, BorderLayout.CENTER);
        JButton btnCerrar = new JButton("CERRAR");
        btnCerrar.setBackground(new Color(90, 90, 90));
        btnCerrar.setForeground(Color.WHITE);
        btnCerrar.addActionListener(e -> dispose());
        JPanel sur = new JPanel();
        sur.setBackground(new Color(30, 60, 90));
        sur.add(btnCerrar);
        panel.add(sur, BorderLayout.SOUTH);
        add(panel);
    }
}
