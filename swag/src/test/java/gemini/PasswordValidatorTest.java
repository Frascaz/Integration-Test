package gemini;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.*;
import java.util.stream.*;


public class PasswordValidatorTest {

    @ParameterizedTest
    @DisplayName("Set Di Password Non Valide")
    @ValueSource(strings = {"aaaaaaa", "aaaaaaaaaaaaaaaa", "admin", ""})
    void testInvalidPassword (String nonValid){
        assertFalse(PasswordValidator.isValid(nonValid));
    }
}
