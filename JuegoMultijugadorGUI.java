import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Collections;

public class JuegoMultijugadorGUI extends JFrame {
    private ArrayList<PreguntaGUI> preguntasDisponibles;
    private CategoriaGUI[] categoriasDisponibles;
    private JugadorGUI[] jugadores;
    private int jugadorActual;
    private ArrayList<PreguntaGUI> preguntasActuales;
    private int preguntaActual;
    
    // Componentes de la interfaz
    private JLabel lblJugadorActual;
    private JLabel lblNumeroPregunta;
    private JEditorPane lblEnunciado;
    private JLabel lblCategoria;
    private JLabel lblImagenCategoria;
    private JRadioButton[] opciones;
    private ButtonGroup grupoOpciones;
    private JButton btnSiguiente;
    private JButton btnVolverMenu;
    private JProgressBar barraProgreso;
    private JLabel lblPuntuacion;
    
    public JuegoMultijugadorGUI(CategoriaGUI[] categorias, JugadorGUI[] jugadores) {
        this.categoriasDisponibles = categorias;
        this.jugadores = jugadores;
        this.jugadorActual = 0;
        this.preguntaActual = 0;
        this.preguntasDisponibles = new ArrayList<>();
        
        // Cargar todas las preguntas de todas las categorías
        for (CategoriaGUI categoria : categorias) {
            for (PreguntaGUI pregunta : categoria.getPreguntas()) {
                preguntasDisponibles.add(pregunta);
            }
        }
        
        // Iniciar con el primer jugador
        generarPreguntasParaJugador();
        
        initComponents();
        setupLayout();
        setupEventListeners();
        configurarVentana();
        mostrarPregunta();
    }
    
    private void generarPreguntasParaJugador() {
        preguntasActuales = new ArrayList<>(preguntasDisponibles);
        Collections.shuffle(preguntasActuales);
        preguntasActuales = new ArrayList<>(preguntasActuales.subList(0, Math.min(10, preguntasActuales.size())));
        preguntaActual = 0;
    }
    
