package unitarias.SpaceInvaders_Nivel2.Board;

import main.Board;
import main.Commons;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import space_invaders.sprites.Alien;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class UpdateAliensTest {

    private Board board;

    @BeforeEach
    void setup() {
        board = new Board();
    }

    private void invokeUpdateAliens() {
        try {
            Method metodo = Board.class.getDeclaredMethod("update_aliens");
            metodo.setAccessible(true);
            metodo.invoke(board);
        } catch (NoSuchMethodException | InvocationTargetException | IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }

    @Test // CP-CB-B-UA-1
    void testUA1_ListaVacia() {
        board.setAliens(new ArrayList<>());
        board.setInGame(true);

        invokeUpdateAliens();

        assertTrue(board.isInGame());
    }

    @Test // CP-CB-B-UA-2
    void testUA2_MovimientoNormalDerecha() {
        Alien alien = new Alien(100, 50);
        board.setAliens(new ArrayList<>(List.of(alien)));
        board.setDirection(1);
        board.setInGame(true);

        invokeUpdateAliens();

        assertAll(
                () -> assertEquals(1, board.getDirection()),
                () -> assertEquals(101, alien.getX()),
                () -> assertEquals(50, alien.getY()),
                () -> assertTrue(board.isInGame())
        );
    }

    @Test // CP-CB-B-UA-3
    void testUA3_ReboteBordeDerecho() {
        int bordeDerecho = Commons.BOARD_WIDTH - Commons.BORDER_RIGHT;
        Alien alien = new Alien(bordeDerecho, 50);
        board.setAliens(new ArrayList<>(List.of(alien)));
        board.setDirection(1);

        invokeUpdateAliens();

        assertAll(
                () -> assertEquals(-1, board.getDirection(), "Debe cambiar dirección a -1"),
                () -> assertEquals(50 + Commons.GO_DOWN, alien.getY(), "Debe descender solo 1 vez GO_DOWN"),
                () -> assertEquals(bordeDerecho - 1, alien.getX())
        );
    }

    @Test // CP-CB-B-UA-4
    void testUA4_MovimientoNormalIzquierda() {
        Alien alien = new Alien(100, 50);
        board.setAliens(new ArrayList<>(List.of(alien)));
        board.setDirection(-1);

        invokeUpdateAliens();

        assertAll(
                () -> assertEquals(-1, board.getDirection(), "No debe invertir dirección en x=100"),
                () -> assertEquals(50, alien.getY(), "No debe descender lejos del borde"),
                () -> assertEquals(99, alien.getX())
        );
    }

    @Test // CP-CB-B-UA-5
    void testUA5_InvasionRamaVerdadera() {
        int yInvasion = Commons.GROUND * Commons.ALIEN_HEIGHT + 1;
        Alien alien = new Alien(100, 50);
        alien.setY(yInvasion);
        board.setAliens(new ArrayList<>(List.of(alien)));
        board.setDirection(1);
        board.setInGame(true);

        invokeUpdateAliens();

        assertAll(
                () -> assertFalse(board.isInGame()),
                () -> assertEquals("Invasion!", board.getMessage()),
                () -> assertEquals(yInvasion, alien.getY())
        );
    }

    @Test // CP-CB-B-UA-6
    void testUA6_AlienInvisibleNoSeMueve() {
        Alien alien = new Alien(100, 50);
        alien.die();
        board.setAliens(new ArrayList<>(List.of(alien)));
        board.setDirection(1);
        board.setInGame(true);

        invokeUpdateAliens();

        assertAll(
                () -> assertEquals(100, alien.getX()),
                () -> assertTrue(board.isInGame())
        );
    }

    @Test // CP-CB-B-UA-7
    void testUA7_BordeDerechoYaYendoAIzquierda() {
        int bordeDerecho = Commons.BOARD_WIDTH - Commons.BORDER_RIGHT;
        Alien alien = new Alien(bordeDerecho, 50);
        board.setAliens(new ArrayList<>(List.of(alien)));
        board.setDirection(-1);

        invokeUpdateAliens();

        assertAll(
                () -> assertEquals(-1, board.getDirection()),
                () -> assertEquals(50, alien.getY()),
                () -> assertEquals(bordeDerecho - 1, alien.getX())
        );
    }

    @Test // CP-CB-B-UA-8
    void testUA8_ReboteBordeIzquierdo() {
        Alien alien = new Alien(Commons.BORDER_LEFT, 50);
        board.setAliens(new ArrayList<>(List.of(alien)));
        board.setDirection(-1);

        invokeUpdateAliens();

        assertAll(
                () -> assertEquals(1, board.getDirection(), "En BORDER_LEFT debe cambiar dirección a 1"),
                () -> assertEquals(50 + Commons.GO_DOWN, alien.getY(), "En BORDER_LEFT debe descender GO_DOWN"),
                () -> assertEquals(Commons.BORDER_LEFT + 1, alien.getX())
        );
    }

    @Test // CP-CB-B-UA-9
    void testUA9_BucleDosAliensReboteDerecho() {
        int bordeDerecho = Commons.BOARD_WIDTH - Commons.BORDER_RIGHT;
        Alien alien1 = new Alien(bordeDerecho, 50);
        Alien alien2 = new Alien(100, 50);
        board.setAliens(new ArrayList<>(List.of(alien1, alien2)));
        board.setDirection(1);

        invokeUpdateAliens();

        assertAll(
                () -> assertEquals(-1, board.getDirection()),
                () -> assertEquals(50 + Commons.GO_DOWN, alien1.getY()),
                () -> assertEquals(50 + Commons.GO_DOWN, alien2.getY()),
                () -> assertEquals(bordeDerecho - 1, alien1.getX()),
                () -> assertEquals(99, alien2.getX())
        );
    }
        @Test // CP-CB-B-UA-10
    void testUA10_BucleDosAliensMovimientoIzquierda() {
        Alien alien1 = new Alien(100, 50);
        Alien alien2 = new Alien(100, 50);
        board.setAliens(new ArrayList<>(List.of(alien1, alien2)));
        board.setDirection(-1);

        invokeUpdateAliens();

        assertAll(
                () -> assertEquals(-1, board.getDirection(), "No debe invertir dirección en x=100"),
                () -> assertEquals(50, alien1.getY(), "A1 no debe descender lejos del borde"),
                () -> assertEquals(50, alien2.getY(), "A2 no debe descender lejos del borde"),
                () -> assertEquals(99, alien1.getX()),
                () -> assertEquals(99, alien2.getX())
        );
    }
}
