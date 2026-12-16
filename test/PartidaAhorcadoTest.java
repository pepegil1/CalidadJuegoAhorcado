import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class PartidaAhorcadoTest {

    @Test
    public void testEstadoInicial() {
        PartidaAhorcado partida = new PartidaAhorcado();
        assertEquals(0, partida.getFallos());
        assertFalse(partida.haGanado());
        assertTrue(partida.getProgreso().contains("_"));
    }

    @Test
    public void testAcertarLetra() {
        PartidaAhorcado partida = new PartidaAhorcado();
        char letraCorrecta = partida.getPalabraSecreta().charAt(0);
        assertTrue(partida.probarLetra(letraCorrecta));
        assertEquals(0, partida.getFallos());
        assertTrue(partida.getProgreso().contains(String.valueOf(letraCorrecta)));
    }

    @Test
    public void testAcertarLetraMinuscula() {
        PartidaAhorcado partida = new PartidaAhorcado();
        char letraMinuscula = Character.toLowerCase(partida.getPalabraSecreta().charAt(0));
        assertTrue(partida.probarLetra(letraMinuscula));
        assertEquals(0, partida.getFallos());
    }

    @Test
    public void testFallarLetra() {
        PartidaAhorcado partida = new PartidaAhorcado();
        assertFalse(partida.probarLetra('X'));
        assertEquals(1, partida.getFallos());
    }

    @Test
    public void testGanarPartida() {
        PartidaAhorcado partida = new PartidaAhorcado();
        String palabra = partida.getPalabraSecreta();
        for (int i = 0; i < palabra.length(); i++) {
            partida.probarLetra(palabra.charAt(i));
        }
        assertTrue(partida.haGanado());
        assertEquals(0, partida.getFallos());
    }

    @Test
    public void testAgotarFallos() {
        PartidaAhorcado partida = new PartidaAhorcado();
        char[] letrasIncorrectas = {'X', 'K', 'W', 'Q', 'F', 'S'};
        for (int i = 0; i < letrasIncorrectas.length; i++) {
            partida.probarLetra(letrasIncorrectas[i]);
        }
        assertEquals(6, partida.getFallos());
        assertFalse(partida.haGanado());
    }

    @Test
    public void testPalabraPersonalizada() {
        PartidaAhorcado partida = new PartidaAhorcado("casa");
        assertEquals("CASA", partida.getPalabraSecreta());
        assertEquals(0, partida.getFallos());
        assertEquals("_ _ _ _ ", partida.getProgreso());
    }

    @Test
    public void testLetraRepetidaFalladaNoSumaFallo() {
        PartidaAhorcado partida = new PartidaAhorcado("SOL");
        assertFalse(partida.probarLetra('z'));
        assertEquals(1, partida.getFallos());
        assertTrue(partida.yaProbada('Z'));
        assertFalse(partida.probarLetra('Z'));
        assertEquals(1, partida.getFallos());
    }

    @Test
    public void testLetraRepetidaAcertadaYHistorial() {
        PartidaAhorcado partida = new PartidaAhorcado("SOL");
        assertTrue(partida.probarLetra('s'));
        assertTrue(partida.probarLetra('S'));
        assertEquals(0, partida.getFallos());
        assertEquals("S", partida.getLetrasProbadas());
    }
}
