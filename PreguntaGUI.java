public class PreguntaGUI {
    private String enunciado;
    private String[] opciones;
    private int respuestaCorrecta; // Indice de la respuesta correcta (0-3)
    
    public PreguntaGUI(String enunciado, String[] opciones, int respuestaCorrecta) {
        this.enunciado = enunciado;
        this.opciones = opciones;
        this.respuestaCorrecta = respuestaCorrecta;
    }
    
    public String getEnunciado() {
        return enunciado;
    }
    
    public String[] getOpciones() {
        return opciones;
    }
    
    public int getRespuestaCorrecta() {
        return respuestaCorrecta;
    }
    
    public boolean esCorrecta(int respuesta) {
        return respuesta == respuestaCorrecta;
    }
}