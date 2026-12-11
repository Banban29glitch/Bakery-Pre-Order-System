package bakery.model;

/** A whole cake. Needs two days of notice and can carry a message. */
public class Cake extends Product {
    private static final long serialVersionUID = 1L;
    public static final int DEFAULT_LIMIT = 5;

    public Cake(int id, String name, double price, int dailyLimit) {
        super(id, name, price, dailyLimit);
    }

    /** Constructor overloading: uses the default daily limit. */
    public Cake(int id, String name, double price) {
        this(id, name, price, DEFAULT_LIMIT);
    }

    @Override
    public String getCategory() { return "Cake"; }

    @Override
    public int getLeadTimeDays() { return 2; }

    @Override
    public String describe() {
        return super.describe() + " - message on cake available";
    }
}
