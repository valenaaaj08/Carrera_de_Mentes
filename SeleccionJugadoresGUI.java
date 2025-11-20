import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SeleccionJugadoresGUI extends JFrame {
    private JButton btnUnjugador;
    private JButton btnDosJugadores;
    private JButton btnCuatroJugadores;
    private JButton btnVolverMenu;
    private CategoriaGUI[] categorias;
    
    public SeleccionJugadoresGUI(CategoriaGUI[] categorias) {
        this.categorias = categorias;
        initComponents();
        setupLayout();
        setupEventListeners();
        configurarVentana();
    }
    
    private void initComponents() {
        btnUnjugador = new JButton("1 JUGADOR");
        btnDosJugadores = new JButton("2 JUGADORES");
        btnCuatroJugadores = new JButton("4 JUGADORES");
        btnVolverMenu = new JButton("VOLVER AL MENU");
        
        Font buttonFont = new Font("Arial", Font.BOLD, 16);
        Color buttonColor = new Color(52, 152, 219);
        Color buttonTextColor = Color.WHITE;
        
        JButton[] botones = {btnUnjugador, btnDosJugadores, btnCuatroJugadores};
        for (JButton boton : botones) {
            boton.setFont(buttonFont);
            boton.setBackground(buttonColor);
            boton.setForeground(buttonTextColor);
            boton.setPreferredSize(new Dimension(300, 50));
            boton.setFocusPainted(false);
            boton.setBorderPainted(false);
            boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        }
        
        btnVolverMenu.setFont(new Font("Arial", Font.BOLD, 12));
        btnVolverMenu.setBackground(new Color(149, 165, 166));
        btnVolverMenu.setForeground(Color.WHITE);
        btnVolverMenu.setPreferredSize(new Dimension(300, 40));
        btnVolverMenu.setFocusPainted(false);
        btnVolverMenu.setBorderPainted(false);
        btnVolverMenu.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }
    
    private void setupLayout() {
        setLayout(new BorderLayout());
        
        JPanel panelPrincipal = new JPanel();
        panelPrincipal.setLayout(new BorderLayout());
        panelPrincipal.setBackground(new Color(44, 62, 80));
        
        // Título
        JLabel titulo = new JLabel("SELECCIONA MODO DE JUEGO", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 28));
        titulo.setForeground(Color.WHITE);
        titulo.setBorder(BorderFactory.createEmptyBorder(30, 20, 20, 20));
        
        // Subtítulo
        JLabel subtitulo = new JLabel("Elige cuantos jugadores participaran", SwingConstants.CENTER);
        subtitulo.setFont(new Font("Arial", Font.ITALIC, 14));
        subtitulo.setForeground(new Color(189, 195, 199));
        
        JPanel panelTitulo = new JPanel(new BorderLayout());
        panelTitulo.setBackground(new Color(44, 62, 80));
        panelTitulo.add(titulo, BorderLayout.CENTER);
        panelTitulo.add(subtitulo, BorderLayout.SOUTH);
        
        // Panel de botones
        JPanel panelBotones = new JPanel(new GridBagLayout());
        panelBotones.setBackground(new Color(44, 62, 80));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(12, 20, 12, 20);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        gbc.gridy = 0;
        panelBotones.add(btnUnjugador, gbc);
        gbc.gridy = 1;
        panelBotones.add(btnDosJugadores, gbc);
        gbc.gridy = 2;
        panelBotones.add(btnCuatroJugadores, gbc);
        
        // Panel inferior
        JPanel panelInferior = new JPanel(new GridBagLayout());
        panelInferior.setBackground(new Color(44, 62, 80));
        GridBagConstraints gbcInferior = new GridBagConstraints();
        gbcInferior.insets = new Insets(15, 20, 30, 20);
        gbcInferior.fill = GridBagConstraints.HORIZONTAL;
        panelInferior.add(btnVolverMenu, gbcInferior);
        
        // Agregar componentes
        panelPrincipal.add(panelTitulo, BorderLayout.NORTH);
        panelPrincipal.add(panelBotones, BorderLayout.CENTER);
        panelPrincipal.add(panelInferior, BorderLayout.SOUTH);
        
        add(panelPrincipal);
    }
    
    private void setupEventListeners() {
        btnUnjugador.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                iniciarJuego(1);
            }
        });
        
        btnDosJugadores.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                iniciarJuego(2);
            }
        });
        
        btnCuatroJugadores.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                iniciarJuego(4);
            }
        });
        
        btnVolverMenu.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                volverAlMenu();
            }
        });
    }
    
    private void configurarVentana() {
        setTitle("Carrera de Mentes - Selecciona Modo");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 450);
        setLocationRelativeTo(null);
        setResizable(false);
    }
    
    private void iniciarJuego(int cantidadJugadores) {
        // Crear los nombres de los jugadores
        JugadorGUI[] jugadores = new JugadorGUI[cantidadJugadores];
        
        for (int i = 0; i < cantidadJugadores; i++) {
            String nombre = JOptionPane.showInputDialog(this, 
                "Ingresa el nombre del Jugador " + (i + 1) + ":", 
                "Jugador " + (i + 1));
            
            if (nombre == null || nombre.trim().isEmpty()) {
                nombre = "Jugador " + (i + 1);
            }
            
            jugadores[i] = new JugadorGUI(nombre);
        }
        
        dispose();
        SwingUtilities.invokeLater(() -> {
            new JuegoMultijugadorGUI(categorias, jugadores).setVisible(true);
        });
    }
    
    private void volverAlMenu() {
        dispose();
        SwingUtilities.invokeLater(() -> {
            new MenuPrincipalGUI().setVisible(true);
        });
    }
}