import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FuncionesEvalTest {

    @org.junit.jupiter.api.BeforeEach
    void setUp() {
    }

    @org.junit.jupiter.api.AfterEach
    void tearDown() {
    }

    @org.junit.jupiter.api.Test
    void esPerfecto() {
        assertTrue(FuncionesEval.esPerfecto(6));
        assertFalse(FuncionesEval.esPerfecto(7));
        assertThrows(ArithmeticException.class, () -> FuncionesEval.esPerfecto(-1));
    }

    @Test
    void contarApariciones() {
        assertEquals(2, FuncionesEval.contarApariciones(new int[]{1, 2, 3, 1, 4}, 1));
        assertEquals(0, FuncionesEval.contarApariciones(new int[]{5, 6, 7}, 2));
        assertEquals(0, FuncionesEval.contarApariciones(new int[]{}, 5));
    }

    @org.junit.jupiter.api.Test
    void invertirArray() {
    }

    @Test
    void testEncontrarMayor() {
        int[] array1 = {1, 3, 2, 5, 4};
        assertEquals(5, FuncionesEval.encontrarMayor(array1));

        int[] array2 = {-1, -2, -3, -4};
        assertEquals(-1, FuncionesEval.encontrarMayor(array2));

        int[] array3 = {10};
        assertEquals(10, FuncionesEval.encontrarMayor(array3));

        int[] array4 = {};
        assertThrows(IllegalArgumentException.class, () -> FuncionesEval.encontrarMayor(array4));

        int[] array5 = null;
        assertThrows(IllegalArgumentException.class, () -> FuncionesEval.encontrarMayor(array5));
    }

    @Test
    void getTipoClima() {
        assertEquals("FRÍO", FuncionesEval.getTipoClima(0));
        assertEquals("NUBLADO", FuncionesEval.getTipoClima(15));
        assertEquals("CALUROSO",  FuncionesEval.getTipoClima(25));
        assertEquals("TROPICAL",  FuncionesEval.getTipoClima(35));

    }
}