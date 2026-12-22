package unitarias.SpaceInvaders_Nivel1.Board;

import main.Board;
import main.Commons;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import space_invaders.sprites.Alien;
import space_invaders.sprites.Shot;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class UpdateShotsTest {

    private Board board;

    @BeforeEach
    void setup() {
        board = new Board();
    }

    private void invokeUpdateShots() {
        try {
            Method metodo = Board.class.getDeclaredMethod("update_shots");
            metodo.setAccessible(true);
            metodo.invoke(board);
        } catch (NoSuchMethodException | InvocationTargetException | IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }

    @Test // CP-BO-US-1 
    void testUpdateShotsVueloLibreAsciende() {
        Shot shot = board.getShot();
        shot.setX(10);
        shot.setY(150);
        int yInicial = shot.getY();

        invokeUpdateShots();

        assertEquals(yInicial - Commons.SHOT_SPEED, shot.getY());
    }

    @Test // CP-BO-US-2 
    void testUpdateShotsSalidaLimiteSuperiorDesactivaDisparo() {
        Shot shot = board.getShot();
        shot.setX(100);
        shot.setY(0);
        board.setDeaths(0);

        invokeUpdateShots();

        assertAll(
                () -> assertFalse(shot.isVisible(), "El disparo debe desaparecer al salir por arriba"),
                () -> assertEquals(0, board.getDeaths(), "No debe sumar muertes al salir del tablero")
        );
    }

    @Test // CP-BO-US-3 
    void testUpdateShotsColisionDirectaAlien() {
        Alien alien = board.getAliens().get(0);
        Shot shot = board.getShot();
        shot.setX(alien.getX());
        shot.setY(alien.getY());
        board.setDeaths(0);

        invokeUpdateShots();

        assertAll(
                () -> assertEquals(1, board.getDeaths()),
                () -> assertTrue(alien.isDying() || !alien.isVisible()),
                () -> assertFalse(shot.isVisible())
        );
    }

    @Test // CP-BO-US-4 
    @Disabled
    void testUpdateShotsColisionConBomba() {
        Alien alien = new Alien(250, 20); 
        Alien.Bomb bomb = alien.getBomb();
        bomb.setDestroyed(false);
        bomb.setX(100);
        bomb.setY(100);
        board.setAliens(new ArrayList<>(List.of(alien)));

        Shot shot = board.getShot();
        shot.setX(bomb.getX());
        shot.setY(bomb.getY());

        invokeUpdateShots();

        assertFalse(shot.isVisible(), "El disparo debe desaparecer al impactar contra una bomba");
    }

    @Test // CP-BO-US-5 
    void testUpdateShotsDisparoInvisibleNoSeMueve() {
        Shot shot = board.getShot();
        shot.setX(100);
        shot.setY(100);
        shot.die();
        board.setDeaths(0);

        invokeUpdateShots();

        assertAll(
                () -> assertFalse(shot.isVisible()),
                () -> assertEquals(100, shot.getY()),
                () -> assertEquals(0, board.getDeaths())
        );
    }

    @Test // CP-BO-US-6 
    void testUpdateShotsLimiteSuperiorValido() {
        board.setAliens(new ArrayList<>());
        Shot shot = board.getShot();
        shot.setX(100);
        shot.setY(Commons.SHOT_SPEED);
        board.setDeaths(0);

        invokeUpdateShots();

        assertAll(
                () -> assertEquals(0, shot.getY()),
                () -> assertTrue(shot.isVisible()),
                () -> assertEquals(0, board.getDeaths())
        );
    }

    @Test // CP-BO-US-7 
    void testUpdateShotsAlienInvisibleNoColisiona() {
        Alien alien = new Alien(100, 100);
        alien.die();
        board.setAliens(new ArrayList<>(List.of(alien)));

        Shot shot = board.getShot();
        shot.setX(100);
        shot.setY(100);
        board.setDeaths(0);

        invokeUpdateShots();

        assertAll(
                () -> assertEquals(0, board.getDeaths()),
                () -> assertTrue(shot.isVisible())
        );
    }
}

