package ToCruz.Estruturas.Exceptions;

/**
 * The {@code EmptyCollectionException} class represents an exception that is thrown
 * when an operation is attempted on an empty data structure, such as a heap, stack, or queue.
 */
public class EmptyCollectionException extends Throwable {
    /**
     * Constructs an {@code EmptyCollectionException} with a specified message.
     *
     * @param emptyHeap A string describing the exception context.
     */
    public EmptyCollectionException(String emptyHeap) {
    }
}
