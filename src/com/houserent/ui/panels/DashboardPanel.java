
package com.houserent.ui.panels;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

public class DashboardPanel extends JPanel {

    private final Color FONDO = new Color(241, 245, 249);
    private final Color TEXTO = new Color(30, 41, 59);
    private final Color SECUNDARIO = new Color(100, 116, 139);
    private final Color BLANCO = Color.WHITE;

    public DashboardPanel() {

        setLayout(new BorderLayout(0, 25));
        setBackground(FONDO);
        setBorder(new EmptyBorder(25, 30, 25, 30));

        add(crearEncabezado(), BorderLayout.NORTH);
        add(crearContenido(), BorderLayout.CENTER);
    }

    private JPanel crearEncabezado() {

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(FONDO);

        JLabel titulo = new JLabel("Resumen general");
        titulo.setFont(new Font("SansSerif", Font.BOLD, 24));
        titulo.setForeground(TEXTO);

        JLabel descripcion = new JLabel(
                "Aquí tienes un resumen de la actividad inmobiliaria."
        );
        descripcion.setFont(new Font("SansSerif", Font.PLAIN, 13));
        descripcion.setForeground(SECUNDARIO);

        JPanel textos = new JPanel();
        textos.setBackground(FONDO);
        textos.setLayout(new BoxLayout(textos, BoxLayout.Y_AXIS));

        textos.add(titulo);
        textos.add(Box.createVerticalStrut(7));
        textos.add(descripcion);

        panel.add(textos, BorderLayout.WEST);

        return panel;
    }

    private JPanel crearContenido() {

        JPanel panel = new JPanel(new BorderLayout(0, 25));
        panel.setBackground(FONDO);

        panel.add(crearTarjetas(), BorderLayout.NORTH);
        panel.add(crearActividad(), BorderLayout.CENTER);

        return panel;
    }

    private JPanel crearTarjetas() {

        JPanel panel = new JPanel(new GridLayout(1, 4, 18, 0));
        panel.setBackground(FONDO);

        panel.add(crearTarjeta(
                "Propiedades",
                "128",
                "Total registradas",
                new Color(37, 99, 235)
        ));

        panel.add(crearTarjeta(
                "Disponibles",
                "42",
                "Listas para alquilar",
                new Color(22, 163, 74)
        ));

        panel.add(crearTarjeta(
                "Alquiladas",
                "68",
                "Actualmente ocupadas",
                new Color(217, 119, 6)
        ));

        panel.add(crearTarjeta(
                "Vendidas",
                "18",
                "Total de ventas",
                new Color(147, 51, 234)
        ));

        return panel;
    }

    private JPanel crearTarjeta(
            String titulo,
            String cantidad,
            String descripcion,
            Color color
    ) {

        JPanel tarjeta = new JPanel();
        tarjeta.setLayout(new BoxLayout(tarjeta, BoxLayout.Y_AXIS));
        tarjeta.setBackground(BLANCO);
        tarjeta.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(
                        0, 4, 0, 0, color
                ),
                new EmptyBorder(18, 18, 18, 18)
        ));

        JLabel lblTitulo = new JLabel(titulo);
        lblTitulo.setFont(new Font("SansSerif", Font.PLAIN, 13));
        lblTitulo.setForeground(SECUNDARIO);

        JLabel lblCantidad = new JLabel(cantidad);
        lblCantidad.setFont(new Font("SansSerif", Font.BOLD, 29));
        lblCantidad.setForeground(TEXTO);

        JLabel lblDescripcion = new JLabel(descripcion);
        lblDescripcion.setFont(new Font("SansSerif", Font.PLAIN, 11));
        lblDescripcion.setForeground(SECUNDARIO);

        tarjeta.add(lblTitulo);
        tarjeta.add(Box.createVerticalStrut(12));
        tarjeta.add(lblCantidad);
        tarjeta.add(Box.createVerticalStrut(8));
        tarjeta.add(lblDescripcion);

        return tarjeta;
    }

    private JPanel crearActividad() {

        JPanel panel = new JPanel(new BorderLayout(0, 15));
        panel.setBackground(BLANCO);
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel titulo = new JLabel("Actividad reciente");
        titulo.setFont(new Font("SansSerif", Font.BOLD, 17));
        titulo.setForeground(TEXTO);

        String[] columnas = {
            "Descripción",
            "Tipo",
            "Fecha",
            "Estado"
        };

        Object[][] datos = {
            {"Casa residencial - Los Álamos", "Alquiler", "08/12/2026", "Activo"},
            {"Apartamento - Piantini", "Venta", "07/12/2026", "Completado"},
            {"Casa - Santo Domingo Este", "Mantenimiento", "06/12/2026", "Pendiente"},
            {"Apartamento - Naco", "Pago", "05/12/2026", "Recibido"}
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
        tabla.setRowHeight(42);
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
                new Dimension(0, 38)
        );

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBorder(BorderFactory.createEmptyBorder());

        panel.add(titulo, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);

        return panel;
    }
}
