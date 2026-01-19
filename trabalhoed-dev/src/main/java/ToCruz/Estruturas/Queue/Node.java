package ToCruz.Estruturas.Queue;

/**
 * Node class represents a generic node that can be used in various data structures.
 *
 * @param <T> The type of the element stored in the node.
 */
public class Node<T> {

    /**
     * The element stored in the node.
     */
    private T element;

    /**
     * Reference to the front node in the queue.
     */
    private Node<T> front;

    /**
     * Reference to the rear node in the queue.
     */
    private Node<T> rear;

    /**
     * Reference to the next node in the structure.
     */
    private Node<T> next;

    /**
     * Constructs a new node with the specified element.
     *
     * @param element The element to store in the node.
     */
    public Node(T element) {
        this.element = element;
        this.front = front;
        this.rear = rear;
        this.next = null;
    }

    /**
     * Returns the element stored in the node.
     *
     * @return The element stored in the node.
     */
    public T getElement() {
        return element;
    }

    /**
     * Sets the element of the node.
     *
     * @param element The element to set.
     */
    public void setElement(T element) {
        this.element = element;
    }

    /**
     * Returns the front node reference.
     *
     * @return The front node.
     */
    public Node<T> getFront() {
        return front;
    }

    /**
     * Sets the front node reference.
     *
     * @param front The node to set as the front.
     */
    public void setFront(Node<T> front) {
        this.front = front;
    }

    /**
     * Returns the rear node reference.
     *
     * @return The rear node.
     */
    public Node<T> getRear() {
        return rear;
    }

    /**
     * Sets the rear node reference.
     *
     * @param rear The node to set as the rear.
     */
    public void setRear(Node<T> rear) {
        this.rear = rear;
    }

    /**
     * Returns the next node reference.
     *
     * @return The next node.
     */
    public Node<T> getNext() {
        return next;
    }

    /**
     * Sets the next node reference.
     *
     * @param next The node to set as the next node.
     */
    public void setNext(Node<T> next) {
        this.next = next;
    }

    /**
     * Returns a string representation of the node.
     *
     * @return A string representation of the node.
     */
    @Override
    public String toString() {
        return "Queue.Node{" +
                "element=" + element +
                ", front=" + front +
                ", rear=" + rear +
                '}';
    }
}
