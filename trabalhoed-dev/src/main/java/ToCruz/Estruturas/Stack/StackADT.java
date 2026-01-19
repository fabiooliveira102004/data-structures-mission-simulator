package ToCruz.Estruturas.Stack;

/**
 * StackADT interface defines the standard operations for a stack.
 *
 * @param <T> The type of elements stored in the stack.
 */
public interface StackADT<T> {

    /**
     * Adds an element to the top of the stack.
     *
     * @param element The element to be added to the stack.
     */
    public void push(T element);

    /**
     * Removes and returns the top element of the stack.
     *
     * @return The element removed from the top of the stack.
     */
    public T pop();

    /**
     * Returns the top element of the stack without removing it.
     *
     * @return The top element of the stack.
     */
    public T peek();

    /**
     * Checks if the stack is empty.
     *
     * @return True if the stack is empty, false otherwise.
     */
    public boolean isEmpty();

    /**
     * Returns the number of elements in the stack.
     *
     * @return The size of the stack.
     */
    public int size();

    /**
     * Returns a string representation of the stack.
     *
     * @return A string representing the stack.
     */
    @Override
    public String toString();
}
