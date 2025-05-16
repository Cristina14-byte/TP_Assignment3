package businesslogic.validators;

import model.Order;

/**
 * Validates the quantity of an order
 */

public class QuantityValidator implements Validator<Order> {
    private static final double MIN_QUANTITY = 1;

    /**
     *
     * @param order the object whose quantity needs to be validated
     */
    public void validate(Order order) {
        if(order.getQuantity() < MIN_QUANTITY) {
            throw new IllegalArgumentException("There can not be a negative quantity");
        }
    }
}
