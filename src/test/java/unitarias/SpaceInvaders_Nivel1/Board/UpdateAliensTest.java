package unitarias.SpaceInvaders_Nivel1.Board;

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

    @Test // CP-BO-UA-1
    void testUpdateAliensMovimientoHorizontal() {
        Alien alien = new Alien(100, 50);
        board.setAliens(new ArrayList<>(List.of(alien)));
        board.setDirection(1);
        int prevX = alien.getX();
        int prevY = alien.getY();

        invokeUpdateAliens();

        assertAll(
                () -> assertEquals(prevX + 1, alien.getX(), "Debe desplazarse +1 en X"),
                () -> assertEquals(prevY, alien.getY(), "No debe cambiar Y sin tocar bordes")
        );
    }

    @Test // CP-BO-UA-2
    void testUpdateAliensReboteBordeDerechoDesciende() {
        Alien alien = new Alien(Commons.BOARD_WIDTH - Commons.BORDER_RIGHT, 50);
        board.setAliens(new ArrayList<>(List.of(alien)));
        board.setDirection(1);
        int prevY = alien.getY();

        invokeUpdateAliens();

        assertAll(
                () -> assertEquals(-1, board.getDirection(), "Debe cambiar la dirección a -1 en el borde derecho"),
                () -> assertEquals(prevY + Commons.GO_DOWN, alien.getY(), "Debe descender exactamente GO_DOWN")
        );
    }

    @Test // CP-BO-UA-3
    void testUpdateAliensReboteBordeIzquierdoDesciende() {
        Alien alien = new Alien(Commons.BORDER_LEFT, 50);
        board.setAliens(new ArrayList<>(List.of(alien)));
        board.setDirection(-1);
        int prevY = alien.getY();

        invokeUpdateAliens();

        assertAll(
                () -> assertEquals(1, board.getDirection(), "Debe cambiar la dirección a 1 en el borde izquierdo"),
                () -> assertEquals(prevY + Commons.GO_DOWN, alien.getY(), "Debe descender exactamente GO_DOWN")
        );
    }

    @Test // CP-BO-UA-4
    void testUpdateAliensInvasionFinalizaPartida() {
        board.setInGame(true);
        board.setDirection(1);
        Alien alien = new Alien(100, Commons.GROUND - Commons.ALIEN_HEIGHT + 1);
        board.setAliens(new ArrayList<>(List.of(alien)));

        invokeUpdateAliens();

        assertAll(
                () -> assertEquals("Invasion!", board.getMessage()),
                () -> assertFalse(board.isInGame())
        );
    }

    @Test // CP-BO-UA-5
    void testUpdateAliensPorEncimaDeInvasionContinuaPartida() {
        board.setInGame(true);
        board.setDirection(1);
        Alien alien = new Alien(100, Commons.GROUND - Commons.ALIEN_HEIGHT);
        board.setAliens(new ArrayList<>(List.of(alien)));

        invokeUpdateAliens();

        assertAll(
                () -> assertTrue(board.isInGame(), "No debe finalizar la partida en el límite exacto"),
                () -> assertEquals(101, alien.getX(), "El alien debe seguir desplazándose horizontalmente")
        );
    }

    @Test // CP-BO-UA-6
    void testUpdateAliensAlienInvisibleNoSeMueve() {
        board.setInGame(true);
        board.setDirection(1);
        Alien alien = new Alien(100, 50);
        alien.die();
        board.setAliens(new ArrayList<>(List.of(alien)));

        invokeUpdateAliens();

        assertAll(
                () -> assertTrue(board.isInGame()),
                () -> assertEquals(100, alien.getX())
        );
    }
}

