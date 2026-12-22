package SpaceInvaders_Nivel4;

import main.Board;
import main.Commons;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InOrder;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import space_invaders.sprites.Alien;
import space_invaders.sprites.Player;
import space_invaders.sprites.Shot;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class BoardIntegrationTest {

    private Board board;

    @Mock
    private Player playerMock;

    @Mock
    private Shot shotMock;

    @Mock
    private Alien alienMock;

    @Mock
    private Alien.Bomb bombMock;

    @BeforeEach
    void setUp() {
        board = new Board();

        if (board.getTimer() != null) {
            board.getTimer().stop();
        }
    }

    @AfterEach
    void tearDown() {
        if (board != null && board.getTimer() != null
                && board.getTimer().isRunning()) {
            board.getTimer().stop();
        }
    }

    private void invokePrivateBoardMethod(String methodName) throws Exception {
        Method method = Board.class.getDeclaredMethod(methodName);
        method.setAccessible(true);
        method.invoke(board);
    }

    @Test
    @DisplayName("CP-INT-BO-GI-1: gameInit() inicializa 24 aliens con bombas destruidas, player en (179, 280) y shot")
    void testGameInitIntegration() throws Exception {
        invokePrivateBoardMethod("gameInit");

        assertNotNull(board.getAliens());
        assertEquals(Commons.NUMBER_OF_ALIENS_TO_DESTROY, board.getAliens().size());

        for (Alien alien : board.getAliens()) {
            assertNotNull(alien.getBomb());
            assertTrue(alien.getBomb().isDestroyed());
        }

        assertNotNull(board.getPlayer());
        assertEquals(179, board.getPlayer().getX());
        assertEquals(280, board.getPlayer().getY());
        assertNotNull(board.getShot());
    }

    @Test
    @DisplayName("CP-INT-AL-CO-1: Alien(-10, 50) acota a 0 tanto alien.getX() como alien.getBomb().getX()")
    void testAlienConstructorPropagatesClampedCoordinatesToBomb() {
        Alien alien = new Alien(-10, 50);

        assertEquals(0, alien.getX());
        assertEquals(50, alien.getY());
        assertNotNull(alien.getBomb());
        assertEquals(0, alien.getBomb().getX());
        assertEquals(50, alien.getBomb().getY());
    }

    @Test
    @DisplayName("CP-INT-BO-UP-1: update() con inGame=true y deaths=0 respeta el orden de llamadas (InOrder)")
    void testUpdateCallsOrderWhenInGame() throws Exception {
        when(shotMock.isVisible()).thenReturn(false);
        when(alienMock.isVisible()).thenReturn(true);
        when(alienMock.getX()).thenReturn(100);
        when(alienMock.getY()).thenReturn(50);
        when(alienMock.getBomb()).thenReturn(bombMock);
        when(bombMock.isDestroyed()).thenReturn(true);

        board.setInGame(true);
        board.setDeaths(0);
        board.setPlayer(playerMock);
        board.setShot(shotMock);
        board.setAliens(new ArrayList<>(List.of(alienMock)));

        invokePrivateBoardMethod("update");

        InOrder inOrder = inOrder(playerMock, shotMock, alienMock, bombMock);

        inOrder.verify(playerMock).act();
        inOrder.verify(shotMock).isVisible();
        inOrder.verify(alienMock).act(anyInt());
        inOrder.verify(alienMock).getBomb();
        inOrder.verify(bombMock, atLeastOnce()).isDestroyed();
    }

    @Test
    @DisplayName("CP-INT-BO-UP-2: update() al alcanzar NUMBER_OF_ALIENS_TO_DESTROY detiene el timer, gana y llama a player.act()")
    void testUpdateStopsTimerAndWinsWhenAllAliensDestroyed() throws Exception {
        Player playerSpy = spy(new Player());

        board.setPlayer(playerSpy);
        board.setAliens(new ArrayList<>());
        board.setDeaths(Commons.NUMBER_OF_ALIENS_TO_DESTROY);
        board.setInGame(true);

        board.getTimer().start();
        assertTrue(board.getTimer().isRunning());

        invokePrivateBoardMethod("update");

        assertFalse(board.isInGame());
        assertEquals("Game won!", board.getMessage());
        assertFalse(board.getTimer().isRunning());

        verify(playerSpy).act();
    }

    @Test
    @DisplayName("CP-INT-BO-US-1: update_shots() con colisión en (100, 100) marca alien dying, mata shot y suma deaths")
    void testUpdateShotsCollisionWithAlien() throws Exception {
        Alien alienSpy = spy(new Alien(100, 100));
        Shot shotSpy = spy(new Shot(100, 100));

        shotSpy.setX(100);
        shotSpy.setY(100);

        board.setAliens(new ArrayList<>(List.of(alienSpy)));
        board.setShot(shotSpy);
        board.setDeaths(0);

        invokePrivateBoardMethod("update_shots");

        verify(alienSpy).setDying(true);
        verify(shotSpy).die();

        assertEquals(1, board.getDeaths());
        assertTrue(alienSpy.isDying());
        assertFalse(shotSpy.isVisible());
    }

    @Test
    @DisplayName("CP-INT-BO-UA-1: update_aliens() en borde derecho baja GO_DOWN, invierte direction a -1 y llama a alien.act(-1)")
    void testUpdateAliensRightBorderBounce() throws Exception {
        int initialY = 50;

        Alien alienSpy = spy(new Alien(
                Commons.BOARD_WIDTH - Commons.BORDER_RIGHT,
                initialY
        ));

        board.setAliens(new ArrayList<>(List.of(alienSpy)));
        board.setDirection(1);

        invokePrivateBoardMethod("update_aliens");

        assertEquals(-1, board.getDirection());
        assertEquals(initialY + Commons.GO_DOWN, alienSpy.getY());

        verify(alienSpy).act(-1);
    }

    @Test
    @DisplayName("CP-INT-BO-UA-2: update_aliens() en borde izquierdo invierte direction a 1, desciende, activa invasión y llama a alien.act(1)")
    void testUpdateAliensLeftBorderAndInvasion() throws Exception {
        int initialY = Commons.GROUND - Commons.ALIEN_HEIGHT;
        Alien alien = new Alien(Commons.BORDER_LEFT, initialY);

        board.setAliens(new ArrayList<>(List.of(alien)));
        board.setDirection(-1);
        board.setInGame(true);

        invokePrivateBoardMethod("update_aliens");

        assertEquals(1, board.getDirection());
        assertEquals(initialY + Commons.GO_DOWN, alien.getY());
        assertEquals(Commons.BORDER_LEFT + 1, alien.getX());
        assertFalse(board.isInGame());
        assertEquals("Invasion!", board.getMessage());
    }

    @Test
    @DisplayName("CP-INT-BO-UB-1: update_bomb() con bomba activa sobre jugador visible llama a player.setDying(true) y bomb.setDestroyed(true)")
    void testUpdateBombHitsPlayer() throws Exception {
        Player playerSpy = spy(new Player());

        Alien alienSpy = spy(new Alien(100, 50));
        Alien.Bomb bombSpy = spy(alienSpy.getBomb());

        bombSpy.setDestroyed(false);
        bombSpy.setX(playerSpy.getX());
        bombSpy.setY(playerSpy.getY());

        doReturn(bombSpy).when(alienSpy).getBomb();

        board.setPlayer(playerSpy);
        board.setAliens(new ArrayList<>(List.of(alienSpy)));

        invokePrivateBoardMethod("update_bomb");

        verify(playerSpy).setDying(true);
        verify(bombSpy).setDestroyed(true);

        assertTrue(playerSpy.isDying());
        assertTrue(bombSpy.isDestroyed());
    }

    @Test
    @DisplayName("CP-INT-BO-UB-2: update_bomb() destruye la bomba al alcanzar el suelo sin dañar al jugador")
    void testUpdateBombHitsGroundWithoutHittingPlayer() throws Exception {
        Player player = new Player();
        Alien alien = new Alien(10, 50);
        Alien.Bomb bomb = alien.getBomb();

        bomb.setDestroyed(false);
        bomb.setX(10);
        bomb.setY(Commons.GROUND - Commons.BOMB_HEIGHT - Commons.BOMB_SPEED);

        board.setPlayer(player);
        board.setAliens(new ArrayList<>(List.of(alien)));

        invokePrivateBoardMethod("update_bomb");

        assertEquals(Commons.GROUND - Commons.BOMB_HEIGHT, bomb.getY());
        assertTrue(bomb.isDestroyed());
        assertFalse(player.isDying());
    }
}
