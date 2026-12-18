
package com.houserent.ui.panels;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

public class AlquileresPanel extends JPanel {

    private final Color FONDO = new Color(241, 245, 249);
    private final Color TEXTO = new Color(30, 41, 59);
    private final Color AZUL = new Color(37, 99, 235);
    private final Color BLANCO = Color.WHITE;

    public AlquileresPanel() {

        setLayout(new BorderLayout(0, 20));
        setBackground(FONDO);
        setBorder(new EmptyBorder(25, 30, 25, 30));

        add(crearEncabezado(), BorderLayout.NORTH);
        add(crearTabla(), BorderLayout.CENTER);
    }

    private JPanel crearEncabezado() {

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(FONDO);

        JLabel titulo = new JLabel("Alquileres");
        titulo.setFont(new Font("SansSerif", Font.BOLD, 25));
        titulo.setForeground(TEXTO);

        JLabel descripcion = new JLabel(
                "Administra los contratos de alquiler de propiedades."
        );
        descripcion.setFont(new Font("SansSerif", Font.PLAIN, 13));
        descripcion.setForeground(new Color(100, 116, 139));

        JPanel textos = new JPanel();
        textos.setLayout(new BoxLayout(textos, BoxLayout.Y_AXIS));
        textos.setBackground(FONDO);

        textos.add(titulo);
        textos.add(Box.createVerticalStrut(7));
        textos.add(descripcion);

        JButton btnNuevo = new JButton("+ Nuevo alquiler");
        btnNuevo.setFont(new Font("SansSerif", Font.BOLD, 13));
        btnNuevo.setForeground(Color.WHITE);
        btnNuevo.setBackground(AZUL);
        btnNuevo.setFocusPainted(false);
        btnNuevo.setBorderPainted(false);
        btnNuevo.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnNuevo.setPreferredSize(new Dimension(170, 42));

        btnNuevo.addActionListener(e -> mostrarFormulario());

        panel.add(textos, BorderLayout.WEST);
        panel.add(btnNuevo, BorderLayout.EAST);

        return panel;
    }

    private JPanel crearTabla() {

        JPanel panel = new JPanel(new BorderLayout(0, 15));
        panel.setBackground(BLANCO);
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));

        JTextField txtBuscar = new JTextField();
        txtBuscar.setPreferredSize(new Dimension(280, 38));
        txtBuscar.setFont(new Font("SansSerif", Font.PLAIN, 13));
        txtBuscar.setToolTipText("Buscar contrato o inquilino");

        String[] columnas = {
            "Contrato", "Propiedad", "Inquilino",
            "Fecha inicio", "Fecha fin",
            "Monto mensual", "Depósito", "Estado"
        };

        Object[][] datos = {
            {"CT-001", "Casa Los Álamos", "Pedro Sánchez",
                "01/10/2026", "01/10/2027",
                "RD$ 25,000", "RD$ 25,000", "Activo"},

            {"CT-002", "Apartamento Naco", "Laura Pérez",
                "15/09/2026", "15/09/2027",
                "RD$ 45,000", "RD$ 45,000", "Activo"},

            {"CT-003", "Apartamento Central", "Miguel Torres",
                "01/08/2026", "01/08/2027",
                "RD$ 55,000", "RD$ 55,000", "Vencido"}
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

        JPanel herramientas = new JPanel(new BorderLayout());
        herramientas.setBackground(BLANCO);
        herramientas.add(txtBuscar, BorderLayout.WEST);
        herramientas.setBorder(new EmptyBorder(0, 0, 15, 0));

        panel.add(herramientas, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);

        return panel;
    }

    private void mostrarFormulario() {

        JOptionPane.showMessageDialog(
                this,
                "Formulario de registro de alquiler.",
                "HOUSE RENT",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}
