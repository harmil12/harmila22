package hernan;

public class CartItem {
    public final int productId;
    public final String name;
    public final int quantity;
    public final double price;
    public final String imagePath;
    public final int availableStock;

    public CartItem(int productId, String name, int quantity, double price, String imagePath, int availableStock) {
        this.productId = productId;
        this.name = name;
        this.quantity = quantity;
        this.price = price;
        this.imagePath = imagePath;
        this.availableStock = availableStock;
    }

    public double total() { return quantity * price; }
}
