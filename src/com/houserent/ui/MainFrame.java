package com.houserent.ui;

import com.houserent.ui.components.Header;
import com.houserent.ui.components.Sidebar;
import com.houserent.ui.panels.DashboardPanel;
import com.houserent.ui.panels.PropiedadesPanel;
import com.houserent.ui.panels.PropietarioPanel;
import com.houserent.ui.panels.PagosPanel;
import com.houserent.ui.panels.MantenimientoPanel;
import com.houserent.ui.panels.ReportesPanel;

import com.houserent.ui.panels.InquilinosPanel;
import com.houserent.ui.panels.VentasPanel;
import com.houserent.ui.panels.AlquileresPanel;

import java.awt.*;
import javax.swing.*;

public class MainFrame extends JFrame {

    private final Color CONTENIDO = new Color(241, 245, 249);

    private Sidebar sidebar;
    private Header header;

    private JPanel panelContenido;
    private CardLayout cardLayout;

    public MainFrame() {

        setTitle("HOUSE RENT | Sistema de Gestión");

        
System.out.println("Buscando icono...");

java.net.URL ruta = getClass().getResource("/com/houserent/images/ico.png");

System.out.println("Ruta encontrada: " + ruta);

if (ruta != null) {
    Image imagen = java.awt.Toolkit.getDefaultToolkit().getImage(ruta);
    setIconImage(imagen);
    System.out.println("Icono cargado.");
} else {
    System.out.println("ERROR: El archivo no está dentro de los recursos.");
}


        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(1000, 650));

        construirInterfaz();
    }

    private void construirInterfaz() {

        JPanel principal = new JPanel(new BorderLayout());

        header = new Header();

        cardLayout = new CardLayout();
        panelContenido = new JPanel(cardLayout);
        panelContenido.setBackground(CONTENIDO);
        panelContenido.add(new PropietarioPanel(), "Propietarios");
        panelContenido.add(new InquilinosPanel(), "Inquilinos");
        panelContenido.add(new VentasPanel(), "Ventas");
        panelContenido.add(new AlquileresPanel(), "Alquileres");
        panelContenido.add(new PagosPanel(), "Pagos");
        panelContenido.add(new MantenimientoPanel(), "Mantenimiento");
        panelContenido.add(new ReportesPanel(), "Reportes");

        // Pantallas disponibles
        panelContenido.add(new DashboardPanel(), "Inicio");
        panelContenido.add(new PropiedadesPanel(), "Propiedades");

        // Pantallas pendientes de desarrollar
        sidebar = new Sidebar(
                this::mostrarPantalla,
                this::cerrarSesion
        );

        JPanel areaTrabajo = new JPanel(new BorderLayout());

        areaTrabajo.add(header, BorderLayout.NORTH);
        areaTrabajo.add(panelContenido, BorderLayout.CENTER);

        principal.add(sidebar, BorderLayout.WEST);
        principal.add(areaTrabajo, BorderLayout.CENTER);

        add(principal);
    }

    private void mostrarPantalla(String pantalla) {

        cardLayout.show(panelContenido, pantalla);

        String descripcion = "Administración de "
                + pantalla.toLowerCase() + " del sistema.";

        if (pantalla.equals("Inicio")) {
            descripcion = "Bienvenido al sistema de gestión inmobiliaria.";
        }

        header.cambiarTitulo(pantalla, descripcion);
    }

    private void cerrarSesion() {

        LoginFrame login = new LoginFrame();
        login.setVisible(true);

        dispose();
    }
}
