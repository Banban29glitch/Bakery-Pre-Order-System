package bakery.model;

/** Checked exception for every broken business rule (bad quantity, past date, and so on). */
public class BakeryException extends Exception {
    private static final long serialVersionUID = 1L;

    public BakeryException(String message) {
        super(message);
    }
}
