import java.util.Scanner;

public class Ahorcado {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println(" AHORCADO v1.1");
        System.out.println("1. Un jugador");
        System.out.println("2. Dos jugadores");
        System.out.print("Elige modo (1 o 2): ");
        String opcion = sc.nextLine(); // Leo el modo de juego que elige el usuario

        if (opcion.equals("2")) {
            jugarDosJugadores(sc);
        } else {
            PartidaAhorcado partida = new PartidaAhorcado(); // Modo normal de v1.0 con palabra aleatoria
            jugarRonda(sc, partida);
        }

        sc.close();
    }

    private static void jugarDosJugadores(Scanner sc) { // Controla las rondas y va alternando quien pone la palabra
        for (int ronda = 1; ronda <= 5; ronda++) {
            // En rondas impares propone el Jugador 1 y en pares el Jugador 2
            String proponente = (ronda % 2 != 0) ? "Jugador 1" : "Jugador 2";
            String adivinador = (ronda % 2 != 0) ? "Jugador 2" : "Jugador 1";

            System.out.println("\n--- RONDA " + ronda + " ---");
            System.out.println("Propone palabra: " + proponente + " | Adivina: " + adivinador);

            String palabra = pedirPalabraOculta(sc, proponente);
            PartidaAhorcado partida = new PartidaAhorcado(palabra); // Creo la partida con la palabra escrita
            jugarRonda(sc, partida);
        }
    }

    private static String pedirPalabraOculta(Scanner sc, String jugador) { // Pide la palabra secreta y comprueba que solo tenga letras
        while (true) {
            System.out.print(jugador + ", escribe la palabra secreta (solo letras): ");
            String palabra = sc.nextLine();
            boolean valida = palabra.length() > 0;
            for (int i = 0; i < palabra.length(); i++) {
                if (!Character.isLetter(palabra.charAt(i))) { // Si encuentra un numero o espacio no vale
                    valida = false;
                    break;
                }
            }
            if (valida) {
                limpiarPantalla(); // Oculta la palabra antes de pasarselo al otro jugador
                return palabra;
            }
            System.out.println("Palabra no valida, usa solo letras sin espacios.");
        }
    }

    private static void limpiarPantalla() { // Imprime lineas en blanco para que el rival no vea la palabra en consola
        for (int i = 0; i < 40; i++) {
            System.out.println();
        }
    }

    private static boolean jugarRonda(Scanner sc, PartidaAhorcado partida) { // Bucle principal de una partida
        // El bucle sigue mientras no haya ganado y lleve menos de 6 fallos
        while (!partida.haGanado() && partida.getFallos() < 6) {
            DibujoAhorcado.mostrar(partida.getFallos());
            System.out.println("Palabra: " + partida.getProgreso());
            System.out.println("Fallos: " + partida.getFallos() + "/6");
            System.out.print("Prueba con una letra: ");

            String entrada = sc.nextLine();
            // Comprueba que no este vacio y que el primer caracter sea una letra
            if (entrada.length() == 0 || !Character.isLetter(entrada.charAt(0))) {
                System.out.println("Letra incorrecta");
                continue;
            }

            char letra = entrada.charAt(0);
            if (partida.probarLetra(letra)) {
                System.out.println("La letra esta");
            } else {
                System.out.println("La letra no esta");
            }
            System.out.println();
        }

        DibujoAhorcado.mostrar(partida.getFallos());
        if (partida.haGanado()) {
            System.out.println("Has ganado, la palabra era " + partida.getPalabraSecreta());
            return true;
        } else {
            System.out.println("Has perdido, la palabra era " + partida.getPalabraSecreta());
            return false;
        }
    }
}
