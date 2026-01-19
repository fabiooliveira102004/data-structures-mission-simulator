package ToCruz.Estruturas.Exceptions;
/**
 * The {@code FrontNullException} class represents a runtime exception that is thrown
 * when an attempt is made to access the front element of a queue or data structure
 * that does not contain any elements.
 */
public class FrontNullException extends RuntimeException{
    /**
     * Constructs a {@code FrontNullException} with a specified message.
     *
     * @param message A string describing the exception context.
     */
    public FrontNullException(String message) {
        super(message);
    }
}
