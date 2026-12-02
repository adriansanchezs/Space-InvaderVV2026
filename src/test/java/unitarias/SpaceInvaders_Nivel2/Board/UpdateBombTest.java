package unitarias.SpaceInvaders_Nivel2.Board;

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

    @Test // CP-CB-B-UB-1
    void testUB1_SinAliens() {
        board.setAliens(new ArrayList<>());

        invokeUpdateBomb();

        assertTrue(board.getAliens().isEmpty());
    }

    @Test // CP-CB-B-UB-2
    void testUB2_CreacionBombaAleatoriaYCaida() {
        Alien alien = new Alien(50, 50);
        Alien.Bomb bomb = alien.getBomb();
        bomb.setDestroyed(true);

        Player player = board.getPlayer();
        player.setX(200);
        player.setY(200);
        player.die();
        board.setAliens(new ArrayList<>(List.of(alien)));

        int intentos = 0;
        while (bomb.isDestroyed() && intentos < 500) {
            invokeUpdateBomb();
            intentos++;
        }

        assertAll(
                () -> assertFalse(bomb.isDestroyed(), "La bomba debe quedar activa al generarse"),
                () -> assertEquals(50, bomb.getX(), "La bomba debe nacer en la X del alien"),
                () -> assertEquals(50 + Commons.BOMB_SPEED, bomb.getY(),
                        "La bomba debe descender BOMB_SPEED píxeles tras crearse")
        );
    }

    @Test // CP-CB-B-UB-3
    void testUB3_ImpactoDirectoJugador() {
        Player player = board.getPlayer();
        Alien alien = new Alien(50, 50);
        Alien.Bomb bomb = alien.getBomb();
        bomb.setDestroyed(false);
        bomb.setX(player.getX());
        bomb.setY(player.getY());
        board.setAliens(new ArrayList<>(List.of(alien)));

        invokeUpdateBomb();

        assertAll(
                () -> assertTrue(bomb.isDestroyed(), "La bomba debe destruirse al impactar"),
                () -> assertTrue(player.isDying(), "El jugador debe marcarse como dying al ser alcanzado")
        );
    }

    @Test // CP-CB-B-UB-4
    void testUB4_BombaAlcanzaSuelo() {
        Player player = board.getPlayer();
        player.setX(0);
        player.setY(0);
        player.die();


        Alien alien = new Alien(50, 50);
        Alien.Bomb bomb = alien.getBomb();
        bomb.setDestroyed(false);
        bomb.setX(100);
        bomb.setY((Commons.GROUND - Commons.BOMB_HEIGHT) * Commons.BOMB_SPEED);
        board.setAliens(new ArrayList<>(List.of(alien)));

        invokeUpdateBomb();

        assertTrue(bomb.isDestroyed(), "La bomba debe destruirse al alcanzar GROUND - BOMB_HEIGHT");
    }

    @Test // CP-CB-B-UB-5
    void testUB5_JugadorInvisibleBombaCae() {
        Player player = board.getPlayer();
        player.die(); // visible = false

        Alien alien = new Alien(50, 50);
        Alien.Bomb bomb = alien.getBomb();
        bomb.setDestroyed(false);
        bomb.setX(100);
        bomb.setY(100);
        board.setAliens(new ArrayList<>(List.of(alien)));

        invokeUpdateBomb();

        assertAll(
                () -> assertFalse(bomb.isDestroyed()),
                () -> assertEquals(100 + Commons.BOMB_SPEED, bomb.getY())
        );
    }

    @Test // CP-CB-B-UB-6
    void testUB6_RandDistintoDeChanceNoCreaBomba() {
        Alien alien = new Alien(50, 50);
        Alien.Bomb bomb = alien.getBomb();
        board.setAliens(new ArrayList<>(List.of(alien)));

        boolean noCreada = false;
        for (int i = 0; i < 50 && !noCreada; i++) {
            bomb.setDestroyed(true);
            invokeUpdateBomb();
            if (bomb.isDestroyed()) {
                noCreada = true;
            }
        }

        assertTrue(noCreada, "Cuando rand != CHANCE la bomba debe permanecer destruida");
    }

    @Test // CP-CB-B-UB-7
    void testUB7_AlienInvisibleNoCreaBomba() {
        board.getPlayer().die();
        Alien alien = new Alien(50, 50);
        alien.die(); // visible = false
        Alien.Bomb bomb = alien.getBomb();
        bomb.setDestroyed(true);
        board.setAliens(new ArrayList<>(List.of(alien)));

        // Se repite 150 veces para garantizar que rand == CHANCE se evalúa con alien invisible
        for (int i = 0; i < 150; i++) {
            invokeUpdateBomb();
            assertTrue(bomb.isDestroyed(), "Un alien invisible nunca debe generar una bomba");
        }
    }

    @Test // CP-CB-B-UB-8
    void testUB8_BombaVivaNoSeReubicaEnAlien() {
        Player player = board.getPlayer();
        player.setX(200);
        player.setY(200);
        player.die();

        Alien alien = new Alien(50, 50);
        Alien.Bomb bomb = alien.getBomb();
        bomb.setDestroyed(false);
        board.setAliens(new ArrayList<>(List.of(alien)));

        for (int i = 0; i < 150; i++) {
            bomb.setX(500);
            bomb.setY(80);
            invokeUpdateBomb();
            assertEquals(500, bomb.getX(), "Una bomba activa no debe reubicarse en el alien");
        }

        assertEquals(80 + Commons.BOMB_SPEED, bomb.getY(),
                "La bomba activa debe descender BOMB_SPEED píxeles");
    }

    @Test // CP-CB-B-UB-9
    void testUB9_SinImpactoBombXMenorQuePlayerX() {
        Player player = board.getPlayer();
        player.setX(200);
        player.setY(200);

        Alien alien = new Alien(50, 50);
        Alien.Bomb bomb = alien.getBomb();
        bomb.setDestroyed(false);
        bomb.setX(200 - 1);
        bomb.setY(200);
        board.setAliens(new ArrayList<>(List.of(alien)));

        invokeUpdateBomb();

        assertAll(
                () -> assertFalse(player.isDying()),
                () -> assertFalse(bomb.isDestroyed()),
                () -> assertEquals(200 + Commons.BOMB_SPEED, bomb.getY())
        );
    }

    @Test // CP-CB-B-UB-10
    void testUB10_SinImpactoBombXMayorQueLimiteDerechoPlayer() {
        Player player = board.getPlayer();
        player.setX(200);
        player.setY(200);

        Alien alien = new Alien(50, 50);
        Alien.Bomb bomb = alien.getBomb();
        bomb.setDestroyed(false);
        bomb.setX(200 + Commons.PLAYER_WIDTH + 1);
        bomb.setY(200);
        board.setAliens(new ArrayList<>(List.of(alien)));

        invokeUpdateBomb();

        assertAll(
                () -> assertFalse(player.isDying()),
                () -> assertFalse(bomb.isDestroyed()),
                () -> assertEquals(200 + Commons.BOMB_SPEED, bomb.getY())
        );
    }

    @Test // CP-CB-B-UB-11
    void testUB11_SinImpactoBombYMenorQuePlayerY() {
        Player player = board.getPlayer();
        player.setX(200);
        player.setY(200);

        Alien alien = new Alien(50, 50);
        Alien.Bomb bomb = alien.getBomb();
        bomb.setDestroyed(false);
        bomb.setX(200);
        bomb.setY(200 - 1);
        board.setAliens(new ArrayList<>(List.of(alien)));

        invokeUpdateBomb();

        assertAll(
                () -> assertFalse(player.isDying()),
                () -> assertFalse(bomb.isDestroyed()),
                () -> assertEquals(199 + Commons.BOMB_SPEED, bomb.getY())
        );
    }

    @Test // CP-CB-B-UB-12
    void testUB12_SinImpactoBombYMayorQueLimiteInferiorPlayer() {
        Player player = board.getPlayer();
        player.setX(200);
        player.setY(200);

        Alien alien = new Alien(50, 50);
        Alien.Bomb bomb = alien.getBomb();
        bomb.setDestroyed(false);
        bomb.setX(200);
        bomb.setY(200 + Commons.PLAYER_HEIGHT + 1);
        board.setAliens(new ArrayList<>(List.of(alien)));

        invokeUpdateBomb();

        assertAll(
                () -> assertFalse(player.isDying()),
                () -> assertFalse(bomb.isDestroyed()),
                () -> assertEquals(200 + Commons.PLAYER_HEIGHT + 1 + Commons.BOMB_SPEED, bomb.getY())
        );
    }

    @Test // CP-CB-B-UB-13
    void testUB13_ImpactoLimiteSuperiorHitboxJugador() {
        Player player = board.getPlayer();
        player.setX(200);
        player.setY(200);

        Alien alien = new Alien(50, 50);
        Alien.Bomb bomb = alien.getBomb();
        bomb.setDestroyed(false);
        bomb.setX(200 + Commons.PLAYER_WIDTH);
        bomb.setY(200 + Commons.PLAYER_HEIGHT);
        board.setAliens(new ArrayList<>(List.of(alien)));

        invokeUpdateBomb();

        assertAll(
                () -> assertTrue(bomb.isDestroyed()),
                () -> assertTrue(player.isDying())
        );
    }

    @Test // CP-CB-B-UB-14
    void testUB14_BombaJustoAntesDelSueloSigueViva() {
        Player player = board.getPlayer();
        player.setX(0);
        player.setY(0);

        int yInicial = Commons.GROUND - Commons.BOMB_HEIGHT - Commons.BOMB_SPEED - 1;
        Alien alien = new Alien(50, 50);
        Alien.Bomb bomb = alien.getBomb();
        bomb.setDestroyed(false);
        bomb.setX(0);
        bomb.setY(yInicial);
        board.setAliens(new ArrayList<>(List.of(alien)));

        invokeUpdateBomb();

        assertAll(
                () -> assertFalse(bomb.isDestroyed(), "La bomba aún no ha alcanzado el suelo"),
                () -> assertEquals(yInicial + Commons.BOMB_SPEED, bomb.getY())
        );
    }

    @Test // CP-CB-B-UB-15
    void testUB15_BucleDosAliens() {
        Player player = board.getPlayer();
        player.setX(200);
        player.setY(200);

        Alien alien1 = new Alien(50, 50);
        Alien alien2 = new Alien(100, 50);
        board.setAliens(new ArrayList<>(List.of(alien1, alien2)));

        for (int i = 0; i < 50; i++) {
            player.setDying(false);
            alien1.getBomb().setDestroyed(false);
            alien1.getBomb().setX(player.getX());
            alien1.getBomb().setY(player.getY());
            alien2.getBomb().setDestroyed(true);

            invokeUpdateBomb();

            if (alien2.getBomb().isDestroyed()) {
                break;
            }
        }

        assertAll(
                () -> assertTrue(alien1.getBomb().isDestroyed(), "Bomba 1 debe destruirse al impactar"),
                () -> assertTrue(alien2.getBomb().isDestroyed(), "Bomba 2 debe seguir destruida"),
                () -> assertTrue(player.isDying(), "El jugador debe marcarse como dying")
        );
    }
}
