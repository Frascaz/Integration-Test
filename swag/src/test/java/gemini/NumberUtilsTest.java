package gemini;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvSource;
import java.util.stream.*;

public class NumberUtilsTest {

    public static Stream<Arguments> nkProvider() {
        return Stream.of(
                Arguments.of(10, 5, true),
                Arguments.of(10, -5, true),
                Arguments.of(-10, 5, true),
                Arguments.of(10, 4, false),
                Arguments.of(0, 10, true));
    }

    @ParameterizedTest
    @DisplayName("Test del metodo isMultipleOf")
    @MethodSource("nkProvider")
    void isMultipleOf(int n, int k, boolean result) {
        boolean expectedResult = n % k == 0;
        assertEquals(expectedResult, NumberUtils.isMultipleOf(n, k));
    }

    @Test
    @DisplayName("Test per vedere se l'eccezione viene lanciata")
    void swagMafia(){
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            NumberUtils.isMultipleOf(15, 0);
        });

        assertEquals("k must be non-zero", exception.getMessage());

    }
}
