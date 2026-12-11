package bakery.model;

/** Cookies, cupcakes and other items sold as a box. */
public class BoxedItem extends Product {
    private static final long serialVersionUID = 1L;

    public BoxedItem(int id, String name, double price, int dailyLimit) {
        super(id, name, price, dailyLimit);
    }

    public BoxedItem(int id, String name, double price) {
        this(id, name, price, 20);
    }

    @Override
    public String getCategory() { return "Box"; }

    @Override
    public String describe() {
        return super.describe() + " - sold by the box";
    }
}
