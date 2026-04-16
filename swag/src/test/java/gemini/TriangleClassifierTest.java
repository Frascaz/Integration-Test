package gemini;

import static org.junit.jupiter.api.Assertions.*;

import java.util.stream.Stream;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.*;

public class TriangleClassifierTest {

    TriangleClassifier testing = new TriangleClassifier();

    @ParameterizedTest
    @MethodSource("provideSides")
    void triangleProvider(int a, int b, int c, String result) {
        String expectedResult = testing.classify(a, b, c);

        assertEquals(result, expectedResult);

    }

    static Stream<Arguments> provideSides() {
        return Stream.of(
                Arguments.of(5, 5, 5, "EQUILATERO"),
                Arguments.of(4, 4, 6, "ISOSCELE"),
                Arguments.of(3, 4, 5, "SCALENO"));
    }

    @Test
    @DisplayName("Test to see if the Exceptions gets Thrown")
    void exceptionTesting() {
        IllegalArgumentException exception1 = assertThrows(IllegalArgumentException.class, () -> {
          testing.classify(-2,2,2);
        });

        IllegalArgumentException exception2 = assertThrows(IllegalArgumentException.class, () -> {
            testing.classify(10, 2, 2);
        });

        assertEquals("Sides must be positive", exception1.getMessage());
        assertEquals("Invalid triangle sides", exception2.getMessage());

    }
}
