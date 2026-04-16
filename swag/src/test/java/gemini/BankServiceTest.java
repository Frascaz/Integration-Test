package gemini;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.*;
import java.util.stream.*;

public class BankServiceTest {
    
    
    @Test
    @DisplayName("Exception Testing Amount Not Positive")
    void amountNotPositive(){
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
             () -> {BankService.withdraw(-20);});
        assertEquals("Amount must be positive", exception.getMessage());
    }

    @Test
    @DisplayName("Exception Testing Insufficient funds")
    void insufficientFunds(){
        BankService.balance = 20;
        IllegalStateException exception = assertThrows(IllegalStateException.class, 
            () -> {BankService.withdraw(50);});
        assertEquals("Insufficient funds", exception.getMessage());
    }
}
