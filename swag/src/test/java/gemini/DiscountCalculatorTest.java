package gemini;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.*;
import java.util.stream.*;

public class DiscountCalculatorTest {

    @Test
    @DisplayName("Test Caso Standard")
    void simpleCase(){
        double priceWithNoDiscount = 100.00;
        assertEquals(priceWithNoDiscount,DiscountCalculator.applyDiscount(100.00,25));
    }

    @ParameterizedTest
    @DisplayName("Test Confini Età")
    @CsvSource(useHeadersInDisplayName = true, textBlock = """
        price,      age,        RESULT
        100.00,      17,        80.00
        100.00,      18,        100.00
        100.00,      65,        100.00
        100.00,      66,        80.00
                """)
    void testWithCsvBoundaries(double price, int age, double expected){
        assertEquals(expected, DiscountCalculator.applyDiscount(price, age));
    }
    
    
}