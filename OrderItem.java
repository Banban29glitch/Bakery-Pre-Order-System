package bakery.model;

import java.io.Serializable;

/** One line of an order. The price is copied so later menu changes do not alter old orders. */
public class OrderItem implements Serializable {
    private static final long serialVersionUID = 1L;

    private final int productId;
    private final String productName;
    private final double unitPrice;
    private final int quantity;

    public OrderItem(Product p, int quantity) {
        this.productId = p.getId();
        this.productName = p.getName();
        this.unitPrice = p.getPrice();
        this.quantity = quantity;
    }

    public int getProductId() { return productId; }
    public String getProductName() { return productName; }
    public double getUnitPrice() { return unitPrice; }
    public int getQuantity() { return quantity; }
    public double getLineTotal() { return unitPrice * quantity; }
}
