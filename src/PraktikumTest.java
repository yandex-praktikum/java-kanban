import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class PraktikumTest {

    @Test
    void simpleTest() {
        int expected = 4;
        int actual = 2 + 2;
        assertEquals(expected, actual, "Проверка сложения 2+2");
    }
}