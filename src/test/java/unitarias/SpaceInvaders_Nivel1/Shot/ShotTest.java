package unitarias.SpaceInvaders_Nivel1.Shot;

import main.Commons;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import space_invaders.sprites.Shot;

import java.lang.reflect.Field;

import static org.junit.jupiter.api.Assertions.*;

public class ShotTest {

    private Shot shot;
    private int hSpace;
    private int vSpace;

    @BeforeEach
    void setup() {
        shot = new Shot();
        hSpace = getConstanteShot("H_SPACE");
        vSpace = getConstanteShot("V_SPACE");
    }

    private int getConstanteShot(String nombreCampo) {
        try {
            Field campo = Shot.class.getDeclaredField(nombreCampo);
            campo.setAccessible(true);
            return campo.getInt(shot);
        } catch (NoSuchFieldException | IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }

    @Test // CP-SH-SH-1
    void testShotConstructorPorDefecto() {
        shot = new Shot();

        assertAll(
                () -> assertNotNull(shot),
                () -> assertEquals(0, shot.getX()),
                () -> assertEquals(0, shot.getY())
        );
    }

    @Test // CP-SH-SH-2 
    void testShotConstructorParametrizado() {
        int x = 100;
        int y = 200;

        shot = new Shot(x, y);

        assertAll(
                () -> assertNotNull(shot),
                () -> assertEquals(x + hSpace, shot.getX()),
                () -> assertEquals(y - vSpace, shot.getY())
        );
    }

    @Test // CP-SH-SH-3 
    void testShotConstructorOrigen() {
        int x = 0;
        int y = 0;

        shot = new Shot(x, y);

        assertAll(
                () -> assertNotNull(shot),
                () -> assertEquals(hSpace, shot.getX()),
                () -> assertEquals(-vSpace, shot.getY())
        );
    }

    @Test // CP-SH-SH-4 
    void testShotConstructorLimiteSuperior() {
        int x = Commons.BOARD_WIDTH;
        int y = Commons.BOARD_HEIGHT;

        shot = new Shot(x, y);

        assertAll(
                () -> assertNotNull(shot),
                () -> assertEquals(x + hSpace, shot.getX()),
                () -> assertEquals(y - vSpace, shot.getY())
        );
    }
}

