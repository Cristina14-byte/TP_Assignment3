package businesslogic.validators;

import model.Product;

/**
 * Validates the price of a product
 */

public class PriceValidator implements Validator<Product> {
    private static final double MIN_PRICE = 10.0;
    private static final double MAX_PRICE = 9999.9;

    /**
     *
     * @param product the object whose price needs to be validated
     */

    public void validate(Product product) {
        if(product.getPrice() < MIN_PRICE || product.getPrice() > MAX_PRICE){
            throw new IllegalArgumentException("Price isn't between the correct price range");
        }
    }
}
