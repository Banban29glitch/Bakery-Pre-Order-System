package bakery.model;

/** A single pastry, baked fresh the day before. */
public class Pastry extends Product {
    private static final long serialVersionUID = 1L;

    public Pastry(int id, String name, double price, int dailyLimit) {
        super(id, name, price, dailyLimit);
    }

    public Pastry(int id, String name, double price) {
        this(id, name, price, 40);
    }

    @Override
    public String getCategory() { return "Pastry"; }
}
