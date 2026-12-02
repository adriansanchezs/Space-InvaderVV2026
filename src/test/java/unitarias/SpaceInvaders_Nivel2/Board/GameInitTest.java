package unitarias.SpaceInvaders_Nivel2.Board;

import main.*;
import org.junit.jupiter.api.*;
import space_invaders.sprites.*;
import java.lang.reflect.*;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class GameInitTest {

    private Board board;

    @BeforeEach
    void setup() {
        board = new Board();
    }

    @Test //CP-CB-B-GI-1
    void testGameInitCreaMatrizAliensCompleta() {
        assertAll(
                () -> assertNotNull(board.getAliens(), "La lista de aliens debe estar instanciada"),
                () -> assertEquals(24, board.getAliens().size(), "Debe haber iterado 24 veces en los bucles anidados"),
                () -> assertNotNull(board.getPlayer(), "El objeto Player debe haberse creado tras los bucles"),
                () -> assertNotNull(board.getShot(), "El objeto Shot debe haberse creado tras los bucles") );
    }
}
