package ToCruz.Estruturas.Exceptions;

/**
 * The {@code EmptyQueueException} class represents a runtime exception that is thrown
 * when an operation is attempted on an empty queue.
 */
public class EmptyQueueException extends RuntimeException {
    /**
     * Constructs an {@code EmptyQueueException} with a specified message.
     *
     * @param message A string describing the exception context.
     */
    public EmptyQueueException(String message) {
        super(message);
    }
}



