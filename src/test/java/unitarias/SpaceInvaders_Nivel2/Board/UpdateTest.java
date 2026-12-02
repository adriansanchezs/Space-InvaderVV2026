package unitarias.SpaceInvaders_Nivel2.Board;

import main.*;
import org.junit.jupiter.api.*;
import space_invaders.sprites.*;
import java.awt.event.KeyEvent;
import java.lang.reflect.*;
import javax.swing.Timer;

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

    @SuppressWarnings("unchecked")
    private <T> T getField(Object target, String fieldName) {
        try {
            Field field = target.getClass().getDeclaredField(fieldName);
            field.setAccessible(true);
            return (T) field.get(target);
        } catch (NoSuchFieldException e) {
            try {
                Field field = target.getClass().getSuperclass().getDeclaredField(fieldName);
                field.setAccessible(true);
                return (T) field.get(target);
            } catch (Exception ex) {
                throw new RuntimeException("No se encontró el atributo " + fieldName, ex);
            }
        } catch (Exception e) {
            throw new RuntimeException("No se pudo leer el atributo " + fieldName, e);
        }
    }

    private void setField(Object target, String fieldName, Object value) {
        try {
            Field field = target.getClass().getDeclaredField(fieldName);
            field.setAccessible(true);
            field.set(target, value);
        } catch (NoSuchFieldException e) {
            try {
                Field field = target.getClass().getSuperclass().getDeclaredField(fieldName);
                field.setAccessible(true);
                field.set(target, value);
            } catch (Exception ex) {
                throw new RuntimeException("No se encontró el atributo " + fieldName, ex);
            }
        } catch (Exception e) {
            throw new RuntimeException("No se pudo modificar el atributo " + fieldName, e);
        }
    }

    @Test //CP-CB-B-UP-1
    void testUpdateVictoria() {
        setField(board, "inGame", true);
        setField(board, "deaths", Commons.NUMBER_OF_ALIENS_TO_DESTROY);

        invokeUpdate();

        Timer timer = getField(board, "timer");

        assertAll(
                () -> assertFalse((boolean) getField(board, "inGame")),
                () -> assertFalse(timer.isRunning()),
                () -> assertEquals("Game won!", getField(board, "message"))
        );
    }

    @Test //CP-CB-B-UP-2
    void testUpdateNoVictoria() {
        setField(board, "inGame", true);
        setField(board, "deaths",0);

        invokeUpdate();

        Timer timer = getField(board, "timer");

        assertAll(
                () -> assertTrue((boolean) getField(board, "inGame")),
                () -> assertTrue(timer.isRunning()),
                () -> assertEquals("Game Over", getField(board, "message"))
        );
    }

        @Test //CP-CB-B-UP-3
    void testUpdateNoVictoria2() {
        setField(board, "inGame", true);
        setField(board, "deaths",Commons.NUMBER_OF_ALIENS_TO_DESTROY + 1);

        invokeUpdate();

        Timer timer = getField(board, "timer");

        assertAll(
                () -> assertTrue((boolean) getField(board, "inGame")),
                () -> assertTrue(timer.isRunning()),
                () -> assertNotEquals("Game Won!", getField(board, "message"))
        );
    }
}
