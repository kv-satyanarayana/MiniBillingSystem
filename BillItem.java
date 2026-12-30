// We already have:
// - Customer.java – stores customer details.
// - Product.java – stores product details.
// But when a customer purchases a product, we also need to know how many quantities they purchased.

// For example:
// Product	Price	Quantity
// Laptop	₹45,000	1
// Mouse	₹500	2
// Keyboard	₹1,000	3
// We need a class to connect a product with its purchased quantity.



public class BillItem {

    private Product product;
    private int quantity;

    // Product and quantity ni initialize chestham.
    public BillItem(Product product, int quantity) {

        this.product = product;
        this.quantity = quantity;
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    // Quantity update cheyyadaniki.
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    // Product price * quantity = subtotal.
    public double getSubtotal() {
        return product.getPrice() * quantity;
    }
}
