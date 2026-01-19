package ToCruz.Estruturas.Queue;

import ToCruz.Estruturas.Exceptions.EmptyQueueException;
import ToCruz.Estruturas.Exceptions.FrontNullException;

/**
 * LinkedQueue class implements a queue using linked nodes.
 *
 * @param <T> The type of elements stored in the queue.
 */
public class LinkedQueue<T> implements QueueADT<T> {

    /**
     * Number of elements in the queue.
     */
    private int count;

    /**
     * Reference to the front (first) node of the queue.
     */
    private Node<T> front;

    /**
     * Reference to the rear (last) node of the queue.
     */
    private Node<T> rear;

    /**
     * Constructs an empty queue.
     */
    public LinkedQueue() {
        count = 0;
        front = rear = null;
    }

    /**
     * Adds an element to the rear of the queue.
     *
     * @param element The element to be added to the queue.
     */
    @Override
    public void enqueue(T element) {
        Node<T> newNode = new Node<T>(element);

        if (rear == null) {
            front = rear = newNode;
        } else {
            rear.setFront(newNode);
            rear = newNode;
        }

        count++;
    }

    /**
     * Removes and returns the front element of the queue.
     *
     * @return The element removed from the front of the queue.
     * @throws EmptyQueueException If the queue is empty.
     * @throws FrontNullException  If the front element is null.
     */
    @Override
    public T dequeue() {
        if (isEmpty()) {
            throw new EmptyQueueException("Fila Vazia");
        } else if (front.getElement() == null) {
            throw new FrontNullException("O primeiro elemento da fila é nulo.");
        }

        T result = front.getElement();
        front = front.getFront();

        count--;

        if (isEmpty()) {
            rear = null;
        }

        return result;
    }

    /**
     * Returns the front element of the queue without removing it.
     *
     * @return The front element of the queue.
     * @throws EmptyQueueException If the queue is empty.
     * @throws FrontNullException  If the front element is null.
     */
    @Override
    public T first() {
        if (isEmpty()) {
            throw new EmptyQueueException("Fila Vazia");
        } else if (front.getElement() == null) {
            throw new FrontNullException("O primeiro elemento da fila é nulo.");
        }

        return front.getElement();
    }

    /**
     * Checks if the queue is empty.
     *
     * @return True if the queue is empty, false otherwise.
     */
    @Override
    public Boolean isEmpty() {
        return count == 0;
    }

    /**
     * Returns the number of elements in the queue.
     *
     * @return The size of the queue.
     */
    @Override
    public int size() {
        return count;
    }

    /**
     * Returns a string representation of the queue.
     *
     * @return A string representing the queue.
     */
    @Override
    public String toString() {
        return "Queue.LinkedQueue[" + front + ']';
    }
}
