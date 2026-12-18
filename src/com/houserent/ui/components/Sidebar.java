
package com.houserent.ui.components;

import java.awt.*;
import java.util.function.Consumer;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class Sidebar extends JPanel {

    private final Color FONDO = new Color(15, 23, 42);
    private final Color TEXTO = new Color(203, 213, 225);
    private final Color AZUL = new Color(37, 99, 235);
    private final Color HOVER = new Color(30, 41, 59);

    private JButton botonActivo;

    private Consumer<String> navegacion;
    private Runnable cerrarSesion;

    public Sidebar(Consumer<String> navegacion, Runnable cerrarSesion) {

        this.navegacion = navegacion;
        this.cerrarSesion = cerrarSesion;

        setPreferredSize(new Dimension(245, 0));
        setBackground(FONDO);
        setLayout(new BorderLayout());

        add(crearEncabezado(), BorderLayout.NORTH);
        add(crearMenu(), BorderLayout.CENTER);
        add(crearPie(), BorderLayout.SOUTH);
    }

    private JPanel crearEncabezado() {

        JPanel panel = new JPanel();
        panel.setBackground(FONDO);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(new EmptyBorder(30, 22, 25, 22));

        JLabel nombre = new JLabel("⌂ HOUSE RENT");
        nombre.setFont(new Font("SansSerif", Font.BOLD, 21));
        nombre.setForeground(Color.WHITE);

        JLabel descripcion = new JLabel("GESTIÓN INMOBILIARIA");
        descripcion.setFont(new Font("SansSerif", Font.PLAIN, 10));
        descripcion.setForeground(TEXTO);

        panel.add(nombre);
        panel.add(Box.createVerticalStrut(7));
        panel.add(descripcion);

        return panel;
    }

    private JPanel crearMenu() {

        JPanel menu = new JPanel();
        menu.setBackground(FONDO);
        menu.setLayout(new BoxLayout(menu, BoxLayout.Y_AXIS));
        menu.setBorder(new EmptyBorder(10, 12, 10, 12));

        String[][] opciones = {
            {"⌂   Inicio", "Inicio"},
            {"▦   Propiedades", "Propiedades"},
            {"♙   Propietarios", "Propietarios"},
            {"♙   Inquilinos", "Inquilinos"},
            {"▤   Ventas", "Ventas"},
            {"▣   Alquileres", "Alquileres"},
            {"$   Pagos", "Pagos"},
            {"⚒   Mantenimiento", "Mantenimiento"},
            {"▥   Reportes", "Reportes"}
        };

        for (String[] opcion : opciones) {

            JButton boton = crearBoton(opcion[0], opcion[1]);

            if (opcion[1].equals("Inicio")) {
                seleccionarBoton(boton);
            }

            menu.add(boton);
            menu.add(Box.createVerticalStrut(7));
        }

        return menu;
    }

    private JButton crearBoton(String texto, String pantalla) {

        JButton boton = new JButton(texto);

        boton.setFont(new Font("SansSerif", Font.PLAIN, 14));
        boton.setForeground(TEXTO);
        boton.setBackground(FONDO);
        boton.setHorizontalAlignment(SwingConstants.LEFT);
        boton.setBorder(new EmptyBorder(13, 15, 13, 10));
        boton.setFocusPainted(false);
        boton.setBorderPainted(false);
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        boton.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
        boton.setAlignmentX(Component.LEFT_ALIGNMENT);

        boton.addActionListener(e -> {

            seleccionarBoton(boton);
            navegacion.accept(pantalla);

        });

        boton.addMouseListener(new java.awt.event.MouseAdapter() {

            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {

                if (boton != botonActivo) {
                    boton.setBackground(HOVER);
                }
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {

                if (boton != botonActivo) {
                    boton.setBackground(FONDO);
                }
            }
        });

        return boton;
    }

    private void seleccionarBoton(JButton boton) {

        if (botonActivo != null) {
            botonActivo.setBackground(FONDO);
            botonActivo.setForeground(TEXTO);
        }

        botonActivo = boton;

        botonActivo.setBackground(AZUL);
        botonActivo.setForeground(Color.WHITE);
    }

    private JPanel crearPie() {

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(FONDO);
        panel.setBorder(new EmptyBorder(15, 20, 20, 20));

        JButton cerrar = crearBoton("↪   Cerrar sesión", "Cerrar");

        cerrar.addActionListener(e -> cerrarSesion.run());

        panel.add(cerrar, BorderLayout.CENTER);

        return panel;
    }
}
