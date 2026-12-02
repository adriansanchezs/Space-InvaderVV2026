package unitarias.SpaceInvaders_Nivel1.Player;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import space_invaders.sprites.Player;
import space_invaders.sprites.Sprite;

import java.awt.Canvas;
import java.awt.Component;
import java.awt.event.KeyEvent;
import java.lang.reflect.Field;

import static org.junit.jupiter.api.Assertions.*;

public class PlayerKeyReleasedTest {

    private Player player;
    private Component source;

    @BeforeEach
    void setup() {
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

    @Test //CP-PL-KR-1
    void testKeyReleasedIzquierda() {
        setDx(-2);
        KeyEvent event = new KeyEvent(source, KeyEvent.KEY_RELEASED,
                System.currentTimeMillis(), 0, KeyEvent.VK_LEFT, KeyEvent.CHAR_UNDEFINED);

        player.keyReleased(event);

        assertEquals(0, getDx());
    }

    @Test //CP-PL-KR-2
    void testKeyReleasedDerecha() {
        setDx(2);
        KeyEvent event = new KeyEvent(source, KeyEvent.KEY_RELEASED,
                System.currentTimeMillis(), 0, KeyEvent.VK_RIGHT, KeyEvent.CHAR_UNDEFINED);

        player.keyReleased(event);

        assertEquals(0, getDx());
    }

    @Test //CP-PL-KR-3
    void testKeyReleasedOtraTecla() {
        setDx(2);
        KeyEvent event = new KeyEvent(source, KeyEvent.KEY_RELEASED,
                System.currentTimeMillis(), 0, KeyEvent.VK_SPACE, KeyEvent.CHAR_UNDEFINED);

        player.keyReleased(event);

        assertEquals(2, getDx());
    }

}
