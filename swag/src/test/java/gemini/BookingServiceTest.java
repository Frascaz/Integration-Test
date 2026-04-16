package gemini;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.*;
import java.util.stream.*;

public class BookingServiceTest {

    BookingService test = new BookingService();
    
    @ParameterizedTest
    @DisplayName("Set di codici non validi")
    @ValueSource(strings = {"null","aaTEST","aaaaa","aaaaaaa","","!?4§#$"})
    void codesNotValid(String notValid){
        assertFalse(test.isValidBookingCode(notValid));
    }

    @ParameterizedTest
    @DisplayName("Set di codici validi")
    @ValueSource(strings = {"ciao12", "Amogus", "Yooooo"})
    void codesValid(String valid){
        assertTrue(test.isValidBookingCode(valid));
    }
}
