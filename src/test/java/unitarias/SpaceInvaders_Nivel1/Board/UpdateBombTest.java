package unitarias.SpaceInvaders_Nivel1.Board;

import main.Board;
import main.Commons;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import space_invaders.sprites.Alien;
import space_invaders.sprites.Player;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class UpdateBombTest {

    private Board board;

    @BeforeEach
    void setup() {
        board = new Board();
    }

    private void invokeUpdateBomb() {
        try {
            Method metodo = Board.class.getDeclaredMethod("update_bomb");
            metodo.setAccessible(true);
            metodo.invoke(board);
        } catch (NoSuchMethodException | InvocationTargetException | IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }

    @Test // CP-BO-UB-1
    void testUpdateBombCaidaVerticalAumentaY() {
        Alien alien = new Alien(10, 50);
        Alien.Bomb bomb = alien.getBomb();
        bomb.setDestroyed(false);
        bomb.setX(10);
        bomb.setY(50);
        int prevY = bomb.getY();
        board.setAliens(new ArrayList<>(List.of(alien)));

        invokeUpdateBomb();

        assertEquals(prevY + Commons.BOMB_SPEED, bomb.getY());
    }

    @Test // CP-BO-UB-2
    void testUpdateBombDestruccionAlAlcanzarSuelo() {
        Alien alien = new Alien(50, 50);
        Alien.Bomb bomb = alien.getBomb();
        bomb.setDestroyed(false);
        bomb.setX(50);
        bomb.setY(Commons.GROUND - Commons.BOMB_HEIGHT);
        board.setAliens(new ArrayList<>(List.of(alien)));

        invokeUpdateBomb();

        assertTrue(bomb.isDestroyed());
    }

    @Test // CP-BO-UB-3
    void testUpdateBombImpactoDestruyeJugador() {
        Player player = board.getPlayer();
        Alien alien = new Alien(50, 50);
        Alien.Bomb bomb = alien.getBomb();
        bomb.setDestroyed(false);
        bomb.setX(player.getX());
        bomb.setY(player.getY());
        board.setAliens(new ArrayList<>(List.of(alien)));

        invokeUpdateBomb();

        assertTrue(player.isDying() || !player.isVisible());
    }

    @Test // CP-BO-UB-4 
    void testUpdateBombDestruidaNoImpacta() {
        Player player = board.getPlayer();
        Alien alien = new Alien(50, 50);
        alien.die(); 
        Alien.Bomb bomb = alien.getBomb();
        bomb.setDestroyed(true);
        bomb.setX(player.getX());
        bomb.setY(player.getY());
        board.setAliens(new ArrayList<>(List.of(alien)));

        invokeUpdateBomb();

        assertAll(
                () -> assertFalse(player.isDying()),
                () -> assertTrue(bomb.isDestroyed())
        );
    }

    @Test // CP-BO-UB-5
    void testUpdateBombJustoPorEncimaDelSueloSigueActiva() {
        Player player = board.getPlayer();
        player.setX(0);
        player.setY(0);

        int yInicial = Commons.GROUND - Commons.BOMB_HEIGHT - Commons.BOMB_SPEED - 1;
        Alien alien = new Alien(50, 50);
        Alien.Bomb bomb = alien.getBomb();
        bomb.setDestroyed(false);
        bomb.setX(50);
        bomb.setY(yInicial);
        board.setAliens(new ArrayList<>(List.of(alien)));

        invokeUpdateBomb();

        assertAll(
                () -> assertFalse(bomb.isDestroyed()),
                () -> assertEquals(yInicial + Commons.BOMB_SPEED, bomb.getY())
        );
    }

    @Test // CP-BO-UB-6 
    void testUpdateBombCreacionAleatoria() {
        Player player = board.getPlayer();
        player.setX(200);
        player.setY(280);

        Alien alien = new Alien(50, 50);
        Alien.Bomb bomb = alien.getBomb();
        bomb.setDestroyed(true);
        board.setAliens(new ArrayList<>(List.of(alien)));

        int intentos = 0;
        while (bomb.isDestroyed() && intentos < 500) {
            invokeUpdateBomb();
            intentos++;
        }

        assertAll(
                () -> assertFalse(bomb.isDestroyed(), "La bomba debe activarse cuando rand == CHANCE"),
                () -> assertEquals(50, bomb.getX(), "La bomba debe generarse en la X del alien"),
                () -> assertEquals(50 + Commons.BOMB_SPEED, bomb.getY(),
                        "La bomba debe descender BOMB_SPEED píxeles tras activarse")
        );
    }
}

