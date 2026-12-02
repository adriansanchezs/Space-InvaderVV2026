package unitarias.SpaceInvaders_Nivel1.Board;

import main.Board;
import main.Commons;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import space_invaders.sprites.Alien;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

import static org.junit.jupiter.api.Assertions.*;

public class GameInitTest {

    private Board board;

    @BeforeEach
    void setup() {
        board = new Board();
    }

    private void invokeGameInit() {
        try {
            Method metodo = Board.class.getDeclaredMethod("gameInit");
            metodo.setAccessible(true);
            metodo.invoke(board);
        } catch (NoSuchMethodException | InvocationTargetException | IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }

    @Test //CP-BO-GI-1
    void testGameInitCreaMatrizAliensCompleta() {
        board.getAliens().clear();

        invokeGameInit();

        assertEquals(Commons.NUMBER_OF_ALIENS_TO_DESTROY, board.getAliens().size());

    }

    @Test //CP-BO-GI-2
    void testGameInitPosicionPrimerAlien() {
        board.getAliens().clear();
        invokeGameInit();

            Alien primerAlien = board.getAliens().get(0);
            int valorX = primerAlien.getX();
            int valorY = primerAlien.getY();

            assertTrue((valorX == Commons.ALIEN_INIT_X) && (valorY == Commons.ALIEN_INIT_Y));

    }

    @Test //CP-BO-GI-3
    void testGameInitInicializaPlayer() {

        invokeGameInit();

            assertNotNull(board.getPlayer());


    }

    @Test //CP-BO-GI-4
    void testGameInitInicializaShot() {

        invokeGameInit();

            assertNotNull(board.getShot());

    }

    @Test // CP-BO-GI-5
    void testGameInitPosicionSegundaFilaAliens() {
        board.getAliens().clear();

        invokeGameInit();

        Alien alienSegundaFila = board.getAliens().get(Commons.ALIEN_COLUMNS);
        assertAll(
                () -> assertEquals(Commons.ALIEN_INIT_X, alienSegundaFila.getX()),
                () -> assertEquals(Commons.ALIEN_INIT_Y + Commons.ALIEN_SEPARATOR, alienSegundaFila.getY(),
                        "La segunda fila debe situarse ALIEN_SEPARATOR píxeles por debajo de la primera")
        );
    }
}

