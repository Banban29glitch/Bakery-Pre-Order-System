package bakery.model;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/** A pre-order placed by a customer for a future pickup date. */
public class Order implements Payable, Serializable {
    private static final long serialVersionUID = 1L;
    public static final double GST_RATE = 0.05;
    public static final double ADVANCE_RATE = 0.50;

    private final int id;
    private final Customer customer;
    private final List<OrderItem> items = new ArrayList<>();
    private final LocalDate orderDate;
    private final LocalDate pickupDate;
    private final String note;
    private OrderStatus status = OrderStatus.PLACED;
    private double advancePaid;

    public Order(int id, Customer customer, LocalDate orderDate, LocalDate pickupDate, String note) {
        this.id = id;
        this.customer = customer;
        this.orderDate = orderDate;
        this.pickupDate = pickupDate;
        this.note = note == null ? "" : note;
    }

    public void addItem(OrderItem item) { items.add(item); }

    public int getId() { return id; }
    public Customer getCustomer() { return customer; }
    public List<OrderItem> getItems() { return items; }
    public LocalDate getOrderDate() { return orderDate; }
    public LocalDate getPickupDate() { return pickupDate; }
    public String getNote() { return note; }
    public OrderStatus getStatus() { return status; }
    public void setStatus(OrderStatus status) { this.status = status; }
    public double getAdvancePaid() { return advancePaid; }
    public void setAdvancePaid(double advancePaid) { this.advancePaid = advancePaid; }

    @Override
    public double getSubtotal() {
        double t = 0;
        for (OrderItem i : items) {
            t += i.getLineTotal();
        }
        return t;
    }

    public double getGst() { return getSubtotal() * GST_RATE; }

    @Override
    public double getTotal() { return getSubtotal() + getGst(); }

    @Override
    public double getBalanceDue() {
        return status == OrderStatus.CANCELLED ? 0 : getTotal() - advancePaid;
    }

    /** Short text such as "2 x Butter Croissant, 1 x Black Forest Cake 1kg". */
    public String itemsText() {
        StringBuilder sb = new StringBuilder();
        for (OrderItem i : items) {
            if (sb.length() > 0) sb.append(", ");
            sb.append(i.getQuantity()).append(" x ").append(i.getProductName());
        }
        return sb.toString();
    }

    /** Printable bill. */
    public String toBill() {
        String line = "--------------------------------------------------------\n";
        StringBuilder sb = new StringBuilder();
        sb.append(line).append("                 SWEET CRUMBS BAKERY\n").append(line);
        sb.append(String.format("Order #%d      Status: %s%n", id, status));
        sb.append(String.format("Customer : %s (%s)%n", customer.getName(), customer.getPhone()));
        sb.append(String.format("Ordered  : %s   Pickup: %s%n", orderDate, pickupDate));
        if (!note.isEmpty()) sb.append("Note     : ").append(note).append('\n');
        sb.append(line);
        sb.append(String.format("%-26s %4s %9s %10s%n", "Item", "Qty", "Rate", "Amount"));
        for (OrderItem i : items) {
            sb.append(String.format("%-26s %4d %9.2f %10.2f%n",
                    i.getProductName(), i.getQuantity(), i.getUnitPrice(), i.getLineTotal()));
        }
        sb.append(line);
        sb.append(String.format("%-41s %10.2f%n", "Subtotal", getSubtotal()));
        sb.append(String.format("%-41s %10.2f%n", "GST @5%", getGst()));
        sb.append(String.format("%-41s %10.2f%n", "TOTAL", getTotal()));
        sb.append(String.format("%-41s %10.2f%n", "Advance paid", advancePaid));
        sb.append(String.format("%-41s %10.2f%n", "Balance due at pickup", getBalanceDue()));
        sb.append(line);
        return sb.toString();
    }
}
