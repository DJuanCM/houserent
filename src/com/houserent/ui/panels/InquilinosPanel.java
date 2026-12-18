
package com.houserent.ui.panels;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

public class InquilinosPanel extends JPanel {

    private final Color FONDO = new Color(241, 245, 249);
    private final Color TEXTO = new Color(30, 41, 59);
    private final Color AZUL = new Color(37, 99, 235);
    private final Color BLANCO = Color.WHITE;

    public InquilinosPanel() {

        setLayout(new BorderLayout(0, 20));
        setBackground(FONDO);
        setBorder(new EmptyBorder(25, 30, 25, 30));

        add(crearEncabezado(), BorderLayout.NORTH);
        add(crearTabla(), BorderLayout.CENTER);
    }

    private JPanel crearEncabezado() {

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(FONDO);

        JLabel titulo = new JLabel("Inquilinos");
        titulo.setFont(new Font("SansSerif", Font.BOLD, 25));
        titulo.setForeground(TEXTO);

        JLabel descripcion = new JLabel(
                "Administra la información de los inquilinos."
        );
        descripcion.setFont(new Font("SansSerif", Font.PLAIN, 13));
        descripcion.setForeground(new Color(100, 116, 139));

        JPanel textos = new JPanel();
        textos.setLayout(new BoxLayout(textos, BoxLayout.Y_AXIS));
        textos.setBackground(FONDO);

        textos.add(titulo);
        textos.add(Box.createVerticalStrut(7));
        textos.add(descripcion);

        JButton btnNuevo = new JButton("+ Nuevo inquilino");
        btnNuevo.setFont(new Font("SansSerif", Font.BOLD, 13));
        btnNuevo.setForeground(Color.WHITE);
        btnNuevo.setBackground(AZUL);
        btnNuevo.setFocusPainted(false);
        btnNuevo.setBorderPainted(false);
        btnNuevo.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnNuevo.setPreferredSize(new Dimension(175, 42));

        btnNuevo.addActionListener(e -> mostrarFormulario());

        panel.add(textos, BorderLayout.WEST);
        panel.add(btnNuevo, BorderLayout.EAST);

        return panel;
    }

    private JPanel crearTabla() {

        JPanel panel = new JPanel(new BorderLayout(0, 15));
        panel.setBackground(BLANCO);
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));

        JPanel herramientas = new JPanel(new BorderLayout());
        herramientas.setBackground(BLANCO);

        JTextField txtBuscar = new JTextField();
        txtBuscar.setPreferredSize(new Dimension(280, 38));
        txtBuscar.setFont(new Font("SansSerif", Font.PLAIN, 13));
        txtBuscar.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(226, 232, 240)),
                new EmptyBorder(5, 10, 5, 10)
        ));
        txtBuscar.setToolTipText("Buscar inquilino");

        herramientas.add(txtBuscar, BorderLayout.WEST);

        String[] columnas = {
            "ID", "Nombre completo", "Cédula",
            "Teléfono", "Correo electrónico",
            "Contrato", "Fecha de ingreso", "Estado"
        };

        Object[][] datos = {
            {"001", "Pedro Sánchez", "001-1234567-8",
                "809-555-0201", "pedro@email.com",
                "CT-001", "01/10/2026", "Activo"},

            {"002", "Laura Pérez", "001-2345678-9",
                "829-555-0202", "laura@email.com",
                "CT-002", "15/09/2026", "Activo"},

            {"003", "Miguel Torres", "001-3456789-0",
                "849-555-0203", "miguel@email.com",
                "CT-003", "10/08/2026", "Inactivo"}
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
                "Formulario de registro de inquilino.",
                "HOUSE RENT",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}
