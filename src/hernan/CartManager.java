package hernan;

import java.util.ArrayList;
import java.util.List;

/**
 * Simple in-memory cart manager para sa user.
 * Gamiton sa landing ug Cart forms.
 */
public class CartManager {

    private static final List<String> items = new ArrayList<>();
    private static final List<CartItem> detailed = new ArrayList<>();

    public static void addItem(String description) {
        items.add(description);
    }

    public static List<String> getItems() {
        return new ArrayList<>(items);
    }

    public static int size() {
        return detailed.size() > 0 ? detailed.size() : items.size();
    }

    public static void clear() {
        items.clear();
        detailed.clear();
    }

    public static void addItemDetailed(int productId, String name, int quantity, double price, String imagePath, int availableStock) {
        detailed.add(new CartItem(productId, name, quantity, price, imagePath, availableStock));
    }

    public static List<CartItem> getDetailedItems() {
        return new ArrayList<>(detailed);
    }
}

