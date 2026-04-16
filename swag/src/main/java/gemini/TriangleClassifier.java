package gemini;

public class TriangleClassifier {
    public String classify(int a, int b, int c) {
        if (a <= 0 || b <= 0 || c <= 0) throw new IllegalArgumentException("Sides must be positive");
        
        // Teorema della disuguaglianza triangolare
        if (a >= (b + c) || b >= (a + c) || c >= (a + b)) {
            throw new IllegalArgumentException("Invalid triangle sides");
        }

        if (a == b && b == c) return "EQUILATERO";
        if (a == b || b == c || a == c) return "ISOSCELE";
        return "SCALENO";
    }
}