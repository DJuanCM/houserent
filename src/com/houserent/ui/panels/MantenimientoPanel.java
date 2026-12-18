
package com.houserent.ui.panels;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

public class MantenimientoPanel extends JPanel {

    private final Color AZUL = new Color(30, 64, 175);
    private final Color FONDO = new Color(241, 245, 249);
    private final Color TEXTO = new Color(30, 41, 59);

    private JTable tabla;

    public MantenimientoPanel() {
        setLayout(new BorderLayout(0, 20));
        setBackground(FONDO);
        setBorder(new EmptyBorder(25, 30, 25, 30));

        crearEncabezado();
        crearTabla();
    }

    private void crearEncabezado() {
        JPanel encabezado = new JPanel(new BorderLayout());
        encabezado.setOpaque(false);

        JPanel textos = new JPanel();
        textos.setLayout(new BoxLayout(textos, BoxLayout.Y_AXIS));
        textos.setOpaque(false);

        JLabel titulo = new JLabel("Mantenimiento");
        titulo.setFont(new Font("SansSerif", Font.BOLD, 26));
        titulo.setForeground(TEXTO);

        JLabel descripcion = new JLabel(
                "Administra las solicitudes de mantenimiento de las propiedades."
        );
        descripcion.setFont(new Font("SansSerif", Font.PLAIN, 13));
        descripcion.setForeground(new Color(100, 116, 139));

        textos.add(titulo);
        textos.add(Box.createVerticalStrut(5));
        textos.add(descripcion);

        JButton btnNueva = new JButton("+ Nueva solicitud");
        btnNueva.setFont(new Font("SansSerif", Font.BOLD, 13));
        btnNueva.setForeground(Color.WHITE);
        btnNueva.setBackground(AZUL);
        btnNueva.setFocusPainted(false);
        btnNueva.setBorderPainted(false);
        btnNueva.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnNueva.setPreferredSize(new Dimension(165, 40));

        btnNueva.addActionListener(e -> mostrarFormulario());

        encabezado.add(textos, BorderLayout.WEST);
        encabezado.add(btnNueva, BorderLayout.EAST);

        add(encabezado, BorderLayout.NORTH);
    }

    private void crearTabla() {
        JPanel contenedor = new JPanel(new BorderLayout(0, 15));
        contenedor.setBackground(Color.WHITE);
        contenedor.setBorder(new EmptyBorder(20, 20, 20, 20));

        JPanel filtros = new JPanel(new BorderLayout(10, 0));
        filtros.setOpaque(false);

        JTextField buscar = new JTextField();
        buscar.setFont(new Font("SansSerif", Font.PLAIN, 13));
        buscar.setPreferredSize(new Dimension(250, 38));
        buscar.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(226, 232, 240)),
                new EmptyBorder(5, 10, 5, 10)
        ));
        buscar.setToolTipText("Buscar solicitud o propiedad");

        String[] estados = {
            "Todos los estados",
            "Pendiente",
            "En proceso",
            "Completado"
        };

        JComboBox<String> filtroEstado = new JComboBox<>(estados);
        filtroEstado.setPreferredSize(new Dimension(160, 38));

        filtros.add(buscar, BorderLayout.WEST);
        filtros.add(filtroEstado, BorderLayout.EAST);

        String[] columnas = {
            "ID", "Propiedad", "Descripción",
            "Fecha solicitud", "Responsable", "Costo", "Estado"
        };

        Object[][] datos = {
            {"M-001", "Casa Los Álamos", "Reparación de tubería",
                "02/12/2026", "Carlos Pérez", "RD$ 3,500", "Completado"},
            {"M-002", "Apartamento Central", "Falla eléctrica",
                "04/12/2026", "Luis García", "RD$ 5,000", "En proceso"},
            {"M-003", "Villa Esperanza", "Filtración en techo",
                "06/12/2026", "Pedro Díaz", "RD$ 8,000", "Pendiente"},
            {"M-004", "Casa Familiar", "Pintura interior",
                "07/12/2026", "José Martínez", "RD$ 6,500", "Completado"},
            {"M-005", "Apartamento Norte", "Reparación de puerta",
                "08/12/2026", "Carlos Pérez", "RD$ 2,000", "Pendiente"}
        };

        DefaultTableModel modelo = new DefaultTableModel(datos, columnas) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };

        tabla = new JTable(modelo);
        tabla.setRowHeight(42);
        tabla.setFont(new Font("SansSerif", Font.PLAIN, 12));
        tabla.setForeground(TEXTO);
        tabla.setGridColor(new Color(241, 245, 249));
        tabla.setSelectionBackground(new Color(219, 234, 254));
        tabla.setSelectionForeground(TEXTO);

        tabla.getTableHeader().setFont(
                new Font("SansSerif", Font.BOLD, 12)
        );
        tabla.getTableHeader().setBackground(new Color(248, 250, 252));
        tabla.getTableHeader().setForeground(TEXTO);
        tabla.getTableHeader().setPreferredSize(new Dimension(0, 40));

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBorder(BorderFactory.createLineBorder(
                new Color(226, 232, 240)
        ));

        buscar.getDocument().addDocumentListener(
                new javax.swing.event.DocumentListener() {
            public void insertUpdate(javax.swing.event.DocumentEvent e) {
                filtrar(buscar.getText(), filtroEstado.getSelectedItem().toString());
            }

            public void removeUpdate(javax.swing.event.DocumentEvent e) {
                filtrar(buscar.getText(), filtroEstado.getSelectedItem().toString());
            }

            public void changedUpdate(javax.swing.event.DocumentEvent e) {
                filtrar(buscar.getText(), filtroEstado.getSelectedItem().toString());
            }
        });

        filtroEstado.addActionListener(e ->
                filtrar(buscar.getText(), filtroEstado.getSelectedItem().toString())
        );

        contenedor.add(filtros, BorderLayout.NORTH);
        contenedor.add(scroll, BorderLayout.CENTER);

        add(contenedor, BorderLayout.CENTER);
    }

    private void filtrar(String texto, String estado) {
        javax.swing.table.TableRowSorter<DefaultTableModel> sorter =
                new javax.swing.table.TableRowSorter<>(
                        (DefaultTableModel) tabla.getModel()
                );

        tabla.setRowSorter(sorter);

        java.util.List<javax.swing.RowFilter<Object, Object>> filtros =
                new java.util.ArrayList<>();

        if (!texto.trim().isEmpty()) {
            filtros.add(javax.swing.RowFilter.regexFilter(
                    "(?i)" + java.util.regex.Pattern.quote(texto)
            ));
        }

        if (!estado.equals("Todos los estados")) {
            filtros.add(javax.swing.RowFilter.regexFilter(
                    "^" + java.util.regex.Pattern.quote(estado) + "$", 6
            ));
        }

        sorter.setRowFilter(
                javax.swing.RowFilter.andFilter(filtros)
        );
    }

    private void mostrarFormulario() {
        JOptionPane.showMessageDialog(
                this,
                "Formulario de nueva solicitud de mantenimiento.\n"
                + "Esta interfaz es demostrativa y no almacena datos.",
                "Nueva solicitud",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}
