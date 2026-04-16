package gemini;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class TaxCalculatorTest {

    TaxCalculator test = new TaxCalculator();

    @ParameterizedTest
    @DisplayName("Test attraverso CSVsource")
    @CsvSource(useHeadersInDisplayName = true, textBlock = """
            INCOME,         RETURNED
            19999,          1999.9
            20000,          2000
            20001,          4000.2
            49999,          9999.8
            50000,          10000
            50001,          15000.3
            """)
    void testWithBoundaries(double income, double expected) {
        assertEquals(expected, test.calculateTax(income), 0.001);
    }

    @Test
    @DisplayName("Exception testing")
    void exceptionTesting(){
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () ->
    { test.calculateTax(-5);});

    assertEquals("Income cannot be negative", exception.getMessage());
    }
}
