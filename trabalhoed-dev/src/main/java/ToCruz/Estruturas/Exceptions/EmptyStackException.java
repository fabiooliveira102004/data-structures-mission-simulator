package ToCruz.Estruturas.Exceptions;
/**
 * The {@code EmptyStackException} class represents a runtime exception that is thrown
 * when an operation is attempted on an empty stack.
 */
public class EmptyStackException extends RuntimeException {
    /**
     * Constructs an {@code EmptyStackException} with a specified message.
     *
     * @param message A string describing the exception context.
     */
    public EmptyStackException(String message) {
        super(message);
    }
}
