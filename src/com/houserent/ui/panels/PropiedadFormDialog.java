
package com.houserent.ui.panels;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class PropiedadFormDialog extends JDialog {

    private final Color FONDO = new Color(241, 245, 249);
    private final Color BLANCO = Color.WHITE;
    private final Color TEXTO = new Color(30, 41, 59);
    private final Color AZUL = new Color(37, 99, 235);

    public PropiedadFormDialog(JFrame parent) {

        super(parent, "Nueva propiedad", true);

        setSize(750, 720);
        setLocationRelativeTo(parent);
        setResizable(false);

        construirInterfaz();
    }

    private void construirInterfaz() {

        JPanel principal = new JPanel(new BorderLayout(0, 15));
        principal.setBackground(FONDO);
        principal.setBorder(new EmptyBorder(25, 30, 20, 30));

        principal.add(crearEncabezado(), BorderLayout.NORTH);

        JPanel formulario = new JPanel();
        formulario.setLayout(new BoxLayout(formulario, BoxLayout.Y_AXIS));
        formulario.setBackground(FONDO);

        formulario.add(crearSeccionInformacion());
        formulario.add(Box.createVerticalStrut(15));
        formulario.add(crearSeccionUbicacion());
        formulario.add(Box.createVerticalStrut(15));
        formulario.add(crearSeccionAmenidades());
        formulario.add(Box.createVerticalStrut(15));
        formulario.add(crearSeccionDescripcion());

        JScrollPane scroll = new JScrollPane(formulario);
        scroll.setBorder(null);
        scroll.getVerticalScrollBar().setUnitIncrement(15);
        scroll.getViewport().setBackground(FONDO);

        principal.add(scroll, BorderLayout.CENTER);
        principal.add(crearBotones(), BorderLayout.SOUTH);

        add(principal);
    }

    private JPanel crearEncabezado() {

        JPanel panel = new JPanel();
        panel.setBackground(FONDO);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        JLabel titulo = new JLabel("Registrar propiedad");
        titulo.setFont(new Font("SansSerif", Font.BOLD, 24));
        titulo.setForeground(TEXTO);

        JLabel descripcion = new JLabel(
                "Completa los datos del inmueble que deseas registrar."
        );
        descripcion.setFont(new Font("SansSerif", Font.PLAIN, 12));
        descripcion.setForeground(new Color(100, 116, 139));

        panel.add(titulo);
        panel.add(Box.createVerticalStrut(7));
        panel.add(descripcion);

        return panel;
    }

    private JPanel crearSeccionInformacion() {

        JPanel panel = crearPanelSeccion("Información general");

        JTextField txtNombre = crearCampo();
        JComboBox<String> cmbTipo = new JComboBox<>(new String[]{
            "Casa", "Apartamento", "Villa", "Local comercial", "Terreno"
        });

        JTextField txtHabitaciones = crearCampo();
        JTextField txtBanos = crearCampo();
        JTextField txtMetros = crearCampo();
        JTextField txtPrecio = crearCampo();
        JTextField txtDeposito = crearCampo();

        JComboBox<String> cmbEstado = new JComboBox<>(new String[]{
            "Disponible", "Alquilada", "Vendida"
        });

        JCheckBox chkAmueblado = new JCheckBox("Sí, está amueblada");
        chkAmueblado.setBackground(BLANCO);
        chkAmueblado.setForeground(TEXTO);

        agregarCampo(panel, "Nombre de la propiedad", txtNombre, 0, 0);
        agregarCampo(panel, "Tipo de propiedad", cmbTipo, 1, 0);

        agregarCampo(panel, "Habitaciones", txtHabitaciones, 0, 1);
        agregarCampo(panel, "Baños", txtBanos, 1, 1);

        agregarCampo(panel, "Metros cuadrados", txtMetros, 0, 2);
        agregarCampo(panel, "Estado", cmbEstado, 1, 2);

        agregarCampo(panel, "Precio / alquiler", txtPrecio, 0, 3);
        agregarCampo(panel, "Depósito", txtDeposito, 1, 3);

        agregarCampo(panel, "Amueblado", chkAmueblado, 0, 4);

        return panel;
    }

    private JPanel crearSeccionUbicacion() {

        JPanel panel = crearPanelSeccion("Ubicación");

        JTextField txtCalle = crearCampo();
        JTextField txtSector = crearCampo();
        JTextField txtCiudad = crearCampo();

        agregarCampo(panel, "Calle", txtCalle, 0, 0);
        agregarCampo(panel, "Sector", txtSector, 1, 0);
        agregarCampo(panel, "Ciudad", txtCiudad, 0, 1);

        return panel;
    }

    private JPanel crearSeccionAmenidades() {

        JPanel panel = crearPanelSeccion("Servicios y amenidades");

        JCheckBox piscina = crearCheckbox("Piscina");
        JCheckBox parqueo = crearCheckbox("Parqueo");
        JCheckBox seguridad = crearCheckbox("Seguridad 24 horas");
        JCheckBox planta = crearCheckbox("Planta eléctrica");

        JPanel opciones = new JPanel(new GridLayout(2, 2, 10, 10));
        opciones.setBackground(BLANCO);

        opciones.add(piscina);
        opciones.add(parqueo);
        opciones.add(seguridad);
        opciones.add(planta);

        panel.add(opciones, BorderLayout.CENTER);

        return panel;
    }

    private JPanel crearSeccionDescripcion() {

        JPanel panel = crearPanelSeccion("Descripción");

        JTextArea txtDescripcion = new JTextArea(4, 20);
        txtDescripcion.setFont(new Font("SansSerif", Font.PLAIN, 13));
        txtDescripcion.setLineWrap(true);
        txtDescripcion.setWrapStyleWord(true);
        txtDescripcion.setBorder(new EmptyBorder(10, 10, 10, 10));

        JScrollPane scroll = new JScrollPane(txtDescripcion);
        scroll.setPreferredSize(new Dimension(600, 100));

        panel.add(scroll, BorderLayout.CENTER);

        return panel;
    }

    private JPanel crearPanelSeccion(String titulo) {

        JPanel panel = new JPanel(new BorderLayout(0, 15));
        panel.setBackground(BLANCO);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                        new Color(226, 232, 240)
                ),
                new EmptyBorder(18, 20, 18, 20)
        ));

        JLabel etiqueta = new JLabel(titulo);
        etiqueta.setFont(new Font("SansSerif", Font.BOLD, 15));
        etiqueta.setForeground(TEXTO);

        panel.add(etiqueta, BorderLayout.NORTH);

        return panel;
    }

    private void agregarCampo(
            JPanel panel,
            String titulo,
            JComponent campo,
            int columna,
            int fila
    ) {

        JPanel contenedor = new JPanel();
        contenedor.setBackground(BLANCO);
        contenedor.setLayout(new BoxLayout(contenedor, BoxLayout.Y_AXIS));

        JLabel etiqueta = new JLabel(titulo);
        etiqueta.setFont(new Font("SansSerif", Font.BOLD, 12));
        etiqueta.setForeground(TEXTO);

        campo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        campo.setPreferredSize(new Dimension(250, 38));

        contenedor.add(etiqueta);
        contenedor.add(Box.createVerticalStrut(7));
        contenedor.add(campo);

        GridBagLayout layout;

        if (!(panel.getLayout() instanceof GridBagLayout)) {
            layout = new GridBagLayout();
            panel.setLayout(layout);
        }

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.gridx = columna;
        gbc.gridy = fila;
        gbc.weightx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 5, 10, 12);

        panel.add(contenedor, gbc);
    }

    private JTextField crearCampo() {

        JTextField campo = new JTextField();

        campo.setFont(new Font("SansSerif", Font.PLAIN, 13));
        campo.setForeground(TEXTO);
        campo.setBackground(Color.WHITE);

        campo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                        new Color(203, 213, 225)
                ),
                new EmptyBorder(5, 10, 5, 10)
        ));

        return campo;
    }

    private JCheckBox crearCheckbox(String texto) {

        JCheckBox check = new JCheckBox(texto);
        check.setBackground(BLANCO);
        check.setForeground(TEXTO);
        check.setFont(new Font("SansSerif", Font.PLAIN, 12));

        return check;
    }

    private JPanel crearBotones() {

        JPanel panel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        panel.setBackground(FONDO);

        JButton cancelar = new JButton("Cancelar");
        JButton guardar = new JButton("Guardar propiedad");

        cancelar.setPreferredSize(new Dimension(110, 40));
        guardar.setPreferredSize(new Dimension(165, 40));

        cancelar.addActionListener(e -> dispose());

        guardar.setBackground(AZUL);
        guardar.setForeground(Color.WHITE);
        guardar.setFont(new Font("SansSerif", Font.BOLD, 12));
        guardar.setFocusPainted(false);
        guardar.setBorderPainted(false);

        panel.add(cancelar);
        panel.add(guardar);

        return panel;
    }
}
