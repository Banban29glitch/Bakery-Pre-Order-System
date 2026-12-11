package bakery.model;

/** Bread, croissants and buns. */
public class Bread extends Product {
    private static final long serialVersionUID = 1L;

    public Bread(int id, String name, double price, int dailyLimit) {
        super(id, name, price, dailyLimit);
    }

    public Bread(int id, String name, double price) {
        this(id, name, price, 40);
    }

    @Override
    public String getCategory() { return "Bread"; }
}
