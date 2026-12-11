import java.util.Scanner;

public class Ahorcado {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PartidaAhorcado partida = new PartidaAhorcado();

        System.out.println("AHORCADO");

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
        } else {
            System.out.println("Has perdido, la palabra era " + partida.getPalabraSecreta());
        }

        sc.close();
    }
}
