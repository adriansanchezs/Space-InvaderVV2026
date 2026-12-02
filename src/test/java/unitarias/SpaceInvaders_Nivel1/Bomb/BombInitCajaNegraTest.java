package unitarias.SpaceInvaders_Nivel1.Bomb;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import main.Commons;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import space_invaders.sprites.Alien;

public class BombInitCajaNegraTest {

    @Test
    @DisplayName("TC_BOMB_INIT_01: Inicialización con coordenadas intermedias válidas")
    void testInitBombValidCoordinates() {
        Alien.Bomb bomb = new Alien(50, 50).new Bomb(100, 150);
        // Si Bomb fuese clase independiente: Bomb bomb = new Bomb(100, 150);

        assertAll(
                () -> assertEquals(100, bomb.getX(), "La coordenada X debe conservarse si está dentro de los límites."),
                () -> assertEquals(150, bomb.getY(), "La coordenada Y debe conservarse si está dentro de los límites.")
        );
    }

    @Test
    @DisplayName("TC_BOMB_INIT_02: Valor límite en el origen de coordenadas (0, 0)")
    void testInitBombOriginBoundary() {
        Alien.Bomb bomb = new Alien(0, 0).new Bomb(0, 0);

        assertAll(
                () -> assertEquals(0, bomb.getX(), "La coordenada X = 0 es válida y debe conservarse."),
                () -> assertEquals(0, bomb.getY(), "La coordenada Y = 0 es válida y debe conservarse.")
        );
    }

    @Test
    @DisplayName("TC_BOMB_INIT_03: Coordenada X negativa debe ser reemplazada por 0")
    void testInitBombNegativeXClampedToZero() {
        Alien.Bomb bomb = new Alien(0, 0).new Bomb(-1, 150);

        assertAll(
                () -> assertEquals(0, bomb.getX(), "Si X es menor que 0, debe asignarse 0 según la especificación."),
                () -> assertEquals(150, bomb.getY(), "Y debe mantener su valor válido.")
        );
    }

    @Test
    @DisplayName("TC_BOMB_INIT_04: Coordenada Y negativa debe ser reemplazada por 0")
    void testInitBombNegativeYClampedToZero() {
        Alien.Bomb bomb = new Alien(0, 0).new Bomb(100, -1);

        assertAll(
                () -> assertEquals(100, bomb.getX(), "X debe mantener su valor válido."),
                () -> assertEquals(0, bomb.getY(), "Si Y es menor que 0, debe asignarse 0 según la especificación.")
        );
    }

    @Test
    @DisplayName("TC_BOMB_INIT_05: Ambas coordenadas negativas deben fijarse a 0")
    void testInitBombBothCoordinatesNegative() {
        Alien.Bomb bomb = new Alien(0, 0).new Bomb(-25, -30);

        assertAll(
                () -> assertEquals(0, bomb.getX(), "Coordenada X negativa debe ser sustituida por 0."),
                () -> assertEquals(0, bomb.getY(), "Coordenada Y negativa debe ser sustituida por 0.")
        );
    }

    @Test
    @DisplayName("TC_BOMB_INIT_06: Valor límite en el ancho máximo (Commons.BOARD_WIDTH)")
    void testInitBombRightEdgeBoundary() {
        Alien.Bomb bomb = new Alien(0, 0).new Bomb(Commons.BOARD_WIDTH, 150);

        assertAll(
                () -> assertEquals(Commons.BOARD_WIDTH, bomb.getX(),
                        "El límite máximo exacto BOARD_WIDTH debe ser respetado sin truncamiento extra."),
                () -> assertEquals(150, bomb.getY(),
                        "Si la coordenada X supera el ancho, se le debe asignar el valor máximo permitido.")

        );
    }

    @Test
    @DisplayName("TC_BOMB_INIT_07: Coordenada X que supera el margen debe truncarse a Commons.BOARD_WIDTH")
    void testInitBombXExceedingMarginClampedToMax() {
        Alien.Bomb bomb = new Alien(0, 0).new Bomb(Commons.BOARD_WIDTH + 1, 150);
        assertAll(
                () -> assertEquals(Commons.BOARD_WIDTH, bomb.getX(),
                        "Si la coordenada X supera el ancho, se le debe asignar el valor máximo permitido."),
                () -> assertEquals(150, bomb.getY(),
                        "Si la coordenada X supera el ancho, se le debe asignar el valor máximo permitido.")
        );
    }

    @Test
    @DisplayName("TC_BOMB_INIT_08: Coordenada Y que supera el margen debe truncarse al valor vertical máximo")
    void testInitBombYExceedingMarginClampedToMax() {
        Alien.Bomb bomb = new Alien(0, 0).new Bomb(100, Commons.BOARD_HEIGHT + 1);

        assertAll(
                () -> assertEquals(100, bomb.getX(),
                        "Si la coordenada Y supera el margen vertical, debe fijarse al valor máximo permitido."),
                () -> assertEquals(Commons.BOARD_HEIGHT, bomb.getY(),
                        "Si la coordenada Y supera el margen vertical, debe fijarse al valor máximo permitido.")
        );
    }

    @Test
    @DisplayName("TC_BOMB_INIT_09: Estado por defecto de la bomba tras inicializar")
    void testInitBombDefaultDestroyedState() {
        Alien.Bomb bomb = new Alien(0, 0).new Bomb(100, 150);

        // Verifica el flag de la bomba para asegurar que se encuentra inactiva hasta ser arrojada
        assertAll(
                () -> assertTrue(bomb.isDestroyed(),
                        "La bomba debe inicializarse en estado inactivo o destruido hasta que el alien decida soltarla.")
        );
    }
}
