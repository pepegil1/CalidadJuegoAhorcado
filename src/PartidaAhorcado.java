import java.util.Random;

public class PartidaAhorcado {

    private final String[] palabras = {
        "PERRO", "PLAYA", "COCHE", "LIBRO", "AMIGO",
        "GUITARRA", "VENTANA", "PELOTA", "MANZANA", "ZAPATO"
    };

    private String palabraSecreta; // Variable para la palabra secreta
    private char[] progreso; // Variable que guarda guiones bajos para que la palabra sea acertada
    private int fallos; // Contador de fallos (maximo 6)
    private String letrasProbadas; // Guarda todas las letras que ya ha probado el jugador

    public PartidaAhorcado() {
        Random random = new Random(); // Genera numeros random
        this.palabraSecreta = palabras[random.nextInt(palabras.length)]; // Pone en palabra secreta una palabra random entre las diferentes palabras
        this.progreso = new char[palabraSecreta.length()]; // Crea la variable progreso con la longitud de la palabra secreta
        for (int i = 0; i < progreso.length; i++) {
            progreso[i] = '_'; // La relleno con guiones
        }
        this.fallos = 0;
        this.letrasProbadas = "";
    }

    public PartidaAhorcado(String palabra) { // Constructor para cuando la palabra la escribe otro jugador
        this.palabraSecreta = palabra.toUpperCase(); // La paso a mayusculas para que no haya problemas al comparar
        this.progreso = new char[palabraSecreta.length()]; // Crea progreso con el tamano de la palabra que ha metido el jugador
        for (int i = 0; i < progreso.length; i++) {
            progreso[i] = '_'; // La relleno con guiones
        }
        this.fallos = 0;
        this.letrasProbadas = "";
    }

    public boolean yaProbada(char letra) { // Comprueba si la letra ya se ha introducido antes
        letra = Character.toUpperCase(letra);
        return letrasProbadas.indexOf(letra) != -1;
    }

    public String getLetrasProbadas() { // Devuelve las letras que ya se han probado
        return letrasProbadas;
    }

    public boolean probarLetra(char letra) { // Metodo que comprueba si la letra que ha metido el jugador esta dentro de la palabra secreta
        letra = Character.toUpperCase(letra); // La pasa a mayuscula para que de igual como la escriba el usuario
        if (yaProbada(letra)) { // Si la letra ya se probo antes, no suma ningun fallo
            return palabraSecreta.indexOf(letra) != -1;
        }
        letrasProbadas += letra; // Guardo la letra nueva en el historial de letras probadas

        boolean acierto = false;
        for (int i = 0; i < palabraSecreta.length(); i++) {
            if (palabraSecreta.charAt(i) == letra) {
                progreso[i] = letra; // Cambia el guion por la letra acertada en esa posicion
                acierto = true;
            }
        }
        if (!acierto) {
            fallos++; // Si no ha acertado suma un fallo
        }
        return acierto;
    }

    public String getProgreso() { // Para ir mostrando los aciertos
        String resultado = "";
        for (int i = 0; i < progreso.length; i++) {
            resultado += progreso[i] + " "; // Pone un espacio entre cada caracter para que no salgan los guiones pegados
        }
        return resultado;
    }

    public int getFallos() {
        return fallos;
    }

    public String getPalabraSecreta() {
        return palabraSecreta;
    }

    public boolean haGanado() { // Comprueba si ya no queda ningun guion por descubrir
        for (int i = 0; i < progreso.length; i++) {
            if (progreso[i] == '_') {
                return false;
            }
        }
        return true;
    }
}
