
package com.houserent.ui.components;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class Header extends JPanel {

    private final Color FONDO = new Color(30, 41, 59);
    private final Color TEXTO = new Color(248, 250, 252);
    private final Color SECUNDARIO = new Color(148, 163, 184);

    private JLabel lblTitulo;
    private JLabel lblDescripcion;

    public Header() {

        setLayout(new BorderLayout());
        setBackground(FONDO);
        setBorder(new EmptyBorder(15, 30, 15, 30));

        add(crearInformacion(), BorderLayout.WEST);
        add(crearPerfil(), BorderLayout.EAST);
    }

    private JPanel crearInformacion() {

        JPanel panel = new JPanel();
        panel.setBackground(FONDO);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        lblTitulo = new JLabel("Panel principal");
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 20));
        lblTitulo.setForeground(TEXTO);

        lblDescripcion = new JLabel(
                "Bienvenido al sistema de gestión inmobiliaria"
        );
        lblDescripcion.setFont(new Font("SansSerif", Font.PLAIN, 12));
        lblDescripcion.setForeground(SECUNDARIO);

        panel.add(lblTitulo);
        panel.add(Box.createVerticalStrut(5));
        panel.add(lblDescripcion);

        return panel;
    }

    private JPanel crearPerfil() {

        JPanel panel = new JPanel(new FlowLayout(
                FlowLayout.RIGHT, 12, 5
        ));

        panel.setBackground(FONDO);

        JLabel avatar = new JLabel("A");
        avatar.setHorizontalAlignment(SwingConstants.CENTER);
        avatar.setFont(new Font("SansSerif", Font.BOLD, 15));
        avatar.setForeground(Color.WHITE);
        avatar.setOpaque(true);
        avatar.setBackground(new Color(37, 99, 235));
        avatar.setPreferredSize(new Dimension(38, 38));

        JPanel datos = new JPanel();
        datos.setBackground(FONDO);
        datos.setLayout(new BoxLayout(datos, BoxLayout.Y_AXIS));

        JLabel nombre = new JLabel("Administrador");
        nombre.setFont(new Font("SansSerif", Font.BOLD, 13));
        nombre.setForeground(TEXTO);

        JLabel rol = new JLabel("Administrador del sistema");
        rol.setFont(new Font("SansSerif", Font.PLAIN, 11));
        rol.setForeground(SECUNDARIO);

        datos.add(nombre);
        datos.add(Box.createVerticalStrut(4));
        datos.add(rol);

        panel.add(avatar);
        panel.add(datos);

        return panel;
    }

    public void cambiarTitulo(String titulo, String descripcion) {

        lblTitulo.setText(titulo);
        lblDescripcion.setText(descripcion);
    }
}
