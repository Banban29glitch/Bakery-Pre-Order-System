package bakery.model;

/** Anything that carries money: implemented by Order. */
public interface Payable {
    double getSubtotal();

    double getTotal();

    double getBalanceDue();
}
