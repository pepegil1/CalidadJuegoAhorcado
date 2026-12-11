import java.util.Random;

public class PartidaAhorcado {

    private final String[] palabras = {
        "PERRO", "PLAYA", "COCHE", "LIBRO", "AMIGO",
        "GUITARRA", "VENTANA", "PELOTA", "MANZANA", "ZAPATO"
    };
    
    private String palabraSecreta; // Variable para la palabra secreta
    private char[] progreso; // Variable que guarda guiones bajos para que la palabra sea acertada

    public PartidaAhorcado() {
        Random random = new Random(); // Genera numeros random  
        this.palabraSecreta = palabras[random.nextInt(palabras.length)]; // Pone en palabra secreta una palabrra random entre las diferentes palabras
        this.progreso = new char[palabraSecreta.length()]; // Crea la variable progreso con el longitud de la palabra secreta
        for (int i = 0; i < progreso.length; i++) {
            progreso[i] = '_'; //  La relleno con guiones
        }
    }
    public boolean probarLetra(char letra) { // Metodo que comprueba si la letra que ha metido el jugador esta dentro de la palabra secreta
        letra = Character.toUpperCase(letra);
        boolean acierto = false;
        for (int i = 0; i < palabraSecreta.length(); i++) {
            if (palabraSecreta.charAt(i) == letra) {
                progreso[i] = letra;
                acierto = true;
            }
        }
        return acierto;
    }

  public String getProgreso() { // Para ir mostrando los aciertos 
        String resultado = "";
        for (int i = 0; i < progreso.length; i++) {
            resultado += progreso[i] + " ";
        }
        return resultado;
    }
}
