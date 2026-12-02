package unitarias.SpaceInvaders_Nivel1.Player;

import main.Commons;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import space_invaders.sprites.Player;
import space_invaders.sprites.Sprite;

import java.lang.reflect.Field;

import static org.junit.jupiter.api.Assertions.*;

public class PlayerActTest {

    private Player player;

    @BeforeEach
    void setup() {
        player = new Player();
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

    @Test // CP-PL-AC-1 
    void testActReposo() {
        player.setX(150);
        player.setY(280);
        setDx(0);

        player.act();

        assertAll(
                () -> assertEquals(150, player.getX()),
                () -> assertEquals(280, player.getY())
        );
    }

    @Test // CP-PL-AC-2
    void testActMovimientoDerecha() {
        player.setX(150);
        player.setY(280);
        setDx(2);

        player.act();

        assertAll(
                () -> assertEquals(152, player.getX()),
                () -> assertEquals(280, player.getY())
        );
    }

    @Test // CP-PL-AC-3 
    void testActMovimientoIzquierda() {
        player.setX(150);
        player.setY(280);
        setDx(-2);

        player.act();

        assertAll(
                () -> assertEquals(148, player.getX()),
                () -> assertEquals(280, player.getY())
        );
    }

    @Test // CP-PL-AC-4
    void testActLimiteIzquierdo() {
        player.setX(Commons.BORDER_LEFT);
        setDx(-2);

        player.act();

        assertEquals(Commons.BORDER_LEFT, player.getX());
    }

    @Test // CP-PL-AC-5
    void testActLimiteDerecho() {
        int limiteDerecho = Commons.BOARD_WIDTH - Commons.BORDER_RIGHT;
        player.setX(limiteDerecho);
        setDx(2);

        player.act();

        assertEquals(limiteDerecho, player.getX());
    }
}

