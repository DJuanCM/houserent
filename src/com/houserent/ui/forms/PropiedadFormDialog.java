package com.houserent.ui.forms;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class PropiedadFormDialog extends JDialog {

    private final Color FONDO = new Color(241, 245, 249);
    private final Color AZUL = new Color(37, 99, 235);
    private final Color TEXTO = new Color(30, 41, 59);

    public PropiedadFormDialog(JFrame padre) {

        super(padre, "Registrar nueva propiedad", true);

        setSize(750, 650);
        setLocationRelativeTo(padre);
        setMinimumSize(new Dimension(650, 550));

        construirInterfaz();
    }

    private void construirInterfaz() {

        JPanel principal = new JPanel(new BorderLayout(15, 15));
        principal.setBackground(FONDO);
        principal.setBorder(new EmptyBorder(25, 30, 25, 30));

        // ENCABEZADO
        JLabel titulo = new JLabel("Registrar propiedad");
        titulo.setFont(new Font("SansSerif", Font.BOLD, 24));
        titulo.setForeground(TEXTO);

        JLabel subtitulo = new JLabel(
                "Complete los datos generales del inmueble."
        );
        subtitulo.setFont(new Font("SansSerif", Font.PLAIN, 13));
        subtitulo.setForeground(new Color(100, 116, 139));

        JPanel encabezado = new JPanel();
        encabezado.setBackground(FONDO);
        encabezado.setLayout(new BoxLayout(encabezado, BoxLayout.Y_AXIS));

        encabezado.add(titulo);
        encabezado.add(Box.createVerticalStrut(7));
        encabezado.add(subtitulo);

        principal.add(encabezado, BorderLayout.NORTH);

        // FORMULARIO
        JPanel formulario = new JPanel(new GridLayout(0, 2, 15, 12));
        formulario.setBackground(FONDO);
        formulario.setBorder(new EmptyBorder(10, 0, 10, 0));

        formulario.add(crearCampo("Nombre de la propiedad"));
        formulario.add(crearCampo("Tipo de propiedad"));
        formulario.add(crearCampo("Cantidad de habitaciones"));
        formulario.add(crearCampo("Cantidad de baños"));
        formulario.add(crearCampo("Metros cuadrados"));
        formulario.add(crearCampo("Precio de alquiler"));
        formulario.add(crearCampo("Depósito"));
        formulario.add(crearCampo("Ciudad"));
        formulario.add(crearCampo("Sector"));
        formulario.add(crearCampo("Calle"));

        formulario.add(crearSelector("Estado", new String[]{
            "Disponible", "Alquilada", "Vendida", "En mantenimiento"
        }));

        formulario.add(crearSelector("Amueblada", new String[]{
            "Sí", "No"
        }));

        // AMENIDADES
        JPanel amenidades = new JPanel(new GridLayout(2, 2, 10, 8));
        amenidades.setBackground(FONDO);

        amenidades.add(new JCheckBox("Piscina"));
        amenidades.add(new JCheckBox("Parqueo"));
        amenidades.add(new JCheckBox("Seguridad 24 horas"));
        amenidades.add(new JCheckBox("Planta eléctrica"));

        for (Component componente : amenidades.getComponents()) {
            componente.setBackground(FONDO);
            componente.setForeground(TEXTO);
            componente.setFont(new Font("SansSerif", Font.PLAIN, 12));
        }

        JPanel panelAmenidades = new JPanel(new BorderLayout(5, 5));
        panelAmenidades.setBackground(FONDO);

        JLabel tituloAmenidades = new JLabel("Amenidades");
        tituloAmenidades.setFont(new Font("SansSerif", Font.BOLD, 12));
        tituloAmenidades.setForeground(TEXTO);

        panelAmenidades.add(tituloAmenidades, BorderLayout.NORTH);
        panelAmenidades.add(amenidades, BorderLayout.CENTER);

        formulario.add(panelAmenidades);
        formulario.add(new JLabel());

        // DESCRIPCIÓN
        JPanel panelDescripcion = new JPanel(new BorderLayout(5, 5));
        panelDescripcion.setBackground(FONDO);

        JLabel etiquetaDescripcion = new JLabel("Descripción del inmueble");
        etiquetaDescripcion.setFont(new Font("SansSerif", Font.BOLD, 12));
        etiquetaDescripcion.setForeground(TEXTO);

        JTextArea areaDescripcion = new JTextArea(4, 20);
        areaDescripcion.setFont(new Font("SansSerif", Font.PLAIN, 13));
        areaDescripcion.setLineWrap(true);
        areaDescripcion.setWrapStyleWord(true);

        JScrollPane scrollDescripcion = new JScrollPane(areaDescripcion);

        panelDescripcion.add(etiquetaDescripcion, BorderLayout.NORTH);
        panelDescripcion.add(scrollDescripcion, BorderLayout.CENTER);

        // ÁREA INFERIOR
// BOTONES
        JButton btnCancelar = new JButton("Cancelar");
        JButton btnGuardar = new JButton("Guardar propiedad");

        btnCancelar.setFont(new Font("SansSerif", Font.BOLD, 13));
        btnGuardar.setFont(new Font("SansSerif", Font.BOLD, 13));

        btnCancelar.setFocusPainted(false);
        btnGuardar.setFocusPainted(false);

        btnCancelar.setBackground(Color.WHITE);
        btnCancelar.setForeground(TEXTO);

        btnGuardar.setBackground(AZUL);
        btnGuardar.setForeground(Color.WHITE);

        btnCancelar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnGuardar.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // ACCIONES VISUALES
        btnCancelar.addActionListener(e -> dispose());

        btnGuardar.addActionListener(e -> {
            JOptionPane.showMessageDialog(
                    this,
                    "Formulario completado visualmente.\n"
                    + "Los datos no se almacenarán.",
                    "HOUSE RENT",
                    JOptionPane.INFORMATION_MESSAGE
            );
            dispose();
        });

        // PANEL DE BOTONES
        JPanel panelBotones = new JPanel(
                new FlowLayout(FlowLayout.RIGHT, 10, 0)
        );
        panelBotones.setBackground(FONDO);

        panelBotones.add(btnCancelar);
        panelBotones.add(btnGuardar);

        // ÁREA INFERIOR
        JPanel inferior = new JPanel(new BorderLayout(10, 15));
        inferior.setBackground(FONDO);

        inferior.add(panelDescripcion, BorderLayout.CENTER);
        inferior.add(panelBotones, BorderLayout.SOUTH);
        // SCROLL DEL FORMULARIO
        JScrollPane scrollFormulario = new JScrollPane(formulario);
        scrollFormulario.setBorder(null);
        scrollFormulario.getViewport().setBackground(FONDO);

        principal.add(scrollFormulario, BorderLayout.CENTER);
        principal.add(inferior, BorderLayout.SOUTH);

        add(principal);
    }

    // MÉTODO PARA CREAR CAMPOS DE TEXTO
    private JPanel crearCampo(String nombre) {

        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.setBackground(FONDO);

        JLabel etiqueta = new JLabel(nombre);
        etiqueta.setFont(new Font("SansSerif", Font.BOLD, 12));
        etiqueta.setForeground(TEXTO);

        JTextField campo = new JTextField();
        campo.setPreferredSize(new Dimension(200, 38));
        campo.setFont(new Font("SansSerif", Font.PLAIN, 13));

        panel.add(etiqueta, BorderLayout.NORTH);
        panel.add(campo, BorderLayout.CENTER);

        return panel;
    }

    // MÉTODO PARA CREAR SELECTORES
    private JPanel crearSelector(String nombre, String[] opciones) {

        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.setBackground(FONDO);

        JLabel etiqueta = new JLabel(nombre);
        etiqueta.setFont(new Font("SansSerif", Font.BOLD, 12));
        etiqueta.setForeground(TEXTO);

        JComboBox<String> selector = new JComboBox<>(opciones);
        selector.setPreferredSize(new Dimension(200, 38));
        selector.setFont(new Font("SansSerif", Font.PLAIN, 13));

        panel.add(etiqueta, BorderLayout.NORTH);
        panel.add(selector, BorderLayout.CENTER);

        return panel;
    }
}
