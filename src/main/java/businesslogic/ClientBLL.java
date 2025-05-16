package businesslogic;

import businesslogic.validators.AgeValidator;
import businesslogic.validators.Validator;
import dataaccess.ClientDAO;
import model.Client;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

/**
 * Manages clients, also validates them before inserting or updating
 */
public class ClientBLL {
    private List<Validator<Client>> validators;
    private ClientDAO clientDAO;

    public ClientBLL() {
        validators = new ArrayList<Validator<Client>>();
        validators.add(new AgeValidator());

        clientDAO = new ClientDAO();
    }

    /**
     *
     * @param client that needs to be inserted
     */
    public void insertClient(Client client) {
        validators.forEach(validator -> validator.validate(client));
        clientDAO.insert(client);
    }

    /**
     *
     * @return list of the clients from the database
     */
    public List<Client> findAllClients() {
        return clientDAO.findAll();
    }

    /**
     *
     * @param client updates the client after validating the new input data
     */
    public void updateClient(Client client) {
        validators.forEach(validator -> validator.validate(client));
        clientDAO.update(client);
    }

    /**
     *
     * @param id deletes the client by ID
     */
    public void deleteClient(int id) {
        clientDAO.delete(id);
    }
}