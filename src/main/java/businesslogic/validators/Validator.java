package businesslogic.validators;

/**
 * Generic interface to validate different objects
 * @param <T> the type of object to validate
 */

public interface Validator<T> {
    /**
     *
     * @param t the object to validate
     */
    public void validate(T t);
}
