package businesslogic.validators;

import model.Client;

/**
 * Validates the age of a Client
 * The age needs to be between 18 and 100
 */

public class AgeValidator implements Validator<Client> {
    private static final int MIN_AGE = 18;
    private static final int MAX_AGE = 100;

    /**
     *
     * @param client the object whose age needs to be validated
     */

    public void validate(Client client) {
        if(client.getAge() < MIN_AGE || client.getAge() > MAX_AGE){
            throw new IllegalArgumentException("Please enter a valid age.");
        }
    }
}
