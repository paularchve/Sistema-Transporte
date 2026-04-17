import javax.swing.*;
import java.awt.*;

public class VentanaPrincipal extends JFrame {

    private JPanel panelContenido;

    public VentanaPrincipal() {

        setTitle("Sistema de Transporte");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // 🎨 COLORES
        Color sidebarColor = new Color(40, 40, 40);
        Color fondo = new Color(245, 247, 250);

        // 🧱 SIDEBAR
        JPanel sidebar = new JPanel();
        sidebar.setBackground(sidebarColor);
        sidebar.setPreferredSize(new Dimension(200, getHeight()));
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));

        JLabel titulo = new JLabel("🚍 Sistema");
        titulo.setForeground(Color.WHITE);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titulo.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        sidebar.add(titulo);

        JButton btnBuses = crearBoton("Buses");
        JButton btnViajes = crearBoton("Viajes");
        JButton btnReportes = crearBoton("Reportes");
        JButton btnDatos = crearBoton("Datos");
        JButton btnSalir = crearBoton("Salir");

        sidebar.add(btnBuses);
        sidebar.add(btnViajes);
        sidebar.add(btnReportes);
        sidebar.add(btnDatos);
        sidebar.add(Box.createVerticalGlue());
        sidebar.add(btnSalir);

        // 🧩 PANEL CONTENIDO (CAMBIA DINÁMICAMENTE)
        panelContenido = new JPanel();
        panelContenido.setBackground(fondo);
        panelContenido.setLayout(new BorderLayout());

        panelContenido.add(crearInicio(), BorderLayout.CENTER);

        // 📌 EVENTOS
        btnBuses.addActionListener(e -> cambiarPanel(crearPantalla("Gestión de Buses")));
        btnViajes.addActionListener(e -> cambiarPanel(crearPantalla("Gestión de Viajes")));
        btnReportes.addActionListener(e -> cambiarPanel(crearPantalla("Reportes")));
        btnDatos.addActionListener(e -> cambiarPanel(crearPantalla("Datos")));
        btnSalir.addActionListener(e -> System.exit(0));

        add(sidebar, BorderLayout.WEST);
        add(panelContenido, BorderLayout.CENTER);
    }

    // 🔄 CAMBIAR PANEL CENTRAL
    private void cambiarPanel(JPanel nuevo) {
        panelContenido.removeAll();
        panelContenido.add(nuevo, BorderLayout.CENTER);
        panelContenido.revalidate();
        panelContenido.repaint();
    }

    // 🏠 PANTALLA INICIAL (cards)
    private JPanel crearInicio() {
        JPanel panel = new JPanel(new GridLayout(2, 2, 20, 20));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        panel.setBackground(new Color(245, 247, 250));

        panel.add(crearCard("Buses"));
        panel.add(crearCard("Viajes"));
        panel.add(crearCard("Reportes"));
        panel.add(crearCard("Datos"));

        return panel;
    }

    // 🧊 TARJETAS
    private JPanel crearCard(String texto) {
        JPanel card = new JPanel();
        card.setLayout(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createLineBorder(new Color(220, 220, 220)));

        JLabel label = new JLabel(texto);
        label.setFont(new Font("Segoe UI", Font.BOLD, 16));
        label.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        card.add(label, BorderLayout.NORTH);

        return card;
    }

    // 📄 PANTALLAS
    private JPanel crearPantalla(String titulo) {
        JPanel panel = new JPanel();
        panel.setBackground(new Color(245, 247, 250));
        panel.setLayout(new BorderLayout());

        JLabel label = new JLabel(titulo);
        label.setFont(new Font("Segoe UI", Font.BOLD, 22));
        label.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        panel.add(label, BorderLayout.NORTH);

        return panel;
    }

    // 🔘 BOTONES SIDEBAR
    private JButton crearBoton(String texto) {
        JButton btn = new JButton(texto);

        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));
        btn.setAlignmentX(Component.LEFT_ALIGNMENT);

        btn.setFocusPainted(false);
        btn.setBackground(new Color(40, 40, 40));
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        btn.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 10));

        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(new Color(70, 70, 70));
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(new Color(40, 40, 40));
            }
        });

        return btn;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new VentanaPrincipal().setVisible(true);
        });
    }
}