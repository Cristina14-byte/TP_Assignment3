package businesslogic.validators;

import model.Product;

/**
 * Validates the stock of a products
 */
public class StockValidator implements Validator<Product>{
    private static final double MIN_STOCK = 0;

    /**
     *
     * @param product the object whose stock needs to be validated
     */
    public void validate(Product product) {
        if(product.getStock() < MIN_STOCK) {
            throw new IllegalArgumentException("There can not be a negative stock");
        }
    }
}
