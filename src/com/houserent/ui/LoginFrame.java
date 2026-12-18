package com.houserent.ui;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class LoginFrame extends JFrame {

    // Colores
    private final Color FONDO = new Color(15, 23, 42);
    private final Color PANEL = new Color(30, 41, 59);
    private final Color AZUL = new Color(37, 99, 235);
    private final Color TEXTO = new Color(248, 250, 252);
    private final Color SECUNDARIO = new Color(148, 163, 184);

    // Componentes
    private JTextField txtCorreo;
    private JPasswordField txtPassword;
    private JCheckBox chkRecordar;
    private JButton btnEntrar;

    public LoginFrame() {

        setTitle("HOUSE RENT | Inicio de sesión");

        java.net.URL ruta = getClass().getResource(
                "/com/houserent/images/ico.png"
        );

        if (ruta != null) {
            Image imagen = new ImageIcon(ruta).getImage();
            imagen = imagen.getScaledInstance(
                    64, 64, Image.SCALE_SMOOTH
            );

            setIconImage(imagen);
        }

        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(1000, 650));

        construirInterfaz();
    }

    private void construirInterfaz() {

        JPanel principal = new JPanel(new GridLayout(1, 2));
        principal.setBackground(FONDO);

        principal.add(crearPanelMarca());
        principal.add(crearPanelLogin());

        add(principal);
    }

    private JPanel crearPanelMarca() {

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(FONDO);

        JPanel contenido = new JPanel();
        contenido.setOpaque(false);
        contenido.setLayout(new BoxLayout(contenido, BoxLayout.Y_AXIS));

        JLabel logo = new JLabel("⌂");
        logo.setFont(new Font("SansSerif", Font.BOLD, 75));
        logo.setForeground(AZUL);
        logo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel titulo = new JLabel("HOUSE RENT");
        titulo.setFont(new Font("SansSerif", Font.BOLD, 32));
        titulo.setForeground(TEXTO);
        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitulo = new JLabel(
                "Sistema de Gestión de Alquileres y Casas"
        );
        subtitulo.setFont(new Font("SansSerif", Font.PLAIN, 14));
        subtitulo.setForeground(SECUNDARIO);
        subtitulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        contenido.add(logo);
        contenido.add(Box.createVerticalStrut(15));
        contenido.add(titulo);
        contenido.add(Box.createVerticalStrut(10));
        contenido.add(subtitulo);

        panel.add(contenido);

        return panel;
    }

    private JPanel crearPanelLogin() {

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(PANEL);

        JPanel formulario = new JPanel();
        formulario.setLayout(new BoxLayout(formulario, BoxLayout.Y_AXIS));
        formulario.setBackground(PANEL);
        formulario.setBorder(new EmptyBorder(30, 45, 30, 45));

        JLabel titulo = new JLabel("Bienvenido");
        titulo.setFont(new Font("SansSerif", Font.BOLD, 29));
        titulo.setForeground(TEXTO);

        JLabel descripcion = new JLabel(
                "Ingresa tus credenciales para continuar"
        );
        descripcion.setFont(new Font("SansSerif", Font.PLAIN, 13));
        descripcion.setForeground(SECUNDARIO);

        JLabel lblCorreo = crearEtiqueta("Correo electrónico");

        txtCorreo = new JTextField();
        personalizarCampo(txtCorreo);

        JLabel lblPassword = crearEtiqueta("Contraseña");

        txtPassword = new JPasswordField();
        personalizarCampo(txtPassword);

        chkRecordar = new JCheckBox("Recordar sesión");
        chkRecordar.setForeground(SECUNDARIO);
        chkRecordar.setBackground(PANEL);
        chkRecordar.setFocusPainted(false);
        chkRecordar.setFont(new Font("SansSerif", Font.PLAIN, 12));

        JLabel recuperar = new JLabel("¿Olvidaste tu contraseña?");
        recuperar.setForeground(AZUL);
        recuperar.setFont(new Font("SansSerif", Font.PLAIN, 12));

        btnEntrar = new JButton("Iniciar sesión");
        btnEntrar.setFont(new Font("SansSerif", Font.BOLD, 14));
        btnEntrar.setForeground(Color.WHITE);
        btnEntrar.setBackground(AZUL);
        btnEntrar.setFocusPainted(false);
        btnEntrar.setBorderPainted(false);
        btnEntrar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnEntrar.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
        btnEntrar.setAlignmentX(Component.LEFT_ALIGNMENT);

        formulario.add(titulo);
        formulario.add(Box.createVerticalStrut(10));
        formulario.add(descripcion);

        formulario.add(Box.createVerticalStrut(35));
        formulario.add(lblCorreo);
        formulario.add(Box.createVerticalStrut(8));
        formulario.add(txtCorreo);

        formulario.add(Box.createVerticalStrut(22));
        formulario.add(lblPassword);
        formulario.add(Box.createVerticalStrut(8));
        formulario.add(txtPassword);

        formulario.add(Box.createVerticalStrut(15));
        formulario.add(chkRecordar);

        formulario.add(Box.createVerticalStrut(12));
        formulario.add(recuperar);

        formulario.add(Box.createVerticalStrut(30));
        formulario.add(btnEntrar);

        panel.add(formulario);
        btnEntrar.addActionListener(e -> {
            MainFrame ventana = new MainFrame();
            ventana.setVisible(true);
            dispose();
        });

        return panel;
    }

    private JLabel crearEtiqueta(String texto) {

        JLabel etiqueta = new JLabel(texto);
        etiqueta.setFont(new Font("SansSerif", Font.BOLD, 13));
        etiqueta.setForeground(TEXTO);

        return etiqueta;
    }

    private void personalizarCampo(JTextField campo) {

        campo.setFont(new Font("SansSerif", Font.PLAIN, 14));
        campo.setForeground(TEXTO);
        campo.setBackground(FONDO);
        campo.setCaretColor(TEXTO);
        campo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                        new Color(71, 85, 105)
                ),
                new EmptyBorder(10, 12, 10, 12)
        ));

        campo.setMaximumSize(new Dimension(
                Integer.MAX_VALUE, 43
        ));

        campo.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

}
