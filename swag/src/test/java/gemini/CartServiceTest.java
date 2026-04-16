package gemini;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import java.util.stream.Stream;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class CartServiceTest {

    CartService test = new CartService();

    static Stream<Arguments> provideCart() {
        return Stream.of(
                // 1. Carrello vuoto -> Risultato: 0.0
                Arguments.of(List.of(), 0.0),

                // 2. Sotto la soglia (3 item) -> 3.0 + 3.0 + 3.0 = 9.0 (No sconto)
                Arguments.of(List.of(
                        new CartService.Item("Mela", 3.0),
                        new CartService.Item("Pera", 3.0),
                        new CartService.Item("Caffè", 3.0)), 9.0),

                // 3. Confine (Esattamente 5 item) -> 5 * 3.0 = 15.0 (No sconto, soglia > 5)
                Arguments.of(List.of(
                        new CartService.Item("Mela", 3.0),
                        new CartService.Item("Pera", 3.0),
                        new CartService.Item("Caffè", 3.0),
                        new CartService.Item("Banana", 3.0),
                        new CartService.Item("Sigarette", 3.0)), 15.0),

                // 4. Sopra la soglia (6 item) -> (6 * 3.0) - 10.0 = 8.0 (Sconto applicato)
                Arguments.of(List.of(
                        new CartService.Item("Mela", 3.0),
                        new CartService.Item("Pera", 3.0),
                        new CartService.Item("Caffè", 3.0),
                        new CartService.Item("Banana", 3.0),
                        new CartService.Item("Sigarette", 3.0),
                        new CartService.Item("Panini", 3.0)), 8.0),

                // 5. Totale negativo -> (6 * 1.0) - 10.0 = -4.0 -> Deve restituire 0.0
                Arguments.of(List.of(
                        new CartService.Item("Mela", 1.0),
                        new CartService.Item("Pera", 1.0),
                        new CartService.Item("Caffè", 1.0),
                        new CartService.Item("Banana", 1.0),
                        new CartService.Item("Sigarette", 1.0),
                        new CartService.Item("Panini", 1.0)), 0.0));
    }

    @ParameterizedTest
    @MethodSource("provideCart")
    void testWithMethodSource(List<CartService.Item> items, double expectedTotal) {
        assertEquals(expectedTotal, test.calculateTotal(items), 0.001);
    }

 
}
