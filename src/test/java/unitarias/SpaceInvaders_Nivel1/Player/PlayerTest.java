package unitarias.SpaceInvaders_Nivel1.Player;

import main.Commons;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import space_invaders.sprites.Player;

import static org.junit.jupiter.api.Assertions.*;

public class PlayerTest {

    private Player player;

    @BeforeEach
    void setup() {
        player = new Player();
    }

    @Test // CP-PL-PL-1
    void testPlayerConstructorVisible() {
        assertAll(
                () -> assertNotNull(player),
                () -> assertTrue(player.isVisible())
        );
    }

    @Test // CP-PL-PL-2
    void testPlayerConstructorCoordenadasIniciales() {
        assertAll(
                () -> assertEquals(Commons.BOARD_WIDTH / 2, player.getX()),
                () -> assertEquals(Commons.GROUND - 10, player.getY())
        );
    }
}
