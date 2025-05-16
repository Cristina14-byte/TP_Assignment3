package businesslogic;

import businesslogic.validators.PriceValidator;
import businesslogic.validators.StockValidator;
import businesslogic.validators.Validator;
import dataaccess.ProductDAO;
import model.Product;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

/**
 * Manages products, also validates them before inserting or updating
 */
public class ProductBLL {
    private List<Validator<Product>> validators;
    private ProductDAO ProductDAO;

    public ProductBLL() {
        validators = new ArrayList<Validator<Product>>();
        validators.add(new PriceValidator());
        validators.add(new StockValidator());

        ProductDAO = new ProductDAO();
    }

    /**
     *
     * @param id finds a product by id
     */
    public Product findProductById(int id) {
        Product product = ProductDAO.findById(id);
        if(product == null) {
            throw new NoSuchElementException("Product not found");
        }
        return product;
    }

    /**
     *
     * @param product that needs to be inserted
     */
    public void insertProduct(Product product) {
        validators.forEach(validator -> validator.validate(product));
        ProductDAO.insert(product);
    }

    /**
     *
     * @return list of the products from the database
     */
    public List<Product> findAllProducts() {
        return ProductDAO.findAll();
    }

    /**
     *
     * @param product updates the product after validating the new input data
     */
    public void updateProduct(Product product) {
        validators.forEach(validator -> validator.validate(product));

        ProductDAO.update(product);
    }

    /**
     *
     * @param id deletes the product by ID
     */
    public void deleteProduct(int id) {
        ProductDAO.delete(id);
    }
}
