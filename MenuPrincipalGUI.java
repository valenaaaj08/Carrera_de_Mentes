import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;

public class MenuPrincipalGUI extends JFrame {
    private JButton btnJugar;
    private JButton btnInstrucciones;
    private JButton btnCreditos;
    private JButton btnSalir;
    
    public MenuPrincipalGUI() {
        initComponents();
        setupLayout();
        setupEventListeners();
        configurarVentana();
    }
    
    private void initComponents() {
        btnJugar = new JButton("JUGAR");
        btnInstrucciones = new JButton("HISTORIA");
        btnSalir = new JButton("SALIR");
        
        // Estilo de botones
        Font buttonFont = new Font("Arial", Font.BOLD, 16);
        Color buttonColor = new Color(52, 152, 219);
        Color buttonTextColor = Color.WHITE;
        
        JButton[] botones = {btnJugar, btnInstrucciones, btnSalir};
        for (JButton boton : botones) {
            boton.setFont(buttonFont);
            boton.setBackground(buttonColor);
            boton.setForeground(buttonTextColor);
            boton.setPreferredSize(new Dimension(300, 50));
            boton.setFocusPainted(false);
            boton.setBorderPainted(false);
            boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        }
        
        // Color especial para el botón de salir
        btnSalir.setBackground(new Color(231, 76, 60));
    }
    
    private void setupLayout() {
        setLayout(new BorderLayout());
        
        // Panel principal con fondo
        JPanel panelPrincipal = new JPanel();
        panelPrincipal.setLayout(new BorderLayout());
        panelPrincipal.setBackground(new Color(44, 62, 80));
        
        // Título
        JLabel titulo = new JLabel("CARRERA DE MENTES", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 32));
        titulo.setForeground(Color.WHITE);
        titulo.setBorder(BorderFactory.createEmptyBorder(40, 20, 20, 20));
        
        // Subtítulo
        JLabel subtitulo = new JLabel("Pon a prueba tus conocimientos!", SwingConstants.CENTER);
        subtitulo.setFont(new Font("Arial", Font.ITALIC, 16));
        subtitulo.setForeground(new Color(189, 195, 199));
        
        // Panel del título
        JPanel panelTitulo = new JPanel(new BorderLayout());
        panelTitulo.setBackground(new Color(44, 62, 80));
        panelTitulo.add(titulo, BorderLayout.CENTER);
        panelTitulo.add(subtitulo, BorderLayout.SOUTH);
        
