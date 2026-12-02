package unitarias.SpaceInvaders_Nivel2.Player;

import main.*;
import org.junit.jupiter.api.*;
import space_invaders.sprites.*;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.lang.reflect.*;
import static org.junit.jupiter.api.Assertions.*;

public class PlayerKeyPressedTest {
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

    @Test //CP-CB-PL-KP-1
    void testKeyPressedDerecha(){
        setDx(0);
        KeyEvent event = new KeyEvent(source, KeyEvent.KEY_PRESSED,
                System.currentTimeMillis(), 0, KeyEvent.VK_RIGHT, KeyEvent.CHAR_UNDEFINED);

        player.keyPressed(event);

        assertEquals(2, getDx());
    }

    @Test //CP-CB-PL-KP-2
    void testKeyPressedIzquierda(){
        setDx(0);
        KeyEvent event = new KeyEvent(source, KeyEvent.KEY_PRESSED,
                System.currentTimeMillis(), 0, KeyEvent.VK_LEFT, KeyEvent.CHAR_UNDEFINED);

        player.keyPressed(event);

        assertEquals(-2, getDx());
    }

    @Test //CP-CB-PL-KP-3
    void testKeyPressedIncorrecta(){
        setDx(0);
        KeyEvent event = new KeyEvent(source, KeyEvent.KEY_PRESSED,
                System.currentTimeMillis(), 0, KeyEvent.VK_UP, KeyEvent.CHAR_UNDEFINED);

        player.keyPressed(event);

        assertEquals(0, getDx());
    }
}
