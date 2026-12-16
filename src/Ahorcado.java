import java.util.Scanner;

public class Ahorcado {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== AHORCADO v1.1 ===");
        System.out.println("1. Un jugador");
        System.out.println("2. Dos jugadores (mejor de 5)");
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

    private static void jugarDosJugadores(Scanner sc) { // Controla las rondas, los roles y el marcador al mejor de 5
        int puntosJ1 = 0; // Victorias acumuladas del Jugador 1
        int puntosJ2 = 0; // Victorias acumuladas del Jugador 2

        // El bucle sigue hasta 5 rondas o hasta que uno de los dos llegue a 3 puntos
        for (int ronda = 1; ronda <= 5 && puntosJ1 < 3 && puntosJ2 < 3; ronda++) {
            // En rondas impares propone el Jugador 1 y en pares el Jugador 2
            String proponente = (ronda % 2 != 0) ? "Jugador 1" : "Jugador 2";
            String adivinador = (ronda % 2 != 0) ? "Jugador 2" : "Jugador 1";

            System.out.println("\n--- RONDA " + ronda + " ---");
            System.out.println("Propone palabra: " + proponente + " | Adivina: " + adivinador);

            String palabra = pedirPalabraOculta(sc, proponente);
            PartidaAhorcado partida = new PartidaAhorcado(palabra); // Creo la partida con la palabra escrita

            boolean adivino = jugarRonda(sc, partida); // Guardo si ha acertado o no la palabra
            // Si acierta suma punto quien adivina; si falla 6 veces suma punto quien puso la palabra
            String ganadorRonda = adivino ? adivinador : proponente;

            if (ganadorRonda.equals("Jugador 1")) {
                puntosJ1++;
            } else {
                puntosJ2++;
            }

            System.out.println("Punto para " + ganadorRonda);
            System.out.println("Marcador -> Jugador 1: " + puntosJ1 + " | Jugador 2: " + puntosJ2);
        }

        System.out.println("\n=== FIN DE LA SERIE (MEJOR DE 5) ===");
        System.out.println("Marcador final -> Jugador 1: " + puntosJ1 + " | Jugador 2: " + puntosJ2);
        if (puntosJ1 > puntosJ2) {
            System.out.println("Ha ganado la serie el Jugador 1");
        } else {
            System.out.println("Ha ganado la serie el Jugador 2");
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
            System.out.println("Letras probadas: " + partida.getLetrasProbadas());
            System.out.print("Prueba con una letra: ");

            String entrada = sc.nextLine();
            // Comprueba que no este vacio y que el primer caracter sea una letra
            if (entrada.length() == 0 || !Character.isLetter(entrada.charAt(0))) {
                System.out.println("Letra incorrecta");
                continue;
            }

            char letra = entrada.charAt(0);
            if (partida.yaProbada(letra)) { // Si la letra ya se probo antes, aviso y no consume intento
                System.out.println("Esa letra ya la has probado, prueba otra.\n");
                continue;
            }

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
