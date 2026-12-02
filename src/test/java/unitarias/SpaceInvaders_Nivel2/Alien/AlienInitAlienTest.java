package unitarias.SpaceInvaders_Nivel2.Alien;

import main.Commons;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import space_invaders.sprites.Alien;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class AlienInitAlienTest {

    @Test
    @DisplayName("CP-CB-AL-IN-1")
    void testInitAlien_Caso1_ValoresValidos() {
        int x = 100;
        int y = 100;

        Alien alien = new Alien(x, y);

        assertAll(() ->assertEquals(100, alien.getX(), "La coordenada X debe mantenerse en 100"),() ->
        assertEquals(100, alien.getY(), "La coordenada Y debe mantenerse en 100"));
    }

    @Test
    @DisplayName("CP-CB-AL-IN-2")
    void testInitAlien_Caso2_XSuperaAnchoMaximo() {
        int x = Commons.BOARD_WIDTH + 50;
        int y = 100;

        Alien alien = new Alien(x, y);

        assertAll(() ->assertEquals(Commons.BOARD_WIDTH, alien.getX(), "Si X supera BOARD_WIDTH, se debe ajustar a BOARD_WIDTH"),
        () -> assertEquals(100, alien.getY(), "La coordenada Y debe mantenerse en 100"));
    }

    @Test
    @DisplayName("CP-CB-AL-IN-3")
    void testInitAlien_Caso3_XNegativa() {
        int x = -10;
        int y = 100;

        Alien alien = new Alien(x, y);

        assertAll(() ->assertEquals(0, alien.getX(), "Si X es menor que 0, se debe ajustar a 0"),
                () -> assertEquals(100, alien.getY(), "La coordenada Y debe mantenerse en 100"));

    }

    @Test
    @DisplayName("CP-CB-AL-IN-4")
    void testInitAlien_Caso4_YSuperaAlturaMaxima() {
        int x = 100;
        int y = Commons.BOARD_HEIGHT + 50;

        Alien alien = new Alien(x, y);

        assertAll(() ->assertEquals(100, alien.getX(), "La coordenada X debe mantenerse en 100"),() ->
        assertEquals(Commons.BOARD_HEIGHT, alien.getY(), "Si Y supera BOARD_HEIGHT, se debe ajustar a BOARD_HEIGHT"));
    }

    @Test
    @DisplayName("CP-CB-AL-IN-5")
    void testInitAlien_Caso5_YNegativa() {
        int x = 100;
        int y = -10;

        Alien alien = new Alien(x, y);

        assertAll(() ->assertEquals(100, alien.getX(), "La coordenada X debe mantenerse en 100"),() ->
        assertEquals(0, alien.getY(), "Si Y es menor que 0, se debe ajustar a 0"));
    }
}

