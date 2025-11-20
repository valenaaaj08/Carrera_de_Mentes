public class JugadorGUI {
    private String nombre;
    private int puntuacion;
    private int preguntasCorrectas;
    
    public JugadorGUI(String nombre) {
        this.nombre = nombre;
        this.puntuacion = 0;
        this.preguntasCorrectas = 0;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public int getPuntuacion() {
        return puntuacion;
    }
    
    public void sumarPuntos(int puntos) {
        this.puntuacion += puntos;
    }
    
    public int getPreguntasCorrectas() {
        return preguntasCorrectas;
    }
    
    public void incrementarPreguntasCorrectas() {
        this.preguntasCorrectas++;
    }
    
    public void resetear() {
        this.puntuacion = 0;
        this.preguntasCorrectas = 0;
    }
}