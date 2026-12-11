package bakery.model;

import java.io.Serializable;

/**
 * Abstract parent of everything on the menu. Child classes decide their own
 * category and notice period (abstraction, inheritance, overriding).
 */
public abstract class Product implements Serializable {
    private static final long serialVersionUID = 1L;

    private final int id;
    private String name;
    private double price;
    private int dailyLimit;
    private boolean active = true;

    protected Product(int id, String name, double price, int dailyLimit) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.dailyLimit = dailyLimit;
    }

    /** Category shown on the menu. Every child class must supply its own. */
    public abstract String getCategory();

    /** Days of notice needed. Children may override this default. */
    public int getLeadTimeDays() {
        return 1;
    }

    /** One-line description. Children may extend it. */
    public String describe() {
        return name + " (" + getCategory() + ")";
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getDailyLimit() { return dailyLimit; }
    public boolean isActive() { return active; }

    public void setName(String name) { this.name = name; }
    public void setPrice(double price) { this.price = price; }
    public void setDailyLimit(int dailyLimit) { this.dailyLimit = dailyLimit; }
    public void setActive(boolean active) { this.active = active; }

    @Override
    public String toString() {
        return name;
    }
}
