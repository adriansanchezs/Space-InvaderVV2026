package unitarias.SpaceInvaders_Nivel1.Board;

import main.Board;
import main.Commons;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import space_invaders.sprites.Player;

import java.awt.event.KeyEvent;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

import static org.junit.jupiter.api.Assertions.*;

public class UpdateTest {

    private Board board;

    @BeforeEach
    void setup() {
        board = new Board();
    }

    private void invokeUpdate() {
        try {
            Method metodo = Board.class.getDeclaredMethod("update");
            metodo.setAccessible(true);
            metodo.invoke(board);
        } catch (NoSuchMethodException | InvocationTargetException | IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }

    @Test // CP-BO-UP-1
    void testUpdateCondicionNoVictoriaLimiteInferior() {
        board.setInGame(true);
        board.setDeaths(Commons.NUMBER_OF_ALIENS_TO_DESTROY - 1);

        invokeUpdate();

        assertTrue(board.isInGame(), "Con deaths < NUMBER_OF_ALIENS_TO_DESTROY la partida debe continuar");
    }

    @Test // CP-BO-UP-2
    void testUpdateCondicionVictoriaLimiteExacto() {
        board.setInGame(true);
        board.setDeaths(Commons.NUMBER_OF_ALIENS_TO_DESTROY);

        invokeUpdate();

        assertAll(
                () -> assertFalse(board.isInGame()),
                () -> assertEquals("Game won!", board.getMessage()),
                () -> assertFalse(board.getTimer().isRunning())
        );
    }

    @Test // CP-BO-UP-3
    void testUpdateCoordinaPlayerAct() {
        Player player = board.getPlayer();
        int prevX = player.getX();

        KeyEvent event = new KeyEvent(board, KeyEvent.KEY_PRESSED,
                System.currentTimeMillis(), 0, KeyEvent.VK_RIGHT, KeyEvent.CHAR_UNDEFINED);
        player.keyPressed(event);

        invokeUpdate();

        assertNotEquals(prevX, player.getX());
    }
}

