package ToCruz.Estruturas.Exceptions;

/**
 * The {@code ElementNotFound} class represents an exception that is thrown
 * when a specified element cannot be found within a data structure or context.
 */
public class ElementNotFound extends Exception {

    /**
     * Constructs an {@code ElementNotFound} exception with a specified message.
     * The message is printed to the console.
     *
     * @param msg The message describing the exception.
     */
    public ElementNotFound(String msg){
        System.out.println(msg);
    }
}
