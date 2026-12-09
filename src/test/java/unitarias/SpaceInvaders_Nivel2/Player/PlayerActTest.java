package unitarias.SpaceInvaders_Nivel2.Player;

import main.*;
import org.junit.jupiter.api.*;
import space_invaders.sprites.*;
import java.lang.reflect.*;
import static org.junit.jupiter.api.Assertions.*;

public class PlayerActTest {

    private Player player;

    @BeforeEach
    void setUp(){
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

    @Test //CP-CB-PL-ACT-1
    void testActCaminoLimiteDerecha(){
        try {
            Field width = Player.class.getDeclaredField("width");
            width.setAccessible(true);
            int valorWidth = width.getInt(player);
            player.setX(Commons.BOARD_WIDTH * 2 * valorWidth);

        } catch (NoSuchFieldException | IllegalAccessException e) {
            throw new RuntimeException(e);
        }
        setDx(2);

        player.act();

        assertEquals(328, player.getX(), "Posicion del jugador fijada en 2 al alcanzar el limite por la derecha");
    }

    @Test //CP-CB-PL-ACT-2
    void testActNormal(){
        player.setX(150);
        setDx(2);

        player.act();

        assertEquals(152, player.getX(), "Posicion sumada correctamente sin entrar en limites");
    }

    @Test //CP-CB-PL-ACT-3
    void testActCaminoLimiteIzquierda(){
        player.setX(Commons.BORDER_LEFT);
        setDx(-2);

        player.act();

        assertEquals(Commons.BORDER_LEFT, player.getX(), "Posicion del jugador fijada en 2 al alcanzar el limite por la izquierda");
    }

    @Test //CP-CB-PL-ACT-4
    void testActCaminoLimiteDerecha2(){
        try {
            Field width = Player.class.getDeclaredField("width");
            width.setAccessible(true);
            int valorWidth = width.getInt(player);
            player.setX(Commons.BOARD_WIDTH - 2 * valorWidth);

        } catch (NoSuchFieldException | IllegalAccessException e) {
            throw new RuntimeException(e);
        }
        setDx(2);

        player.act();

        assertEquals(328, player.getX(), "Posicion sumada correctamente sin entrar en limites");
    }
}
