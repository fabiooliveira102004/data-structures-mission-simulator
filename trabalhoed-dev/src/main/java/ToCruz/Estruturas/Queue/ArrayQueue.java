package ToCruz.Estruturas.Queue;

/**
 * ArrayQueue class implements a queue using a circular array.
 *
 * @param <T> The type of elements stored in the queue.
 */
public class ArrayQueue<T> implements QueueADT<T> {

    /**
     * Default initial capacity of the queue.
     */
    private static final int DEFAULT_CAPACITY = 1;

    /**
     * Index of the front element in the queue.
     */
    private int front;

    /**
     * Index where the next element will be added.
     */
    private int rear;

    /**
     * Number of elements in the queue.
     */
    private int count;

    /**
     * Array to store the elements of the queue.
     */
    private T[] queue;

    /**
     * Constructs an empty queue with the default capacity.
     */
    public ArrayQueue() {
        queue = (T[]) new Object[DEFAULT_CAPACITY];
        front = rear = 0;
    }

    /**
     * Adds an element to the rear of the queue.
     *
     * @param element The element to be added to the queue.
     */
    @Override
    public void enqueue(T element) {
        if (rear == queue.length - 1) {
            expandCapacity();
        }

        queue[rear] = element;
        rear = (rear + 1) % queue.length;
        System.out.println("Rear: " + rear);
        count++;
    }

    /**
     * Removes and returns the front element of the queue.
     *
     * @return The element removed from the front of the queue.
     */
    @Override
    public T dequeue() {
        T element = queue[front];
        queue[front] = null;
        front = (front + 1) % queue.length;
        count--;

        return element;
    }

    /**
     * Returns the front element of the queue without removing it.
     *
     * @return The front element of the queue.
     */
    @Override
    public T first() {
        return queue[front];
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
     * Expands the capacity of the queue by doubling its current size.
     */
    private void expandCapacity() {
        T[] newQueue = (T[]) new Object[queue.length * 2];

        for (int i = 0; i < count; i++) {
            newQueue[i] = queue[(front + i) % queue.length];
        }

        front = 0;
        rear = count;
        System.out.println("RearCount: " + rear);
        queue = newQueue;
    }

    /**
     * Returns a string representation of the queue.
     *
     * @return A string representing the queue.
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("ArrayQueue{")
                .append("front=").append(front)
                .append(", rear=").append(rear)
                .append(", queue=[");

        for (int i = 0; i < queue.length; i++) {
            sb.append(queue[i]);
            if (i < queue.length - 1) {
                sb.append(", ");
            }
        }

        sb.append("]}");
        return sb.toString();
    }
}
