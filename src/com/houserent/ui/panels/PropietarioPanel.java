
package com.houserent.ui.panels;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

public class PropietarioPanel extends JPanel {

    private final Color FONDO = new Color(241, 245, 249);
    private final Color TEXTO = new Color(30, 41, 59);
    private final Color AZUL = new Color(37, 99, 235);
    private final Color BLANCO = Color.WHITE;

    public PropietarioPanel() {

        setLayout(new BorderLayout(0, 20));
        setBackground(FONDO);
        setBorder(new EmptyBorder(25, 30, 25, 30));

        add(crearEncabezado(), BorderLayout.NORTH);
        add(crearTabla(), BorderLayout.CENTER);
    }

    private JPanel crearEncabezado() {

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(FONDO);

        JLabel titulo = new JLabel("Propietarios");
        titulo.setFont(new Font("SansSerif", Font.BOLD, 25));
        titulo.setForeground(TEXTO);

        JLabel descripcion = new JLabel(
                "Administra la información de los propietarios."
        );
        descripcion.setFont(new Font("SansSerif", Font.PLAIN, 13));
        descripcion.setForeground(new Color(100, 116, 139));

        JPanel textos = new JPanel();
        textos.setLayout(new BoxLayout(textos, BoxLayout.Y_AXIS));
        textos.setBackground(FONDO);

        textos.add(titulo);
        textos.add(Box.createVerticalStrut(7));
        textos.add(descripcion);

        JButton btnNuevo = new JButton("+ Nuevo propietario");
        btnNuevo.setFont(new Font("SansSerif", Font.BOLD, 13));
        btnNuevo.setForeground(Color.WHITE);
        btnNuevo.setBackground(AZUL);
        btnNuevo.setFocusPainted(false);
        btnNuevo.setBorderPainted(false);
        btnNuevo.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnNuevo.setPreferredSize(new Dimension(180, 42));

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
        txtBuscar.setToolTipText("Buscar propietario");

        herramientas.add(txtBuscar, BorderLayout.WEST);

        String[] columnas = {
            "ID", "Nombre completo", "Cédula",
            "Teléfono", "Correo electrónico",
            "Propiedades", "Estado"
        };

        Object[][] datos = {
            {"001", "Carlos Rodríguez", "001-1234567-8",
                "809-555-0101", "carlos@email.com", 3, "Activo"},
            {"002", "María Fernández", "001-2345678-9",
                "829-555-0102", "maria@email.com", 2, "Activo"},
            {"003", "José Martínez", "001-3456789-0",
                "849-555-0103", "jose@email.com", 1, "Activo"},
            {"004", "Ana González", "001-4567890-1",
                "809-555-0104", "ana@email.com", 4, "Inactivo"}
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
                "Formulario de registro de propietario.",
                "HOUSE RENT",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}
