package unitarias.SpaceInvaders_Nivel1.Alien;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import main.Commons;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import space_invaders.sprites.Alien;

public class AlienConstCajaNegraTest {

    @Test
    @DisplayName("TC_INIT_01: Coordenadas intermedias válidas")
    void testInitAlienValidCoordinates() {
        Alien alien = new Alien(100, 50);
        assertAll(
                () -> assertEquals(100, alien.getX(), "La coordenada X debe conservarse si está en rango."),
                () -> assertEquals(50, alien.getY(), "La coordenada Y debe conservarse si está en rango.")
        );
    }

    @Test
    @DisplayName("TC_INIT_02: Valor límite en el origen exacto (0, 0)")
    void testInitAlienOriginBoundary() {
        Alien alien = new Alien(0, 0);
        assertAll(
                () -> assertEquals(0, alien.getX(), "La coordenada X = 0 es válida y debe mantenerse."),
                () -> assertEquals(0, alien.getY(), "La coordenada Y = 0 es válida y debe mantenerse.")
        );
    }

    @Test
    @DisplayName("TC_INIT_03: Coordenada X negativa debe reemplazarse por 0")
    void testInitAlienNegativeXReplacedByZero() {
        Alien alien = new Alien(-1, 50);
        assertAll(
                () -> assertEquals(0, alien.getX(), "Si X es negativo, la especificación exige que se reemplace por 0."),
                () -> assertEquals(50, alien.getY(), "Y debe mantener su valor si es positivo.")
        );
    }

    @Test
    @DisplayName("TC_INIT_04: Coordenada Y negativa debe reemplazarse por 0")
    void testInitAlienNegativeYReplacedByZero() {
        Alien alien = new Alien(100, -1);
        assertAll(
                () -> assertEquals(100, alien.getX(), "X debe mantener su valor si es positivo."),
                () -> assertEquals(0, alien.getY(), "Si Y es negativo, la especificación exige que se reemplace por 0.")
        );
    }

    @Test
    @DisplayName("TC_INIT_05: Coordenadas X e Y negativas simultáneamente")
    void testInitAlienBothNegativeCoordinates() {
        Alien alien = new Alien(-50, -20);
        assertAll(
                () -> assertEquals(0, alien.getX(), "X negativo debe ajustarse a 0."),
                () -> assertEquals(0, alien.getY(), "Y negativo debe ajustarse a 0.")
        );
    }

    @Test
    @DisplayName("TC_INIT_06: Valor límite en el ancho máximo permitido para X")
    void testInitAlienRightEdgeBoundary() {
        Alien alien = new Alien(Commons.BOARD_WIDTH, 50);
        assertAll(
                () -> assertEquals(Commons.BOARD_WIDTH, alien.getX(), "X en el valor BOARD_WIDTH debe mantenerse como máximo válido."),
                () -> assertEquals(50, alien.getY(), "Y no debe cambiarse si está bien.")
        );
    }

    @Test
    @DisplayName("TC_INIT_07: Coordenada X que supera el margen debe truncarse al máximo (BOARD_WIDTH)")
    void testInitAlienXExceedingMarginClampedToMax() {
        Alien alien = new Alien(Commons.BOARD_WIDTH + 100, 50);
        assertAll(
                () -> assertEquals(Commons.BOARD_WIDTH, alien.getX(),
                        "Si X supera el margen de la pantalla, debe fijarse en Commons.BOARD_WIDTH."),
                () -> assertEquals(50, alien.getY(),
                        "Si X supera el margen de la pantalla, Y no debería de cambiarse si está bien.")

        );
    }

    @Test
    @DisplayName("TC_INIT_08: Coordenada Y que supera el margen debe truncarse al máximo vertical")
    void testInitAlienYExceedingMarginClampedToMax() {
        // En función de si la constante usada en Commons es BOARD_HEIGHT o GROUND:
        Alien alien = new Alien(100, Commons.BOARD_HEIGHT + 50);
        assertAll(
                () -> assertEquals(Commons.BOARD_HEIGHT, alien.getY(),
                        "Si Y supera el margen vertical, debe fijarse al límite máximo permitido."),
                () -> assertEquals(100, alien.getX(),
                "Si Y supera el margen vertical, X no debería de cambiarse si está bien.")

        );
    }

    @Test
    @DisplayName("TC_INIT_09: Postcondición de operatividad y recursos tras inicializar")
    void testInitAlienOperativeStateAndResources() {
        Alien alien = new Alien(100, 50);
        assertAll(
                () -> assertTrue(alien.isVisible(), "El alien debe quedar visible y operativo tras initAlien."),
                () -> assertNotNull(alien.getBomb(), "El alien debe inicializar todos sus recursos subordinados (bomba).")
        );
    }
}
