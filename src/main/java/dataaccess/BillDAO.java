package dataaccess;

import connection.ConnectionFactory;
import model.Bill;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Data Access Object, handles Bill persistence
 */
public class BillDAO {
    private static final Logger LOGGER = Logger.getLogger(BillDAO.class.getName());

    /**
     * Inserts the bill to the database
     * @param bill that needs to be added to the database
     */
    public void insertBill(Bill bill) {
        String query = "INSERT INTO logs (order_id, quantity, price, issued_at) VALUES (?,?,?, ?)";
        try(Connection connection = ConnectionFactory.getConnection();
            PreparedStatement statement = connection.prepareStatement(query)){
            statement.setInt(1, bill.orderId());
            statement.setInt(2, bill.quantity());
            statement.setDouble(3, bill.price());
            statement.setTimestamp(4, Timestamp.valueOf(bill.issuedAt()));
            statement.executeUpdate();
        } catch (Exception e){
            LOGGER.log(Level.WARNING, "BillDAO:insertBill", e);
        }
    }

    /**
     * Returns all the bills from the database
     * @return all the bills from the database
     */
    public List<Bill> findAllBills() {
        List<Bill> bills = new ArrayList<Bill>();
        String query = "SELECT * FROM logs";
        try(Connection connection = ConnectionFactory.getConnection();
            PreparedStatement statement = connection.prepareStatement(query);
            ResultSet rs = statement.executeQuery()){
            while(rs.next()){
                Bill bill = new Bill(
                        rs.getInt("order_id"),
                        rs.getInt("quantity"),
                        rs.getDouble("price"),
                        rs.getTimestamp("issued_at").toLocalDateTime()
                );
                bills.add(bill);
            }

        } catch (Exception e){
            LOGGER.log(Level.WARNING, "BillDAO:findAllBills", e);
        }
        return bills;
    }
}
