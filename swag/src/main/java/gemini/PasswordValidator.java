package gemini;

public class PasswordValidator {
    public static boolean isValid(String password) {
        if (password == null) return false;
        if (password.length() < 8 || password.length() > 15) return false;
        if (password.contains("admin")) return false;
        if (password.contains(" ")) return false;
        return true;
    }
}