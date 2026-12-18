package com.houserent.ui.panels;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import com.houserent.ui.forms.PropiedadFormDialog;

public class PropiedadesPanel extends JPanel {

    private final Color FONDO = new Color(241, 245, 249);
    private final Color TEXTO = new Color(30, 41, 59);
    private final Color AZUL = new Color(37, 99, 235);
    private final Color BLANCO = Color.WHITE;

    public PropiedadesPanel() {

        setLayout(new BorderLayout(0, 20));
        setBackground(FONDO);
        setBorder(new EmptyBorder(25, 30, 25, 30));

        add(crearEncabezado(), BorderLayout.NORTH);
        add(crearTabla(), BorderLayout.CENTER);
    }

    private JPanel crearEncabezado() {

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(FONDO);

        JLabel titulo = new JLabel("Propiedades");
        titulo.setFont(new Font("SansSerif", Font.BOLD, 25));
        titulo.setForeground(TEXTO);

        JLabel descripcion = new JLabel(
                "Administra las propiedades registradas en HOUSE RENT."
        );
        descripcion.setFont(new Font("SansSerif", Font.PLAIN, 13));
        descripcion.setForeground(new Color(100, 116, 139));

        JPanel textos = new JPanel();
        textos.setLayout(new BoxLayout(textos, BoxLayout.Y_AXIS));
        textos.setBackground(FONDO);

        textos.add(titulo);
        textos.add(Box.createVerticalStrut(7));
        textos.add(descripcion);

        JButton btnNueva = new JButton("+ Nueva propiedad");
        btnNueva.setFont(new Font("SansSerif", Font.BOLD, 13));
        btnNueva.setForeground(Color.WHITE);
        btnNueva.setBackground(AZUL);
        btnNueva.setFocusPainted(false);
        btnNueva.setBorderPainted(false);
        btnNueva.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnNueva.setPreferredSize(new Dimension(165, 42));

        btnNueva.addActionListener(e -> mostrarFormulario());

        panel.add(textos, BorderLayout.WEST);
        panel.add(btnNueva, BorderLayout.EAST);

        return panel;
    }

    private JPanel crearTabla() {

        JPanel panel = new JPanel(new BorderLayout(0, 15));
        panel.setBackground(BLANCO);
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));

        JPanel herramientas = new JPanel(new BorderLayout(10, 0));
        herramientas.setBackground(BLANCO);

        JTextField txtBuscar = new JTextField();
        txtBuscar.setPreferredSize(new Dimension(250, 38));
        txtBuscar.setFont(new Font("SansSerif", Font.PLAIN, 13));
        txtBuscar.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                        new Color(226, 232, 240)
                ),
                new EmptyBorder(5, 10, 5, 10)
        ));
        txtBuscar.setToolTipText("Buscar propiedad");

        String[] filtros = {
            "Todos los estados",
            "Disponible",
            "Alquilada",
            "Vendida"
        };

        
        JComboBox<String> cmbEstado = new JComboBox<>(filtros);
        cmbEstado.setPreferredSize(new Dimension(160, 38));

        herramientas.add(txtBuscar, BorderLayout.WEST);
        herramientas.add(cmbEstado, BorderLayout.EAST);

        String[] columnas = {
            "ID",
            "Propiedad",
            "Tipo",
            "Ubicación",
            "Precio",
            "Estado"
        };

        Object[][] datos = {
            {"001", "Casa Los Álamos", "Casa", "Santo Domingo Este", "RD$ 25,000", "Disponible"},
            {"002", "Apartamento Naco", "Apartamento", "Distrito Nacional", "RD$ 45,000", "Alquilada"},
            {"003", "Villa del Sol", "Villa", "La Romana", "RD$ 8,500,000", "Vendida"},
            {"004", "Casa Residencial", "Casa", "Santiago", "RD$ 30,000", "Disponible"},
            {"005", "Apartamento Central", "Apartamento", "Piantini", "RD$ 55,000", "Alquilada"}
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

        JFrame ventana = (JFrame) SwingUtilities.getWindowAncestor(this);

        PropiedadFormDialog formulario
                = new PropiedadFormDialog(ventana);

        formulario.setVisible(true);
    }
}