    private void initComponents() {
        // Etiqueta del jugador actual
        lblJugadorActual = new JLabel();
        lblJugadorActual.setFont(new Font("Arial", Font.BOLD, 16));
        lblJugadorActual.setForeground(new Color(231, 76, 60));
        
        // Etiqueta del número de pregunta
        lblNumeroPregunta = new JLabel();
        lblNumeroPregunta.setFont(new Font("Arial", Font.BOLD, 14));
        lblNumeroPregunta.setForeground(new Color(52, 152, 219));
        
        // Etiqueta de la categoría
        lblCategoria = new JLabel();
        lblCategoria.setFont(new Font("Arial", Font.ITALIC, 12));
        lblCategoria.setForeground(new Color(155, 89, 182));
        
        // Enunciado (ahora JEditorPane para soporte HTML y wrap automático)
        lblEnunciado = new JEditorPane();
        lblEnunciado.setContentType("text/html");
        lblEnunciado.setEditable(false);
        lblEnunciado.setOpaque(false); // deja que el fondo del panel se vea
        lblEnunciado.putClientProperty(JEditorPane.HONOR_DISPLAY_PROPERTIES, Boolean.TRUE);
        lblEnunciado.setFont(new Font("Arial", Font.BOLD, 18));
        lblEnunciado.setForeground(new Color(44, 62, 80));
        lblEnunciado.setFocusable(false);

        
        // Opciones de respuesta
        opciones = new JRadioButton[4];
        grupoOpciones = new ButtonGroup();
        
        for (int i = 0; i < 4; i++) {
            opciones[i] = new JRadioButton();
            opciones[i].setFont(new Font("Arial", Font.PLAIN, 14));
            opciones[i].setBackground(Color.WHITE);
            opciones[i].setForeground(new Color(44, 62, 80));
            opciones[i].setCursor(new Cursor(Cursor.HAND_CURSOR));
            grupoOpciones.add(opciones[i]);
        }
        
        // Botón siguiente
        btnSiguiente = new JButton("SIGUIENTE");
        btnSiguiente.setFont(new Font("Arial", Font.BOLD, 14));
        btnSiguiente.setBackground(new Color(46, 204, 113));
        btnSiguiente.setForeground(Color.WHITE);
        btnSiguiente.setPreferredSize(new Dimension(150, 40));
        btnSiguiente.setFocusPainted(false);
        btnSiguiente.setBorderPainted(false);
        btnSiguiente.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // Botón volver al menú
        btnVolverMenu = new JButton("MENU");
        btnVolverMenu.setFont(new Font("Arial", Font.BOLD, 12));
        btnVolverMenu.setBackground(new Color(149, 165, 166));
        btnVolverMenu.setForeground(Color.WHITE);
        btnVolverMenu.setPreferredSize(new Dimension(100, 35));
        btnVolverMenu.setFocusPainted(false);
        btnVolverMenu.setBorderPainted(false);
        btnVolverMenu.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // Barra de progreso
        barraProgreso = new JProgressBar(0, 10);
        barraProgreso.setStringPainted(true);
        barraProgreso.setString("Pregunta 0 de 10");
        barraProgreso.setFont(new Font("Arial", Font.PLAIN, 12));
        barraProgreso.setForeground(new Color(52, 152, 219));
        
        // Etiqueta de puntuación
        lblPuntuacion = new JLabel();
        lblPuntuacion.setFont(new Font("Arial", Font.BOLD, 14));
        lblPuntuacion.setForeground(new Color(231, 76, 60));
        
        // Etiqueta para imagen de categoría
        lblImagenCategoria = new JLabel();
        lblImagenCategoria.setHorizontalAlignment(SwingConstants.CENTER);
        lblImagenCategoria.setVerticalAlignment(SwingConstants.CENTER);
        lblImagenCategoria.setPreferredSize(new Dimension(150, 150));
        lblImagenCategoria.setBackground(new Color(240, 240, 240));
        lblImagenCategoria.setOpaque(true);
        lblImagenCategoria.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200), 2));
    }
    
    private void setupLayout() {
        setLayout(new BorderLayout());
        
        JPanel panelPrincipal = new JPanel();
        panelPrincipal.setLayout(new BorderLayout());
        panelPrincipal.setBackground(Color.WHITE);
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        
        // Panel superior con efecto de separación (jugador, progreso y puntuación)
        JPanel panelSuperior = new JPanel(new BorderLayout());
        panelSuperior.setBackground(Color.WHITE);
        panelSuperior.setPreferredSize(new Dimension(0, 80));
        
        JPanel panelInfo = new JPanel(new BorderLayout());
        panelInfo.setBackground(Color.WHITE);
        lblJugadorActual.setFont(new Font("Arial", Font.BOLD, 16));
        lblJugadorActual.setForeground(Color.BLACK);
        lblPuntuacion.setFont(new Font("Arial", Font.BOLD, 16));
        lblPuntuacion.setForeground(Color.BLACK);
        panelInfo.add(lblJugadorActual, BorderLayout.WEST);
        panelInfo.add(lblPuntuacion, BorderLayout.EAST);
        
        panelSuperior.add(panelInfo, BorderLayout.NORTH);
        panelSuperior.add(barraProgreso, BorderLayout.SOUTH);
        panelSuperior.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, new Color(220, 220, 220)));
        
        // Panel de la pregunta con GridBagLayout para mejor control
        JPanel panelPregunta = new JPanel(new GridBagLayout());
        panelPregunta.setBackground(Color.WHITE);
        
        // Borde elegante
        panelPregunta.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(189, 195, 199), 2),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.weightx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 5, 5, 5);
        
        // Número de pregunta
        lblNumeroPregunta.setFont(new Font("Arial", Font.BOLD, 12));
        lblNumeroPregunta.setForeground(new Color(100, 100, 100));
        gbc.gridy = 0;
        gbc.insets = new Insets(0, 5, 10, 5);
        panelPregunta.add(lblNumeroPregunta, gbc);
        
        // Categoría
        lblCategoria.setFont(new Font("Arial", Font.ITALIC, 12));
        gbc.gridy = 1;
        gbc.insets = new Insets(0, 5, 15, 5);
        panelPregunta.add(lblCategoria, gbc);
        
        // Enunciado (usar GridBag con fill BOTH y peso vertical para permitir wrap)
        lblEnunciado.setFont(new Font("Arial", Font.BOLD, 14)); // Reducido a 14 para mejor wrap
        gbc.gridy = 2;
        gbc.insets = new Insets(5, 5, 20, 5);

        // permitir que el enunciado use varias líneas y expanda verticalmente
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 1.0;
        gbc.weighty = 0.3; // Aumentado a 0.3 para dar más espacio vertical

        JScrollPane enunciadoScroll = new JScrollPane(lblEnunciado);
        enunciadoScroll.setBorder(null);
        enunciadoScroll.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        enunciadoScroll.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED);
        enunciadoScroll.getViewport().setOpaque(false);
        enunciadoScroll.setOpaque(false);
        enunciadoScroll.setMinimumSize(new Dimension(400, 120)); // Mínimo de altura para preguntas largas
        panelPregunta.add(enunciadoScroll, gbc);

        // después de esto, restaurar fill si lo necesitás para las opciones
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weighty = 0;
        
        // Opciones
        for (int i = 0; i < opciones.length; i++) {
            opciones[i].setFont(new Font("Arial", Font.PLAIN, 13));
            opciones[i].setFocusPainted(false);
            gbc.gridy = 3 + i;
            gbc.insets = new Insets(8, 5, 8, 5);
            panelPregunta.add(opciones[i], gbc);
        }
        
        // Espacio flexible al final
        gbc.gridy = 7;
        gbc.weighty = 1;
        panelPregunta.add(Box.createVerticalBox(), gbc);
        
        // Panel con scroll si es necesario
        JScrollPane scrollPane = new JScrollPane(panelPregunta);
        scrollPane.setBackground(Color.WHITE);
        scrollPane.getViewport().setBackground(Color.WHITE);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        
        // Panel inferior con botones estilizados
        JPanel panelInferior = new JPanel(new BorderLayout());
        panelInferior.setBackground(Color.WHITE);
        panelInferior.setBorder(BorderFactory.createEmptyBorder(15, 0, 0, 0));
        panelInferior.setPreferredSize(new Dimension(0, 50));
        
        // Botón volver con estilo
        btnVolverMenu.setFont(new Font("Arial", Font.BOLD, 12));
        btnVolverMenu.setBackground(new Color(231, 76, 60));
        btnVolverMenu.setForeground(Color.WHITE);
        btnVolverMenu.setPreferredSize(new Dimension(120, 35));
        btnVolverMenu.setFocusPainted(false);
        btnVolverMenu.setBorderPainted(false);
        btnVolverMenu.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // Botón siguiente con estilo
        btnSiguiente.setFont(new Font("Arial", Font.BOLD, 12));
        btnSiguiente.setForeground(Color.WHITE);
        btnSiguiente.setPreferredSize(new Dimension(120, 35));
        btnSiguiente.setFocusPainted(false);
        btnSiguiente.setBorderPainted(false);
        btnSiguiente.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        panelInferior.add(btnVolverMenu, BorderLayout.WEST);
        panelInferior.add(btnSiguiente, BorderLayout.EAST);
        
        // Panel central que contiene pregunta e imagen lado a lado
        JPanel panelCentral = new JPanel(new BorderLayout());
        panelCentral.setBackground(Color.WHITE);
        
        // Panel lateral para la imagen de categoría
        JPanel panelLateral = new JPanel(new BorderLayout());
        panelLateral.setBackground(Color.WHITE);
        panelLateral.setBorder(BorderFactory.createEmptyBorder(0, 15, 0, 0));
        panelLateral.add(lblImagenCategoria, BorderLayout.CENTER);
        panelLateral.setPreferredSize(new Dimension(130, 0));
        
        // Agregar pregunta e imagen al panel central
        panelCentral.add(scrollPane, BorderLayout.CENTER);
        panelCentral.add(panelLateral, BorderLayout.EAST);
        
        // Agregar todo al panel principal
        panelPrincipal.add(panelSuperior, BorderLayout.NORTH);
        panelPrincipal.add(panelCentral, BorderLayout.CENTER);
        panelPrincipal.add(panelInferior, BorderLayout.SOUTH);
        
        add(panelPrincipal);
    }
    
    private void setupEventListeners() {
        btnSiguiente.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                procesarRespuesta();
            }
        });
        
        btnVolverMenu.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                volverAlMenu();
            }
        });
        
        for (JRadioButton opcion : opciones) {
            opcion.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    btnSiguiente.setEnabled(true);
                }
            });
        }
    }
    
    private void configurarVentana() {
        setTitle("Carrera de Mentes - Multijugador");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(950, 550);
        setLocationRelativeTo(null);
        setResizable(false);
    }
    
    private void mostrarPregunta() {
        if (preguntaActual < preguntasActuales.size()) {
            PreguntaGUI pregunta = preguntasActuales.get(preguntaActual);
            
            // Encontrar la categoría de la pregunta
            String categoriaActual = encontrarCategoriaPregunta(pregunta);
            
            // Cambiar colores según la categoría
            cambiarTemaSegunCategoria(categoriaActual);
            
            // Actualizar imagen de categoría
            actualizarImagenCategoria(categoriaActual);
            
            lblJugadorActual.setText("Jugador: " + jugadores[jugadorActual].getNombre());
            lblNumeroPregunta.setText("PREGUNTA " + (preguntaActual + 1) + " de 10");
            lblCategoria.setText("Categoria: " + categoriaActual);
            // Usar HTML para mostrar en línea horizontal sin saltos
            String textoHtml = "<html><body style='text-align:left; font-size:13pt; margin:0; padding:0; white-space:nowrap;'>" + pregunta.getEnunciado() + "</body></html>";
            lblEnunciado.setText(textoHtml);

            // para asegurar que el scroll vuelva arriba cuando cambie la pregunta
            lblEnunciado.setCaretPosition(0);
            lblPuntuacion.setText("Puntos: " + jugadores[jugadorActual].getPuntuacion());
            
            String[] opcionesPregunta = pregunta.getOpciones();
            for (int i = 0; i < opciones.length; i++) {
                opciones[i].setText(opcionesPregunta[i]);
                opciones[i].setSelected(false);
            }
            
            // Actualizar barra de progreso
            barraProgreso.setValue(preguntaActual + 1);
            barraProgreso.setString("Pregunta " + (preguntaActual + 1) + " de 10");
            
            btnSiguiente.setEnabled(false);
            
            if (preguntaActual == preguntasActuales.size() - 1) {
                btnSiguiente.setText("FINALIZAR");
            } else {
                btnSiguiente.setText("SIGUIENTE");
            }
        }
    }
    
    private void cambiarTemaSegunCategoria(String categoria) {
        JPanel panelPrincipal = (JPanel) getContentPane();
        Color colorFondo;
        Color colorBorde;
        Color colorCategoria;
        Color colorTexto;
        Color colorAccento;
        
        switch(categoria) {
            case "Martin Fierro":
                // Paleta: Marrones y tonos tierra (gauchesco) - versión más clara
                colorFondo = new Color(160, 115, 70);      // Marron más claro
                colorBorde = new Color(200, 150, 90);      // Borde más claro
                colorCategoria = new Color(220, 190, 150); // Categoría más clara
                colorTexto = new Color(80, 50, 25);        // Texto oscuro para contraste
                colorAccento = new Color(185, 140, 90);    // Acento más claro
                break;
            case "La Isla Desierta":
                // Paleta: Arena y playa (naturaleza salvaje)
                colorFondo = new Color(255, 250, 205);    // Lemon chiffon
                colorBorde = new Color(218, 165, 32);     // Goldenrod
                colorCategoria = new Color(184, 134, 11); // Dark goldenrod
                colorTexto = new Color(139, 69, 19);      // Saddle brown
                colorAccento = new Color(255, 228, 181);  // Bisque
                break;
            case "Cuanto Vale una Heladera":
                // Paleta: Azules celestes (tecnología, modernidad)
                colorFondo = new Color(173, 216, 230);    // Light blue
                colorBorde = new Color(30, 144, 255);     // Dodger blue
                colorCategoria = new Color(0, 102, 204);  // Azul oscuro
                colorTexto = new Color(25, 25, 112);      // Midnight blue
                colorAccento = new Color(135, 206, 250);  // Light sky blue
                break;
            case "El Idioma de los Argentinos":
                // Paleta: Grises sofisticados (intelectual)
                colorFondo = new Color(220, 220, 220);    // Gris claro
                colorBorde = new Color(105, 105, 105);    // Dim gray
                colorCategoria = new Color(60, 60, 60);   // Gris muy oscuro
                colorTexto = new Color(40, 40, 40);       // Casi negro
                colorAccento = new Color(169, 169, 169);  // Dark gray
                break;
            default:
                colorFondo = Color.WHITE;
                colorBorde = new Color(189, 195, 199);
                colorCategoria = new Color(155, 89, 182);
                colorTexto = new Color(44, 62, 80);
                colorAccento = new Color(189, 195, 199);
        }
        
        // Actualizar color de fondo principal
        panelPrincipal.setBackground(colorFondo);
        
        // Actualizar color de borde de la pregunta con estilo decorativo
        JPanel panelPregunta = findPanelPregunta(panelPrincipal);
        if (panelPregunta != null) {
            panelPregunta.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(colorBorde, 3),
                    BorderFactory.createLineBorder(colorAccento, 1)
                ),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
            ));
            panelPregunta.setBackground(colorFondo);
        }
        
        // Actualizar color de la etiqueta de categoría con estilo
        lblCategoria.setForeground(colorCategoria);
        lblCategoria.setFont(new Font("Arial", Font.BOLD | Font.ITALIC, 13));
        
        // Actualizar color del enunciado según categoría
        lblEnunciado.setForeground(colorTexto);
        lblEnunciado.setFont(new Font("Arial", Font.BOLD, 12));
        
        // Actualizar colores de los radio buttons con mejor contraste
        for (JRadioButton opcion : opciones) {
            opcion.setBackground(colorFondo);
            opcion.setForeground(colorTexto);
            opcion.setFont(new Font("Arial", Font.PLAIN, 14));
        }
        
        // Actualizar botón siguiente con colores armónicos
        btnSiguiente.setBackground(colorBorde);
        btnSiguiente.setForeground(colorTexto);
        
        // Mantener indicadores de jugador y puntuación siempre en negro
        lblJugadorActual.setForeground(Color.BLACK);
        lblPuntuacion.setForeground(Color.BLACK);
        
        // Revalidar y repintar
        panelPrincipal.revalidate();
        panelPrincipal.repaint();
    }
    
    private JPanel findPanelPregunta(Container container) {
        for (Component comp : container.getComponents()) {
            if (comp instanceof JPanel) {
                JPanel panel = (JPanel) comp;
                // Buscar el panel que contiene el lblEnunciado
                if (containsComponent(panel, lblEnunciado)) {
                    return panel;
                }
                JPanel result = findPanelPregunta(panel);
                if (result != null) {
                    return result;
                }
            }
        }
        return null;
    }
    
    private boolean containsComponent(Container container, Component target) {
        for (Component comp : container.getComponents()) {
            if (comp == target) {
                return true;
            }
            if (comp instanceof Container) {
                if (containsComponent((Container) comp, target)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    private String encontrarCategoriaPregunta(PreguntaGUI pregunta) {
        for (CategoriaGUI categoria : categoriasDisponibles) {
            for (PreguntaGUI p : categoria.getPreguntas()) {
                if (p == pregunta) {
                    return categoria.getNombre();
                }
            }
        }
        return "Desconocida";
    }
    
    private void procesarRespuesta() {
        int respuestaSeleccionada = -1;
        for (int i = 0; i < opciones.length; i++) {
            if (opciones[i].isSelected()) {
                respuestaSeleccionada = i;
                break;
            }
        }
        
        if (respuestaSeleccionada == -1) {
            JOptionPane.showMessageDialog(this, "Por favor, selecciona una respuesta.", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        PreguntaGUI pregunta = preguntasActuales.get(preguntaActual);
        boolean esCorrecta = pregunta.esCorrecta(respuestaSeleccionada);
        
        if (esCorrecta) {
            jugadores[jugadorActual].sumarPuntos(10);
            jugadores[jugadorActual].incrementarPreguntasCorrectas();
            JOptionPane.showMessageDialog(this, "CORRECTO! +10 puntos", "Respuesta Correcta", JOptionPane.INFORMATION_MESSAGE);
        } else {
            String respuestaCorrecta = pregunta.getOpciones()[pregunta.getRespuestaCorrecta()];
            JOptionPane.showMessageDialog(this, "Incorrecto. La respuesta correcta era:\n" + respuestaCorrecta, "Respuesta Incorrecta", JOptionPane.ERROR_MESSAGE);
        }
        
        preguntaActual++;
        if (preguntaActual < preguntasActuales.size()) {
            mostrarPregunta();
        } else {
            // Pasar al siguiente jugador o mostrar resultados finales
            jugadorActual++;
            if (jugadorActual < jugadores.length) {
                preguntaActual = 0;
                generarPreguntasParaJugador();
                mostrarPregunta();
            } else {
                mostrarResultadosFinales();
            }
        }
    }
    
    private void mostrarResultadosFinales() {
        StringBuilder resultados = new StringBuilder("RESULTADOS FINALES:\n\n");
        
        // Ordenar jugadores por puntuación (burbuja simple)
        JugadorGUI[] jugadoresOrdenados = jugadores.clone();
        for (int i = 0; i < jugadoresOrdenados.length - 1; i++) {
            for (int j = 0; j < jugadoresOrdenados.length - i - 1; j++) {
                if (jugadoresOrdenados[j].getPuntuacion() < jugadoresOrdenados[j + 1].getPuntuacion()) {
                    JugadorGUI temp = jugadoresOrdenados[j];
                    jugadoresOrdenados[j] = jugadoresOrdenados[j + 1];
                    jugadoresOrdenados[j + 1] = temp;
                }
            }
        }
        
        for (int i = 0; i < jugadoresOrdenados.length; i++) {
            resultados.append((i + 1)).append(". ").append(jugadoresOrdenados[i].getNombre())
                    .append(" - ").append(jugadoresOrdenados[i].getPuntuacion()).append(" puntos")
                    .append(" (").append(jugadoresOrdenados[i].getPreguntasCorrectas()).append("/10)\n");
        }
        
        resultados.append("\nGANADOR: ").append(jugadoresOrdenados[0].getNombre());
        
        int opcion = JOptionPane.showOptionDialog(
            this,
            resultados.toString(),
            "Resultados Finales",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.INFORMATION_MESSAGE,
            null,
            new String[]{"Jugar de nuevo", "Volver al menu"},
            "Jugar de nuevo"
        );
        
        if (opcion == 0) {
            dispose();
            SwingUtilities.invokeLater(() -> {
                new SeleccionJugadoresGUI(categoriasDisponibles).setVisible(true);
            });
        } else {
            volverAlMenu();
        }
    }
    
    private void volverAlMenu() {
        dispose();
        SwingUtilities.invokeLater(() -> {
            new MenuPrincipalGUI().setVisible(true);
        });
    }
    
    private void actualizarImagenCategoria(String categoria) {
        // Limpiar texto anterior
        lblImagenCategoria.setText("");
        lblImagenCategoria.setIcon(null);
        
        String rutaImagen = "";
        
        switch(categoria) {
            case "Martin Fierro":
                rutaImagen = "imagenes/martinfierro.png";
                lblImagenCategoria.setBackground(new Color(160, 115, 70));
                break;
            case "La Isla Desierta":
                rutaImagen = "imagenes/mulato.png";
                lblImagenCategoria.setBackground(new Color(255, 250, 205));
                break;
            case "Cuanto Vale una Heladera":
                rutaImagen = "imagenes/vieja.png";
                lblImagenCategoria.setBackground(new Color(173, 216, 230));
                break;
            case "El Idioma de los Argentinos":
                rutaImagen = "imagenes/borges.png";
                lblImagenCategoria.setBackground(new Color(220, 220, 220));
                break;
            default:
                lblImagenCategoria.setBackground(new Color(240, 240, 240));
                lblImagenCategoria.setText(categoria);
                lblImagenCategoria.setFont(new Font("Arial", Font.BOLD, 14));
                lblImagenCategoria.setForeground(new Color(100, 100, 100));
                return;
        }
        
        // Intentar cargar la imagen
        try {
            ImageIcon icon = new ImageIcon(rutaImagen);
            
            // Escalar la imagen al tamaño del panel (150x150)
            if (icon.getIconWidth() > 0) {
                Image img = icon.getImage();
                Image scaledImg = img.getScaledInstance(150, 150, Image.SCALE_SMOOTH);
                icon = new ImageIcon(scaledImg);
                lblImagenCategoria.setIcon(icon);
                lblImagenCategoria.setFont(new Font("Arial", Font.PLAIN, 12));
            } else {
                // Si la imagen no se puede cargar, mostrar el nombre
                lblImagenCategoria.setText("📷 " + categoria);
                lblImagenCategoria.setFont(new Font("Arial", Font.BOLD, 12));
                lblImagenCategoria.setForeground(new Color(100, 100, 100));
            }
        } catch (Exception e) {
            // Si hay error, mostrar el nombre de la categoría
            lblImagenCategoria.setText("📷 " + categoria);
            lblImagenCategoria.setFont(new Font("Arial", Font.BOLD, 12));
            lblImagenCategoria.setForeground(new Color(100, 100, 100));
        }
    }
}