        // Panel de botones
        JPanel panelBotones = new JPanel(new GridBagLayout());
        panelBotones.setBackground(new Color(44, 62, 80));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 20, 10, 20);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        gbc.gridy = 0;
        panelBotones.add(btnJugar, gbc);
        gbc.gridy = 1;
        panelBotones.add(btnInstrucciones, gbc);
        gbc.gridy = 2;
        panelBotones.add(btnSalir, gbc);
        
        // Agregar componentes al panel principal
        panelPrincipal.add(panelTitulo, BorderLayout.NORTH);
        panelPrincipal.add(panelBotones, BorderLayout.CENTER);
        
        // Espacio en la parte inferior
        JPanel panelInferior = new JPanel();
        panelInferior.setBackground(new Color(44, 62, 80));
        panelInferior.setPreferredSize(new Dimension(0, 50));
        panelPrincipal.add(panelInferior, BorderLayout.SOUTH);
        
        add(panelPrincipal);
    }
    
    private void setupEventListeners() {
        btnJugar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                iniciarJuego();
            }
        });
        
        btnInstrucciones.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mostrarInstrucciones();
            }
        });
        
        btnSalir.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                salirDelJuego();
            }
        });
    }
    
    private void configurarVentana() {
        setTitle("Carrera de Mentes");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 600);
        setLocationRelativeTo(null);
        setResizable(false);
        
        // Icono de la ventana (opcional)
        try {
            setIconImage(createIcon());
        } catch (Exception e) {
            // Si no se puede crear el icono, continúa sin él
        }
    }
    
    private Image createIcon() {
        // Crear un icono simple programáticamente
        int size = 32;
        Image icon = new BufferedImage(size, size, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = (Graphics2D) icon.getGraphics();
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2d.setColor(new Color(52, 152, 219));
        g2d.fillOval(0, 0, size, size);
        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Arial", Font.BOLD, 20));
        g2d.drawString("?", 10, 22);
        g2d.dispose();
        return icon;
    }
    
    private void iniciarJuego() {
        dispose(); // Cerrar el menú principal
        SwingUtilities.invokeLater(() -> {
            new SeleccionJugadoresGUI(crearCategorias()).setVisible(true);
        });
    }
    
    private CategoriaGUI[] crearCategorias() {
        CategoriaGUI[] categorias = new CategoriaGUI[4];
        
     // Categoría 1: Martín Fierro
        PreguntaGUI[] preguntasMartinFierro = {
            new PreguntaGUI("¿Quién es el autor de la obra 'El Martín Fierro'?",
                new String[]{"Jorge Luis Borges", "Roberto Arlt", "José Hernández", "Domingo F. Sarmiento"}, 2),

            new PreguntaGUI("¿Cuál es la profesión o condición social del protagonista?",
                new String[]{"Abogado", "Gaucho", "Sacerdote", "Tenedor de libros"}, 1),

            new PreguntaGUI("¿Qué instrumento musical toca Martín Fierro?",
                new String[]{"El violín", "El piano", "La armónica", "La guitarra"}, 3),

            new PreguntaGUI("¿A dónde es llevado Fierro forzosamente al comienzo de la obra?",
                new String[]{"A la ciudad de Buenos Aires", "A su casa", "A la frontera (el fortín)", "A la cárcel"}, 2),

            new PreguntaGUI("¿Qué encuentra Fierro al regresar a su rancho?",
                new String[]{"A su esposa e hijos", "Solo ruinas y abandono", "Una gran fiesta", "Un nuevo trabajo"}, 1),

            new PreguntaGUI("¿Cuál es el tema principal que denuncia la obra?",
                new String[]{"La belleza de la pampa", "La injusticia y el abuso contra el gaucho", "La amistad entre el gaucho y el indio", "La moda gaucha"}, 1),

            new PreguntaGUI("¿Qué forma de verso predomina en la obra?",
                new String[]{"Sonetos", "Versos libres", "Décimas", "Haikus"}, 2),

            new PreguntaGUI("¿Cómo llama Martín Fierro a su lugar de origen?",
                new String[]{"La Metrópolis", "El País", "La Pampa", "El Gran Desierto"}, 2),

            new PreguntaGUI("¿Quién es el compañero de Fierro en gran parte de la historia?",
                new String[]{"El Tano", "El Sargento Pérez", "Cruz", "El Director"}, 2),

            new PreguntaGUI("¿Martín Fierro es un ejemplo de la literatura...?",
                new String[]{"Fantástica", "Policial", "Gauchesca", "Romántica"}, 2)
        };

        categorias[0] = new CategoriaGUI("Martin Fierro", "Preguntas sobre la obra gauchesca", preguntasMartinFierro);

        
        // Categoría 2: La Isla Desierta
        PreguntaGUI[] preguntasLaIslaDesierta = {
            new PreguntaGUI("¿Quién es el autor de la obra 'La Isla Desierta'?",
                new String[]{"Jorge Luis Borges", "Roberto Arlt", "Claudia Piñeiro", "Julio Cortázar"}, 1),

            new PreguntaGUI("¿Cuál es el subtítulo de la obra, según la portada?",
                new String[]{"Tragedia en un acto", "Drama burgués", "Burlería en un acto", "Comedia musical"}, 2),

            new PreguntaGUI("¿En qué lugar está la oficina al principio de la obra?",
                new String[]{"En el sótano", "En un décimo piso", "En una isla de verdad", "En un barco"}, 1),

            new PreguntaGUI("¿Qué elemento externo distrae a los empleados de su trabajo?",
                new String[]{"El ruido de la calle", "Los aviones", "Los buques que entran y salen del puerto", "El aire acondicionado"}, 2),

            new PreguntaGUI("¿Cómo se llama el ordenanza que es mulato?",
                new String[]{"Manuel", "Cipriano", "El Jefe", "Empleado 1°"}, 1),

            new PreguntaGUI("¿Qué objeto usa el Mulato para simular el 'tam tam' (tambor)?",
                new String[]{"Un tacho de basura", "Un plato", "La tapa de la máquina de escribir", "Sus manos"}, 2),

            new PreguntaGUI("¿Qué sentimiento tiene Manuel (el empleado) por trabajar en un lugar tan alto?",
                new String[]{"Alegría", "Melancolía y ganas de escapar", "Mucha concentración", "Enojo con el Jefe"}, 1),

            new PreguntaGUI("¿Qué le muestra el Mulato a sus compañeros para probar que conoció islas de verdad?",
                new String[]{"Una foto", "Un pasaporte", "Un mapa", "Sus tatuajes"}, 3),

            new PreguntaGUI("¿Qué ocurre con los empleados al escuchar el relato y el ritmo del Mulato?",
                new String[]{"Se desmayan", "Comienzan a bailar", "Se van a dormir", "Se quejan con el Jefe"}, 1),

            new PreguntaGUI("¿Cuál es el color de la oficina, según la descripción de la escena?",
                new String[]{"Verde oscuro", "Blanquísima", "Gris", "Roja"}, 1)
        };

        categorias[1] = new CategoriaGUI("La Isla Desierta", "Preguntas sobre la novela de aventuras", preguntasLaIslaDesierta);
        
        // Categoría 3: El Idioma de los Argentinos
        PreguntaGUI[] preguntasElIdiomadelosArgentinos = {
            new PreguntaGUI("¿Quién escribió el ensayo 'El idioma de los argentinos'?",
                new String[]{"Claudia Piñeiro", "Roberto Arlt", "Jorge Luis Borges", "José Hernández"}, 2),

            new PreguntaGUI("¿Cuál es el idioma principal que se habla en Argentina según el ensayo?",
                new String[]{"El italiano", "El lunfardo", "El castellano o español", "El inglés"}, 2),

            new PreguntaGUI("Borges argumenta que no existe un 'idioma argentino' distinto, sino una...",
                new String[]{"Gramática nueva", "Manera local de hablar el castellano", "Lengua indígena", "Lengua germánica"}, 1),

            new PreguntaGUI("¿Qué característica del habla rioplatense (argentina) es destacada?",
                new String[]{"La conjugación del verbo 'ser'", "La ausencia de modismos", "El uso del 'voseo' (vos)", "El acento francés"}, 2),

            new PreguntaGUI("Según Borges, ¿la diferencia entre idiomas está en la gramática o en qué?",
                new String[]{"En la puntuación", "En la longitud de las palabras", "En el vocabulario y la entonación", "En la música"}, 2),

            new PreguntaGUI("¿Qué defiende Borges para los escritores argentinos?",
                new String[]{"Imitar la forma de hablar de España", "Usar la lengua de forma auténtica y viva", "Usar solo palabras inventadas", "Prohibir todas las palabras extranjeras"}, 1),

            new PreguntaGUI("¿A qué se niega Borges a llamar como algo separado del castellano?",
                new String[]{"El inglés", "El portugués", "El idioma argentino", "El latín"}, 2),

            new PreguntaGUI("Borges critica la idea de buscar una excesiva...",
                new String[]{"Música en el lenguaje", "Pureza o pedantería en el idioma", "Claridad en la escritura", "Brevedad en las oraciones"}, 1),

            new PreguntaGUI("El ensayo trata sobre la identidad a través de...",
                new String[]{"La comida", "La música", "El lenguaje", "El baile"}, 2),

            new PreguntaGUI("¿El 'voseo' (usar 'vos') es una forma de hablar más común en Argentina o en España?",
                new String[]{"En España", "En México", "En Argentina", "En Portugal"}, 2)
        };

        categorias[2] = new CategoriaGUI("El Idioma de los Argentinos", "Preguntas sobre el ensayo linguistico", preguntasElIdiomadelosArgentinos);

        
        // Categoría 4: Cuánto vale una heladera
        PreguntaGUI[] preguntasCuantoValeUnaHeladera = {
            new PreguntaGUI("¿Quién es el/la autor/a de la obra 'Cuánto vale una heladera'?",
                new String[]{"Roberto Arlt", "Claudia Piñeiro", "Jorge Luis Borges", "Griselda Gambaro"}, 1),

            new PreguntaGUI("¿Por qué va Claudia a la compañía eléctrica?",
                new String[]{"Para pagar la factura", "Para pedir un descuento", "Para reclamar por su heladera quemada", "Para cambiar el medidor"}, 2),

            new PreguntaGUI("¿Cuál es el problema con el apellido de Claudia en la factura?",
                new String[]{"Está escrito en mayúsculas", "Le falta el acento", "Le falta la letra 'ñ'", "El apellido es muy largo"}, 2),

            new PreguntaGUI("¿Qué nombre le da la empleada al trámite que debe hacer Claudia?",
                new String[]{"Artículo 38 (cambio de titularidad)", "Reclamo A-3", "Pagaré", "Documento R-20"}, 0),

            new PreguntaGUI("¿Quién es el Ingeniero Lobatti?",
                new String[]{"El abogado de la empresa", "El técnico electricista", "El Gerente de Sistemas", "El Director general"}, 2),

            new PreguntaGUI("Según Lobatti, ¿por qué no pueden usar la 'ñ' en el sistema?",
                new String[]{"Porque los teclados están rotos", "Porque es una letra muy cara", "Porque las máquinas usan el 'idioma universal'", "Porque la ley lo prohíbe"}, 2),

            new PreguntaGUI("¿Qué propone Lobatti como traducción 'ingeniosa' de Piñeiro al inglés?",
                new String[]{"Pinewood", "Manypines", "Pinote", "Pino-Rock"}, 1),

            new PreguntaGUI("El conflicto de la obra es un ejemplo de la lucha de una persona contra...",
                new String[]{"Un virus informático", "La burocracia", "Un ladrón", "La falta de dinero"}, 1),

            new PreguntaGUI("¿Qué le dijo la Empleada a Claudia sobre su propio apellido ('Culotta')?",
                new String[]{"Que le gustaba mucho", "Que siempre le hacían cargadas", "Que lo iba a cambiar", "Que era de origen italiano"}, 1),

            new PreguntaGUI("¿Qué tipo de obra de teatro es 'Cuánto vale una heladera'?",
                new String[]{"Un drama", "Una tragedia", "Una comedia", "Un musical"}, 2)
        };

        categorias[3] = new CategoriaGUI("Cuanto Vale una Heladera", "Preguntas sobre la obra social", preguntasCuantoValeUnaHeladera);

        
        return categorias;
    }
    
    private void mostrarInstrucciones() {
        String instrucciones = 
            "HISTORIA DEL JUEGO\n\n" +
            "En las aulas de la Academia Literaria, la profesora de lengua posee un secreto extraordinario:\n" +
    		"poderes multiversales que le permiten atravesar las dimensiones literarias.\n\n" + 
            "  Utilizando estas habilidades sobrenaturales, ha convocado directamente a Martín Fierro, Piñeiro, Borges y el Mulato\n"
            + "desde sus respectivos universos narrativos para participar en el Gran Debate Literario.\n"
            + "Su objetivo es resolver de una vez por todas cuál fue la obra literaria más destacada,\n"
            + "reuniendo a estos íconos en una competencia que trasciende las barreras del tiempo y la ficción.";
            
        JOptionPane.showMessageDialog(this, instrucciones, "HISTORIA", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void salirDelJuego() {
        int opcion = JOptionPane.showConfirmDialog(
            this,
            "Estas seguro de que quieres salir?",
            "Confirmar salida",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE
        );
        
        if (opcion == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }
}