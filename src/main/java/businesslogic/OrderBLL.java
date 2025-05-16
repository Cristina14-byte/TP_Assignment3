package businesslogic;

import businesslogic.validators.QuantityValidator;
import businesslogic.validators.Validator;
import dataaccess.OrderDAO;
import model.Order;

import java.util.ArrayList;
import java.util.List;

/**
 * Manages orders, also validates them before inserting or updating
 */
public class OrderBLL {
    private List<Validator<Order>> validators;
    private OrderDAO orderDAO;

    public OrderBLL() {
        validators = new ArrayList<Validator<Order>>();
        validators.add(new QuantityValidator());

        orderDAO = new OrderDAO();
    }

    /**
     *
     * @param order that needs to be inserted
     */
    public void insertOrder(Order order) {
        validators.forEach(validator -> validator.validate(order));
        orderDAO.insert(order);
    }

    /**
     *
     * @return list of the orders from the database
     */
    public List<Order> findAllOrders() {
        return orderDAO.findAll();
    }

    /**
     *
     * @param order updates the order after validating the new input data
     */
    public void updateOrder(Order order) {
        validators.forEach(validator -> validator.validate(order));
        orderDAO.update(order);
    }

    /**
     *
     * @param id deletes the order by ID
     */
    public void deleteOrder(int id) {
        orderDAO.delete(id);
    }
}
