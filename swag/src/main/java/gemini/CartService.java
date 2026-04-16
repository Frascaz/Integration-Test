package gemini;

import java.util.List;

public class CartService {

    // Classe interna per rappresentare l'oggetto nel carrello
    public static class Item {
        String name;
        double price;

        public Item(String name, double price) {
            this.name = name;
            this.price = price;
        }
    }

    public double calculateTotal(List<Item> items) {
        if (items == null)
            return 0;

        double total = 0;
        for (Item item : items) {
            total += item.price;
        }

        // Regola: Sconto "Quantità" (più di 5 pezzi)
        if (items.size() > 5) {
            total -= 10.0;
        }

        return Math.max(0, total);
    }
}