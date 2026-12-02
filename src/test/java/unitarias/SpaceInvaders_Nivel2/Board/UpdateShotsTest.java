package unitarias.SpaceInvaders_Nivel2.Board;

import main.Board;
import main.Commons;
import org.junit.jupiter.api.BeforeEach;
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

    @Test // CP-CB-B-US-1
    void testUS1_DisparoInvisible() {
        Shot shot = new Shot();
        shot.setX(100);
        shot.setY(100);
        shot.die();
        board.setShot(shot);

        invokeUpdateShots();

        assertAll(
                () -> assertFalse(shot.isVisible()),
                () -> assertEquals(100, shot.getY())
        );
    }

    @Test // CP-CB-B-US-2
    void testUS2_SinImpactoShotXMenorQueAlienX() {
        Alien alien = new Alien(200, 200);
        board.setAliens(new ArrayList<>(List.of(alien)));

        Shot shot = new Shot();
        shot.setX(199);
        shot.setY(200);
        board.setShot(shot);
        board.setDeaths(0);

        invokeUpdateShots();

        assertAll(
                () -> assertEquals(200 - Commons.SHOT_SPEED, shot.getY()),
                () -> assertTrue(shot.isVisible()),
                () -> assertEquals(0, board.getDeaths())
        );
    }

    @Test // CP-CB-B-US-3
    void testUS3_ColisionDirectaAlien() {
        Alien alien = new Alien(50, 50);
        board.setAliens(new ArrayList<>(List.of(alien)));

        Shot shot = new Shot();
        shot.setX(50);
        shot.setY(50);
        board.setShot(shot);
        board.setDeaths(0);

        invokeUpdateShots();

        assertAll(
                () -> assertTrue(alien.isDying()),
                () -> assertFalse(shot.isVisible()),
                () -> assertEquals(1, board.getDeaths())
        );
    }

    @Test // CP-CB-B-US-4
    void testUS4_DisparoSalePorLimiteSuperior() {
        Alien alien = new Alien(200, 200);
        board.setAliens(new ArrayList<>(List.of(alien)));

        Shot shot = new Shot();
        shot.setX(100);
        shot.setY(Commons.SHOT_SPEED - 1);
        board.setShot(shot);
        board.setDeaths(0);

        invokeUpdateShots();

        assertAll(
                () -> assertFalse(shot.isVisible(), "El disparo debe desaparecer al salir por arriba"),
                () -> assertEquals(0, board.getDeaths(), "No debe sumar deaths al salir del tablero")
        );
    }

    @Test // CP-CB-B-US-5
    void testUS5_AlienInvisibleSinColision() {
        Alien alien = new Alien(100, 150);
        alien.die();
        board.setAliens(new ArrayList<>(List.of(alien)));

        Shot shot = new Shot();
        shot.setX(100);
        shot.setY(150);
        board.setShot(shot);
        board.setDeaths(0);

        invokeUpdateShots();

        assertAll(
                () -> assertEquals(150 - Commons.SHOT_SPEED, shot.getY()),
                () -> assertEquals(0, board.getDeaths()),
                () -> assertFalse(alien.isDying())
        );
    }

    @Test // CP-CB-B-US-6
    void testUS6_SinAliensAvanza() {
        board.setAliens(new ArrayList<>());

        Shot shot = new Shot();
        shot.setX(100);
        shot.setY(150);
        board.setShot(shot);
        board.setDeaths(0);

        invokeUpdateShots();

        assertAll(
                () -> assertEquals(150 - Commons.SHOT_SPEED, shot.getY()),
                () -> assertEquals(0, board.getDeaths())
        );
    }

    @Test // CP-CB-B-US-7
    void testUS7_ColisionPrimerAlienSegundoIntacto() {
        Alien alien1 = new Alien(50, 50);
        Alien alien2 = new Alien(200, 200);
        board.setAliens(new ArrayList<>(List.of(alien1, alien2)));

        Shot shot = new Shot();
        shot.setX(50);
        shot.setY(50);
        board.setShot(shot);
        board.setDeaths(0);

        invokeUpdateShots();

        assertAll(
                () -> assertTrue(alien1.isDying()),
                () -> assertFalse(alien2.isDying()),
                () -> assertFalse(shot.isVisible()),
                () -> assertEquals(1, board.getDeaths())
        );
    }

    @Test // CP-CB-B-US-8
    void testUS8_SinImpactoShotXMayorQueLimiteDerechoAlien() {
        Alien alien = new Alien(200, 200);
        board.setAliens(new ArrayList<>(List.of(alien)));

        Shot shot = new Shot();
        shot.setX(200 + Commons.ALIEN_WIDTH + 1);
        shot.setY(200);
        board.setShot(shot);
        board.setDeaths(0);

        invokeUpdateShots();

        assertAll(
                () -> assertTrue(shot.isVisible()),
                () -> assertEquals(0, board.getDeaths())
        );
    }

    @Test // CP-CB-B-US-9
    void testUS9_SinImpactoShotYMenorQueAlienY() {
        Alien alien = new Alien(200, 200);
        board.setAliens(new ArrayList<>(List.of(alien)));

        Shot shot = new Shot();
        shot.setX(200);
        shot.setY(199);
        board.setShot(shot);
        board.setDeaths(0);

        invokeUpdateShots();

        assertAll(
                () -> assertTrue(shot.isVisible()),
                () -> assertEquals(0, board.getDeaths())
        );
    }

    @Test // CP-CB-B-US-10
    void testUS10_SinImpactoShotYMayorQueLimiteInferiorAlien() {
        Alien alien = new Alien(200, 200);
        board.setAliens(new ArrayList<>(List.of(alien)));

        Shot shot = new Shot();
        shot.setX(200);
        shot.setY(200 + Commons.ALIEN_HEIGHT + 1);
        board.setShot(shot);
        board.setDeaths(0);

        invokeUpdateShots();

        assertAll(
                () -> assertTrue(shot.isVisible()),
                () -> assertEquals(0, board.getDeaths())
        );
    }
}
