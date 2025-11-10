import java.util.UUID;

public class CartItem {

    private final String productId;
    private final String name;
    private final double unitPrice;
    private int quantity;

    public CartItem(String name, double unitPrice, int quantity) {
        if (unitPrice <= 0) {
            System.out.println("Invalid price entered. Default price set to 1.");
            this.unitPrice = 1;
        } else {
            this.unitPrice = unitPrice;
        }
        this.productId = UUID.randomUUID().toString();
        this.name = name;
        this.quantity = quantity;
    }

    public String getProductId() {
        return productId;
    }

    public String getName() {
        return name;
    }

    public double getUnitPrice() {

        return unitPrice;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        if (quantity < 1) {
            System.out.println("Quantity cannot be less than 1.");
        } else {
            this.quantity = quantity;
        }
    }

    public void incrementQuantity() {
        quantity++;
    }

    public void decrementQuantity() {
        if (this.quantity > 1) {
            this.quantity--;
        } else {
            System.out.println("Quantity cannot be less than 1.");
        }
    }

    public double getTotalPrice(){
        return unitPrice * quantity;
    }

    @Override
    public String toString() {
        return name + " | Price: " + unitPrice + " | Qty: " + quantity + " | Total: " + getTotalPrice();
    }

}
