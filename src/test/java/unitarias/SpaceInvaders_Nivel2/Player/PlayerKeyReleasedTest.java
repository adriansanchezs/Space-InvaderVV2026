package unitarias.SpaceInvaders_Nivel2.Player;

import main.*;
import org.junit.jupiter.api.*;
import space_invaders.sprites.*;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.lang.reflect.*;
import static org.junit.jupiter.api.Assertions.*;

public class PlayerKeyReleasedTest {
    Player player;
    private Component source;

    @BeforeEach
    void setUp(){
        player = new Player();
        source = new Canvas();
    }

    private void setDx(int valor) {
        try {
            Field campoDx = Sprite.class.getDeclaredField("dx");
            campoDx.setAccessible(true);
            campoDx.setInt(player, valor);
        } catch (NoSuchFieldException | IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }

    private int getDx() {
        try {
            Field campoDx = Sprite.class.getDeclaredField("dx");
            campoDx.setAccessible(true);
            return (int) campoDx.get(player);
        } catch (NoSuchFieldException | IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }

    @Test //CP-CB-PL-KR-1
    void testKeyReleasedDerecha(){
        setDx(2);
        KeyEvent event = new KeyEvent(source, KeyEvent.KEY_RELEASED,
                System.currentTimeMillis(), 0, KeyEvent.VK_RIGHT, KeyEvent.CHAR_UNDEFINED);

        player.keyReleased(event);

        assertEquals(0, getDx());
    }

    @Test //CP-CB-PL-KR-2
    void testKeyReleasedIzquierda(){
        setDx(-2);
        KeyEvent event = new KeyEvent(source, KeyEvent.KEY_RELEASED,
                System.currentTimeMillis(), 0, KeyEvent.VK_LEFT, KeyEvent.CHAR_UNDEFINED);

        player.keyReleased(event);

        assertEquals(0, getDx());
    }

    @Test //CP-CB-PL-KR-3
    void testKeyReleasedIncorrecta(){
        setDx(2);
        KeyEvent event = new KeyEvent(source, KeyEvent.KEY_RELEASED,
                System.currentTimeMillis(), 0, KeyEvent.VK_UP, KeyEvent.CHAR_UNDEFINED);

        player.keyReleased(event);

        assertEquals(2, getDx());
    }
}
