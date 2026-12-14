package SpaceInvaders_Nivel5;

import io.cucumber.java.After;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;

import main.Board;
import main.Commons;
import space_invaders.sprites.Alien;
import space_invaders.sprites.Player;
import space_invaders.sprites.Shot;

import java.awt.event.KeyEvent;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class SpaceInvadersSteps {

    private Board board;
    private Player player;
    private Alien alien;
    private Shot shot;
    private Alien.Bomb bomb;
    private int xAnterior;
    private int deathsIniciales;

    @After
    public void limpiarEntorno() {
        if (board != null && board.getTimer() != null) {
            board.getTimer().stop();
        }
    }

    private void invocarMetodoPrivado(String nombreMetodo) throws Exception {
        Method metodo = Board.class.getDeclaredMethod(nombreMetodo);
        metodo.setAccessible(true);
        metodo.invoke(board);
    }

    private void pulsarTecla(int keyCode) {
        KeyEvent evento = new KeyEvent(
                board, KeyEvent.KEY_PRESSED, System.currentTimeMillis(),
                0, keyCode, KeyEvent.CHAR_UNDEFINED
        );
        player.keyPressed(evento);
    }

    private void soltarTecla(int keyCode) {
        KeyEvent evento = new KeyEvent(
                board, KeyEvent.KEY_RELEASED, System.currentTimeMillis(),
                0, keyCode, KeyEvent.CHAR_UNDEFINED
        );
        player.keyReleased(evento);
    }

    // ==================== ANTECEDENTES ====================

    @Dado("que se inicia una nueva partida de Space Invaders")
    public void iniciarNuevaPartida() {
        board = new Board();
        if (board.getTimer() != null) {
            board.getTimer().stop();
        }
    }

    @Y("el tablero y la nave del jugador están inicializados en estado activo")
    public void tableroYNaveActivos() {
        board.setInGame(true);
        player = board.getPlayer();
        assertNotNull(board);
        assertNotNull(player);
        assertTrue(board.isInGame());
        assertTrue(player.isVisible());
    }

    // ==================== ESCENARIO 1: MOVER LA NAVE ====================

    @Dado("que la nave del jugador se encuentra en una posición horizontal válida del tablero")
    public void naveEnPosicionValida() {
        xAnterior = player.getX();
        assertTrue(xAnterior >= Commons.BORDER_LEFT);
        assertTrue(xAnterior <= Commons.BOARD_WIDTH - Commons.BORDER_RIGHT);
    }

    @Cuando("el jugador pulsa la tecla de dirección izquierda")
    public void pulsarTeclaIzquierda() throws Exception {
        pulsarTecla(KeyEvent.VK_LEFT);
        invocarMetodoPrivado("update");
    }

    @Entonces("la coordenada X de la nave disminuye")
    public void verificarCoordenadaXDisminuye() {
        assertTrue(player.getX() < xAnterior, "La coordenada X debería haber disminuido");
        xAnterior = player.getX();
    }

    @Cuando("el jugador pulsa la tecla de dirección derecha")
    public void pulsarTeclaDerecha() throws Exception {
        soltarTecla(KeyEvent.VK_LEFT);
        pulsarTecla(KeyEvent.VK_RIGHT);
        invocarMetodoPrivado("update");
    }

    @Entonces("la coordenada X de la nave aumenta")
    public void verificarCoordenadaXAumenta() {
        assertTrue(player.getX() > xAnterior, "La coordenada X debería haber aumentado");
        xAnterior = player.getX();
    }

    @Y("si la nave alcanza el borde izquierdo o el borde derecho no se sale de los límites del tablero")
    public void verificarLimitesTablero() {
        // Comprobación en el borde izquierdo
        player.setX(Commons.BORDER_LEFT);
        pulsarTecla(KeyEvent.VK_LEFT);
        player.act();
        assertEquals(Commons.BORDER_LEFT, player.getX(), "La nave no debe superar el borde izquierdo");
        soltarTecla(KeyEvent.VK_LEFT);

        // Comprobación en el borde derecho
        int bordeDerecho = Commons.BOARD_WIDTH - Commons.BORDER_RIGHT;
        player.setX(bordeDerecho);
        pulsarTecla(KeyEvent.VK_RIGHT);
        player.act();
        assertEquals(bordeDerecho, player.getX(), "La nave no debe superar el borde derecho");
        soltarTecla(KeyEvent.VK_RIGHT);
    }

    // ==================== ESCENARIO 2: DISPARAR A UN ALIENÍGENA ====================

    @Dado("que existe un alienígena visible en el tablero")
    public void existeAlienigenaVisible() {
        alien = new Alien(100, 100);
        List<Alien> aliens = new ArrayList<>();
        aliens.add(alien);
        board.setAliens(aliens);
        assertTrue(alien.isVisible());
    }

    @Y("el contador de alienígenas eliminados está inicializado")
    public void contadorEliminadosInicializado() {
        board.setDeaths(0);
        deathsIniciales = board.getDeaths();
        assertEquals(0, deathsIniciales);
    }

    @Cuando("el jugador realiza un disparo que impacta en la posición del alienígena")
    public void jugadorRealizaDisparoImpactaAlien() throws Exception {
        shot = new Shot(alien.getX(), alien.getY());
        shot.setX(alien.getX());
        shot.setY(alien.getY());
        board.setShot(shot);
        invocarMetodoPrivado("update_shots");
    }

    @Entonces("el alienígena queda marcado como destruido")
    public void verificarAlienigenaDestruido() {
        assertTrue(alien.isDying(), "El alienígena debería quedar marcado como dying");
    }

    @Y("el disparo desaparece del tablero")
    public void verificarDisparoDesaparece() {
        assertFalse(shot.isVisible(), "El disparo debería dejar de ser visible tras impactar");
    }

    @Y("el contador de alienígenas eliminados se incrementa en {int}")
    public void verificarIncrementoContador(int incremento) {
        assertEquals(deathsIniciales + incremento, board.getDeaths());
    }

    // ==================== ESCENARIO 3: SER ELIMINADO POR UNA BOMBA ====================

    @Dado("que la nave del jugador está visible en el tablero")
    public void naveJugadorVisible() {
        assertTrue(player.isVisible());
    }

    @Y("existe una bomba alienígena activa en trayectoria de colisión con la nave")
    public void existeBombaActivaEnColision() {
        alien = new Alien(100, 50);
        bomb = alien.getBomb();
        bomb.setDestroyed(false);
        bomb.setX(player.getX());
        bomb.setY(player.getY());

        List<Alien> aliens = new ArrayList<>();
        aliens.add(alien);
        board.setAliens(aliens);
        assertFalse(bomb.isDestroyed());
    }

    @Cuando("la bomba impacta contra la nave del jugador")
    public void bombaImpactaContraJugador() throws Exception {
        invocarMetodoPrivado("update_bomb");
    }

    @Entonces("la bomba se marca como destruida")
    public void verificarBombaDestruida() {
        assertTrue(bomb.isDestroyed(), "La bomba debería quedar marcada como destruida");
    }

    @Y("la nave del jugador queda marcada como destruida")
    public void verificarJugadorDestruido() {
        assertTrue(player.isDying(), "La nave del jugador debería quedar marcada como dying");
    }
}
