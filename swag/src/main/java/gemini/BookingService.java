package gemini;

public class BookingService {
    public boolean isValidBookingCode(String code) {
        if (code == null) return false;
        if (code.length() != 6) return false;
        if (code.toUpperCase().contains("TEST")) return false;
        return code.matches("^[a-zA-Z0-9]*$");
    }
}