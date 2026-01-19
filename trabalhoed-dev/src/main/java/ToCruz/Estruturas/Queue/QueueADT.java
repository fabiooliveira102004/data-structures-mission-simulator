package ToCruz.Estruturas.Queue;

/**
 * QueueADT interface defines the standard operations for a queue.
 *
 * @param <T> The type of elements stored in the queue.
 */
public interface QueueADT<T> {

    /**
     * Adds an element to the rear of the queue.
     *
     * @param element The element to be added to the queue.
     */
    public void enqueue(T element);

    /**
     * Removes and returns the front element of the queue.
     *
     * @return The element removed from the front of the queue.
     */
    public T dequeue();

    /**
     * Returns the front element of the queue without removing it.
     *
     * @return The front element of the queue.
     */
    public T first();

    /**
     * Checks if the queue is empty.
     *
     * @return True if the queue is empty, false otherwise.
     */
    public Boolean isEmpty();

    /**
     * Returns the number of elements in the queue.
     *
     * @return The size of the queue.
     */
    public int size();

    /**
     * Returns a string representation of the queue.
     *
     * @return A string representing the queue.
     */
    public String toString();
}
