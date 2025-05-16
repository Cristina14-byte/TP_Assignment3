package businesslogic;

import dataaccess.BillDAO;
import model.Bill;

import java.util.List;

/**
 * Manages bills
 */

public class BillBLL {
    private static BillDAO billDAO;

    public BillBLL() {
        billDAO = new BillDAO();
    }

    /**
     *
     * @return all bills from the database
     */
    public List<Bill> findAllBills(){
        return billDAO.findAllBills();
    }

    /**
     *
     * @param bill that needs to be inserted in the database
     */
    public void insertBill(Bill bill) {
        billDAO.insertBill(bill);
    }
}
