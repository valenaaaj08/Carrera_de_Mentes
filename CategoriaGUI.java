public class CategoriaGUI {
    private String nombre;
    private String descripcion;
    private PreguntaGUI[] preguntas;
    
    public CategoriaGUI(String nombre, String descripcion, PreguntaGUI[] preguntas) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.preguntas = preguntas;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public String getDescripcion() {
        return descripcion;
    }
    
    public PreguntaGUI[] getPreguntas() {
        return preguntas;
    }
    
    public int getCantidadPreguntas() {
        return preguntas.length;
    }
}