package gemini;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.*;

import net.jqwik.api.*;

import java.util.stream.*;

public class MyUtilsTest {

    // Test Esercizio n.3
    @Property
    void pass(@ForAll String tString) {
        assertEquals(tString, MyUtils.reverse(MyUtils.reverse(tString)));
    }

    // Test Esercizio n.4
    @Test
    @DisplayName("Test to see if ArithmeticException gets thrown")
    void exceptionTesting() {
        ArithmeticException exception = assertThrows(ArithmeticException.class, () -> {
            MyUtils.divide(5, 0);
        });

        assertEquals("Cannot divide by zero", exception.getMessage());



    }

    @ParameterizedTest
    @MethodSource("provideCoupleofNumbers")
    void testWithMethodSource(int a, int b, double result) {

        double expectedResult = MyUtils.divide(a, b);

        assertEquals(result, expectedResult);
    }
    
    static Stream<Arguments> provideCoupleofNumbers(){
        return Stream.of(
            Arguments.of(5, 5, 1.00),
            Arguments.of(0, 1, 0.00),
            Arguments.of(-5, 10, -0.50)
        );
    }

}
