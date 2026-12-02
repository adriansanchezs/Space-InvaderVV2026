package unitarias.SpaceInvaders_Nivel1.Alien;
import main.Commons;
import org.junit.jupiter.api.*;
import space_invaders.sprites.Alien;

import static org.junit.jupiter.api.Assertions.*;
public class AlienActCajaNegraTest {


    private Alien alien;

    @BeforeEach
    void setUp() {
        alien = new Alien(100, 50);
    }

    @Test
    @DisplayName("CP-AL-AC-1: Movimiento válido hacia la derecha")
    void testActMoveRight() {
        alien.act(1);
        assertAll(
                () -> assertEquals(101, alien.getX(), "El alien debe incrementar su coordenada X en 1 al moverse a la derecha."),
                () -> assertEquals(50, alien.getY(), "La coordenada Y no debe alterarse con un desplazamiento puramente horizontal."));
    }

    @Test
    @DisplayName("CP-AL-AC-2: Movimiento válido hacia la izquierda")
    void testActMoveLeft() {
        alien.act(-1);
        assertAll(
                () ->assertEquals(99, alien.getX(), "El alien debe decrementar su coordenada X en 1 al moverse a la izquierda."),
                () ->assertEquals(50, alien.getY(), "La coordenada Y debe permanecer constante."));
    }

    @Test
    @DisplayName("CP-AL-AC-3: Valor límite en borde izquierdo (x=0) con movimiento a la izquierda")
    void testActBoundaryLeftEdge() {
        Alien leftAlien = new Alien(0, 50);
        leftAlien.act(-1);
        assertAll(
                () ->assertEquals(-1, leftAlien.getX(), "Verificar el cálculo de la posición tras sobrepasar o tocar el borde izquierdo."),
                () ->assertEquals(50, leftAlien.getY()));
    }

    @Test
    @DisplayName("CP-AL-AC-4: Valor límite en el borde derecho (BOARD_WIDTH - ALIEN_WIDTH) moviéndose a la derecha")
    void testActBoundaryRightEdge() {
        int rightBoundaryX = Commons.BOARD_WIDTH - Commons.ALIEN_WIDTH;
        Alien rightAlien = new Alien(rightBoundaryX, 50);

        rightAlien.act(1);

        assertAll(
                () ->assertEquals(rightBoundaryX + 1, rightAlien.getX(),
                "La coordenada X debe reflejar el avance hacia el límite derecho según la especificación."),
                () ->assertEquals(50, rightAlien.getY(),
                "La coordenada Y no debe alterarse al mover lateralmente en el borde."));
    }

    @Test
    @DisplayName("CP-AL-AC-5: Valor especial direction = 0")
    void testActDirectionZero() {
        alien.act(0);
        assertAll(
                () ->assertEquals(100, alien.getX(), "Con dirección 0, la coordenada X debe permanecer inalterada."),
                () ->assertEquals(50, alien.getY(), "Con dirección 0, la coordenada Y debe permanecer inalterada."));
    }


    @Test
    @DisplayName("CP-AL-AC-6: Clase de equivalencia con desplazamiento múltiple (direction = 2)")
    void testActMultipleStepDirection() {
        alien.act(2);

        assertAll(
                () ->assertEquals(102, alien.getX(),
                "Al pasar una dirección con módulo mayor a 1, el desplazamiento en X debe ser proporcional (+2)."),
                () ->assertEquals(50, alien.getY(),
                "La coordenada Y debe permanecer constante."));
    }
}
