
package com.houserent.ui.panels;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class ReportesPanel extends JPanel {

    private final Color FONDO = new Color(241, 245, 249);
    private final Color TEXTO = new Color(30, 41, 59);
    private final Color AZUL = new Color(30, 64, 175);

    private JComboBox<String> selectorReporte;

    public ReportesPanel() {
        setLayout(new BorderLayout(0, 20));
        setBackground(FONDO);
        setBorder(new EmptyBorder(25, 30, 25, 30));

        crearEncabezado();
        crearContenido();
    }

    private void crearEncabezado() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setOpaque(false);

        JLabel titulo = new JLabel("Reportes");
        titulo.setFont(new Font("SansSerif", Font.BOLD, 26));
        titulo.setForeground(TEXTO);

        JLabel descripcion = new JLabel(
                "Consulta y genera informes sobre las operaciones del negocio."
        );
        descripcion.setFont(new Font("SansSerif", Font.PLAIN, 13));
        descripcion.setForeground(new Color(100, 116, 139));

        panel.add(titulo);
        panel.add(Box.createVerticalStrut(5));
        panel.add(descripcion);

        add(panel, BorderLayout.NORTH);
    }

    private void crearContenido() {
        JPanel contenido = new JPanel();
        contenido.setLayout(new BoxLayout(contenido, BoxLayout.Y_AXIS));
        contenido.setOpaque(false);

        contenido.add(crearResumen());
        contenido.add(Box.createVerticalStrut(20));
        contenido.add(crearSelector());
        contenido.add(Box.createVerticalStrut(20));
        contenido.add(crearAccesos());

        add(contenido, BorderLayout.CENTER);
    }

    private JPanel crearResumen() {
        JPanel panel = new JPanel(new GridLayout(1, 3, 15, 0));
        panel.setOpaque(false);
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 115));

        panel.add(crearTarjeta("Propiedades registradas", "128",
                "Total de inmuebles", new Color(30, 64, 175)));

        panel.add(crearTarjeta("Contratos activos", "68",
                "Alquileres vigentes", new Color(5, 150, 105)));

        panel.add(crearTarjeta("Ingresos registrados", "RD$ 185,000",
                "Resumen de pagos", new Color(124, 58, 237)));

        return panel;
    }

    private JPanel crearTarjeta(String titulo, String valor,
                                String descripcion, Color color) {
        JPanel tarjeta = new JPanel();
        tarjeta.setLayout(new BoxLayout(tarjeta, BoxLayout.Y_AXIS));
        tarjeta.setBackground(Color.WHITE);
        tarjeta.setBorder(new EmptyBorder(15, 18, 15, 18));

        JLabel lblTitulo = new JLabel(titulo);
        lblTitulo.setFont(new Font("SansSerif", Font.PLAIN, 12));
        lblTitulo.setForeground(new Color(100, 116, 139));

        JLabel lblValor = new JLabel(valor);
        lblValor.setFont(new Font("SansSerif", Font.BOLD, 24));
        lblValor.setForeground(color);

        JLabel lblDescripcion = new JLabel(descripcion);
        lblDescripcion.setFont(new Font("SansSerif", Font.PLAIN, 11));
        lblDescripcion.setForeground(new Color(148, 163, 184));

        tarjeta.add(lblTitulo);
        tarjeta.add(Box.createVerticalStrut(8));
        tarjeta.add(lblValor);
        tarjeta.add(Box.createVerticalStrut(5));
        tarjeta.add(lblDescripcion);

        return tarjeta;
    }

    private JPanel crearSelector() {
        JPanel panel = new JPanel(new BorderLayout(15, 15));
        panel.setBackground(Color.WHITE);
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 180));

        JPanel textos = new JPanel();
        textos.setLayout(new BoxLayout(textos, BoxLayout.Y_AXIS));
        textos.setOpaque(false);

        JLabel titulo = new JLabel("Generar reporte");
        titulo.setFont(new Font("SansSerif", Font.BOLD, 18));
        titulo.setForeground(TEXTO);

        JLabel descripcion = new JLabel(
                "Selecciona el tipo de informe que deseas consultar."
        );
        descripcion.setFont(new Font("SansSerif", Font.PLAIN, 12));
        descripcion.setForeground(new Color(100, 116, 139));

        textos.add(titulo);
        textos.add(Box.createVerticalStrut(5));
        textos.add(descripcion);

        String[] reportes = {
            "Reporte de propiedades",
            "Reporte de propietarios",
            "Reporte de inquilinos",
            "Reporte de ventas",
            "Reporte de alquileres",
            "Reporte de pagos",
            "Reporte de mantenimiento"
        };

        selectorReporte = new JComboBox<>(reportes);
        selectorReporte.setFont(new Font("SansSerif", Font.PLAIN, 13));
        selectorReporte.setPreferredSize(new Dimension(300, 40));

        JButton btnGenerar = new JButton("Generar reporte");
        btnGenerar.setBackground(AZUL);
        btnGenerar.setForeground(Color.WHITE);
        btnGenerar.setFont(new Font("SansSerif", Font.BOLD, 13));
        btnGenerar.setFocusPainted(false);
        btnGenerar.setBorderPainted(false);
        btnGenerar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnGenerar.addActionListener(e -> mostrarReporte());

        JPanel controles = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 10));
        controles.setOpaque(false);
        controles.add(selectorReporte);
        controles.add(Box.createHorizontalStrut(12));
        controles.add(btnGenerar);

        panel.add(textos, BorderLayout.NORTH);
        panel.add(controles, BorderLayout.CENTER);

        return panel;
    }

    private JPanel crearAccesos() {
        JPanel panel = new JPanel(new GridLayout(1, 2, 15, 0));
        panel.setOpaque(false);
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 125));

        panel.add(crearTarjetaAcceso(
                "Exportar a PDF",
                "Prepara el informe seleccionado para exportación.",
                "Exportar PDF"
        ));

        panel.add(crearTarjetaAcceso(
                "Imprimir reporte",
                "Prepara el informe seleccionado para impresión.",
                "Imprimir"
        ));

        return panel;
    }

    private JPanel crearTarjetaAcceso(String titulo, String descripcion,
                                      String accion) {
        JPanel tarjeta = new JPanel(new BorderLayout(10, 8));
        tarjeta.setBackground(Color.WHITE);
        tarjeta.setBorder(new EmptyBorder(18, 18, 18, 18));

        JPanel textos = new JPanel();
        textos.setLayout(new BoxLayout(textos, BoxLayout.Y_AXIS));
        textos.setOpaque(false);

        JLabel lblTitulo = new JLabel(titulo);
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 15));
        lblTitulo.setForeground(TEXTO);

        JLabel lblDescripcion = new JLabel(descripcion);
        lblDescripcion.setFont(new Font("SansSerif", Font.PLAIN, 11));
        lblDescripcion.setForeground(new Color(100, 116, 139));

        textos.add(lblTitulo);
        textos.add(Box.createVerticalStrut(6));
        textos.add(lblDescripcion);

        JButton boton = new JButton(accion);
        boton.setFont(new Font("SansSerif", Font.BOLD, 12));
        boton.setFocusPainted(false);
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        boton.addActionListener(e -> JOptionPane.showMessageDialog(
                this,
                "La opción de " + accion.toLowerCase()
                + " es demostrativa.\n"
                + "No se generarán archivos ni se enviarán documentos.",
                accion,
                JOptionPane.INFORMATION_MESSAGE
        ));

        tarjeta.add(textos, BorderLayout.CENTER);
        tarjeta.add(boton, BorderLayout.SOUTH);

        return tarjeta;
    }

    private void mostrarReporte() {
        String reporte = selectorReporte.getSelectedItem().toString();

        JOptionPane.showMessageDialog(
                this,
                "Vista previa del " + reporte.toLowerCase()
                + ".\n\nEsta pantalla es demostrativa y utiliza datos de ejemplo.",
                "Vista previa del reporte",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}
