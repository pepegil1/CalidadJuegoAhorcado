public class DibujoAhorcado {

    public static void mostrar(int fallos) { // Dibuja el ahorcado segun el numero de fallos (de 0 a 6)
        System.out.println("  +---+");
        System.out.println("  |   |");

        // Cabeza a partir del primer fallo
        if (fallos >= 1) {
            System.out.println("  O   |");
        } else {
            System.out.println("      |");
        }

        // Cuerpo y brazos entre 2 y 4 fallos
        if (fallos == 2) {
            System.out.println("  |   |");
        } else if (fallos == 3) {
            System.out.println(" /|   |");
        } else if (fallos >= 4) {
            System.out.println(" /|\\  |"); 
        } else {
            System.out.println("      |");
        }

        // Piernas con 5 y 6 fallos
        if (fallos == 5) {
            System.out.println(" /    |");
        } else if (fallos >= 6) {
            System.out.println(" / \\  |");
        } else {
            System.out.println("      |");
        }

        System.out.println("      |");
        System.out.println("=========");
    }
}
