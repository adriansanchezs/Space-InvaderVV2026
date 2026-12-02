package unitarias.SpaceInvaders_Nivel2.Bomb;

import main.Commons;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import space_invaders.sprites.Alien;

import static org.junit.jupiter.api.Assertions.*;

class BombInitBombTest {

    private Alien alien;

    @BeforeEach
    void setUp() {
        alien = new Alien(0, 0);
    }

    @Test
    @DisplayName("CP-CB-BO-IN-1")
    void testInitBomb_Camino1A_CoordenadasValidas() {
        Alien.Bomb bomb = alien.new Bomb(100, 100);

        assertAll(
                () -> assertEquals(100, bomb.getX(), "La coordenada X debería ser 100"),
                () -> assertEquals(100, bomb.getY(), "La coordenada Y debería ser 100"),
                () -> assertTrue(bomb.isDestroyed(), "La bomba debe inicializarse como destruida"),
                () -> assertNotNull(bomb.getImage(), "La imagen de la bomba debería estar cargada")
        );
    }
    
    @Test
    @DisplayName("CP-CB-BO-IN-2")
    void testInitBomb_Camino2_XSuperaMargenMaximo() {
        Alien.Bomb bomb = alien.new Bomb(Commons.BOARD_WIDTH + 50, 100);

        assertAll(
                () -> assertEquals(Commons.BOARD_WIDTH, bomb.getX(), "X debería ajustarse a BOARD_WIDTH"),
                () -> assertEquals(100, bomb.getY(), "Y válida debería mantenerse en 100")
        );
    }

    @Test
    @DisplayName("CP-CB-BO-IN-3")
    void testInitBomb_Camino3_YSuperaMargenMaximo() {
        Alien.Bomb bomb = alien.new Bomb(100, Commons.BOARD_HEIGHT + 50);

        assertAll(
                () -> assertEquals(100, bomb.getX(), "X válida debería mantenerse en 100"),
                () -> assertEquals(Commons.BOARD_HEIGHT, bomb.getY(), "Y debería ajustarse a BOARD_HEIGHT")
        );
    }
}
