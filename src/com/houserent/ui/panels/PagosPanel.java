
package com.houserent.ui.panels;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

public class PagosPanel extends JPanel {

    private final Color FONDO = new Color(241, 245, 249);
    private final Color TEXTO = new Color(30, 41, 59);
    private final Color AZUL = new Color(37, 99, 235);
    private final Color BLANCO = Color.WHITE;

    public PagosPanel() {

        setLayout(new BorderLayout(0, 20));
        setBackground(FONDO);
        setBorder(new EmptyBorder(25, 30, 25, 30));

        add(crearEncabezado(), BorderLayout.NORTH);
        add(crearContenido(), BorderLayout.CENTER);
    }

    private JPanel crearEncabezado() {

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(FONDO);

        JLabel titulo = new JLabel("Pagos");
        titulo.setFont(new Font("SansSerif", Font.BOLD, 25));
        titulo.setForeground(TEXTO);

        JLabel descripcion = new JLabel(
                "Controla los pagos de alquiler y su estado."
        );
        descripcion.setFont(new Font("SansSerif", Font.PLAIN, 13));
        descripcion.setForeground(new Color(100, 116, 139));

        JPanel textos = new JPanel();
        textos.setLayout(new BoxLayout(textos, BoxLayout.Y_AXIS));
        textos.setBackground(FONDO);

        textos.add(titulo);
        textos.add(Box.createVerticalStrut(7));
        textos.add(descripcion);

        JButton btnNuevo = new JButton("+ Registrar pago");
        btnNuevo.setFont(new Font("SansSerif", Font.BOLD, 13));
        btnNuevo.setForeground(Color.WHITE);
        btnNuevo.setBackground(AZUL);
        btnNuevo.setFocusPainted(false);
        btnNuevo.setBorderPainted(false);
        btnNuevo.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnNuevo.setPreferredSize(new Dimension(165, 42));

        btnNuevo.addActionListener(e -> mostrarFormulario());

        panel.add(textos, BorderLayout.WEST);
        panel.add(btnNuevo, BorderLayout.EAST);

        return panel;
    }

    private JPanel crearContenido() {

        JPanel contenido = new JPanel(new BorderLayout(0, 18));
        contenido.setBackground(FONDO);

        // RESUMEN
        JPanel resumen = new JPanel(new GridLayout(1, 3, 15, 0));
        resumen.setBackground(FONDO);

        resumen.add(crearTarjeta("Pagos recibidos", "RD$ 185,000", "Este mes"));
        resumen.add(crearTarjeta("Pagos pendientes", "RD$ 75,000", "Por cobrar"));
        resumen.add(crearTarjeta("Pagos vencidos", "RD$ 25,000", "Requieren atención"));

        contenido.add(resumen, BorderLayout.NORTH);
        contenido.add(crearTabla(), BorderLayout.CENTER);

        return contenido;
    }

    private JPanel crearTarjeta(String titulo, String valor, String detalle) {

        JPanel tarjeta = new JPanel();
        tarjeta.setLayout(new BoxLayout(tarjeta, BoxLayout.Y_AXIS));
        tarjeta.setBackground(BLANCO);
        tarjeta.setBorder(new EmptyBorder(18, 20, 18, 20));

        JLabel lblTitulo = new JLabel(titulo);
        lblTitulo.setFont(new Font("SansSerif", Font.PLAIN, 13));
        lblTitulo.setForeground(new Color(100, 116, 139));

        JLabel lblValor = new JLabel(valor);
        lblValor.setFont(new Font("SansSerif", Font.BOLD, 23));
        lblValor.setForeground(TEXTO);

        JLabel lblDetalle = new JLabel(detalle);
        lblDetalle.setFont(new Font("SansSerif", Font.PLAIN, 11));
        lblDetalle.setForeground(new Color(100, 116, 139));

        tarjeta.add(lblTitulo);
        tarjeta.add(Box.createVerticalStrut(10));
        tarjeta.add(lblValor);
        tarjeta.add(Box.createVerticalStrut(6));
        tarjeta.add(lblDetalle);

        return tarjeta;
    }

    private JPanel crearTabla() {

        JPanel panel = new JPanel(new BorderLayout(0, 15));
        panel.setBackground(BLANCO);
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));

        JPanel herramientas = new JPanel(new BorderLayout(10, 0));
        herramientas.setBackground(BLANCO);

        JTextField txtBuscar = new JTextField();
        txtBuscar.setPreferredSize(new Dimension(250, 38));
        txtBuscar.setToolTipText("Buscar pago");

        String[] estados = {
            "Todos los estados", "Pagado", "Pendiente", "Vencido"
        };

        JComboBox<String> cmbEstado = new JComboBox<>(estados);
        cmbEstado.setPreferredSize(new Dimension(160, 38));

        herramientas.add(txtBuscar, BorderLayout.WEST);
        herramientas.add(cmbEstado, BorderLayout.EAST);

        String[] columnas = {
            "Código", "Inquilino", "Contrato",
            "Fecha", "Monto", "Método de pago", "Estado"
        };

        Object[][] datos = {
            {"P-001", "Pedro Sánchez", "CT-001",
                "05/12/2026", "RD$ 25,000", "Transferencia", "Pagado"},
            {"P-002", "Laura Pérez", "CT-002",
                "10/12/2026", "RD$ 45,000", "Efectivo", "Pendiente"},
            {"P-003", "Miguel Torres", "CT-003",
                "01/11/2026", "RD$ 25,000", "Transferencia", "Vencido"}
        };

        DefaultTableModel modelo = new DefaultTableModel(
                datos, columnas
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable tabla = new JTable(modelo);
        tabla.setRowHeight(45);
        tabla.setFont(new Font("SansSerif", Font.PLAIN, 12));
        tabla.setForeground(TEXTO);
        tabla.setGridColor(new Color(226, 232, 240));
        tabla.setSelectionBackground(new Color(219, 234, 254));
        tabla.setSelectionForeground(TEXTO);

        tabla.getTableHeader().setFont(
                new Font("SansSerif", Font.BOLD, 12)
        );
        tabla.getTableHeader().setBackground(
                new Color(248, 250, 252)
        );
        tabla.getTableHeader().setForeground(TEXTO);
        tabla.getTableHeader().setPreferredSize(
                new Dimension(0, 40)
        );

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBorder(BorderFactory.createEmptyBorder());

        herramientas.setBorder(new EmptyBorder(0, 0, 15, 0));

        panel.add(herramientas, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);

        return panel;
    }

    private void mostrarFormulario() {

        JOptionPane.showMessageDialog(
                this,
                "Formulario de registro de pago.",
                "HOUSE RENT",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}
