package ToCruz.Estruturas.Exceptions;
/**
 * The {@code NonComparableElementException} class represents a runtime exception that is thrown
 * when an element that does not implement the {@code Comparable} interface is attempted to be compared
 * in a context that requires comparison, such as sorting or searching.
 */
public class NonComparableElementException extends RuntimeException {
  /**
   * Constructs a {@code NonComparableElementException} with a specified message.
   *
   * @param message A string describing the exception context.
   */
  public NonComparableElementException(String message) {
    super(message);
  }
}
