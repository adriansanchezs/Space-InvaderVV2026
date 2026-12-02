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

public class PlayerKeyPressedTest {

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

    @Test //CP-PL-KP-1
    void testKeyPressedIzquierda() {
        setDx(0);
        KeyEvent event = new KeyEvent(source, KeyEvent.KEY_PRESSED,
                System.currentTimeMillis(), 0, KeyEvent.VK_LEFT, KeyEvent.CHAR_UNDEFINED);

        player.keyPressed(event);

        assertEquals(-2, getDx());
    }

    @Test //CP-PL-KP-2
    void testKeyPressedDerecha() {
        setDx(0);
        KeyEvent event = new KeyEvent(source, KeyEvent.KEY_PRESSED,
                System.currentTimeMillis(), 0, KeyEvent.VK_RIGHT, KeyEvent.CHAR_UNDEFINED);

        player.keyPressed(event);

        assertEquals(2, getDx());
    }

    @Test //CP-PL-KP-3
    void testKeyPressedOtraTecla() {
        setDx(0);
        KeyEvent event = new KeyEvent(source, KeyEvent.KEY_PRESSED,
                System.currentTimeMillis(), 0, KeyEvent.VK_SPACE, KeyEvent.CHAR_UNDEFINED);

        player.keyPressed(event);

        assertEquals(0, getDx());
    }

}
