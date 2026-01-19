package ToCruz.Estruturas.List;

/**
 * DoubleLinkedNode class represents a node in a doubly linked list.
 *
 * @param <T> The type of the element stored in the node.
 */
public class DoubleLinkedNode<T> {

    /**
     * The element stored in the node.
     */
    private T element;

    /**
     * Reference to the previous node.
     */
    private DoubleLinkedNode<T> previous;

    /**
     * Reference to the next node.
     */
    private DoubleLinkedNode<T> next;

    /**
     * Constructs a new node with the given element.
     *
     * @param element The element to be stored in the node.
     */
    public DoubleLinkedNode(T element) {
        this.element = element;
        this.next = this.previous = null;
    }

    /**
     * Returns the element stored in the node.
     *
     * @return The element stored in the node.
     */
    public T getElement() {
        return this.element;
    }

    /**
     * Sets the element of the node.
     *
     * @param element The element to be set in the node.
     */
    public void setElement(T element) {
        this.element = element;
    }

    /**
     * Returns the previous node in the list.
     *
     * @return The previous node.
     */
    public DoubleLinkedNode<T> getPrevious() {
        return this.previous;
    }

    /**
     * Sets the previous node in the list.
     *
     * @param previous The node to set as the previous node.
     */
    public void setPrevious(DoubleLinkedNode<T> previous) {
        this.previous = previous;
    }

    /**
     * Returns the next node in the list.
     *
     * @return The next node.
     */
    public DoubleLinkedNode<T> getNext() {
        return this.next;
    }

    /**
     * Sets the next node in the list.
     *
     * @param next The node to set as the next node.
     */
    public void setNext(DoubleLinkedNode<T> next) {
        this.next = next;
    }
}
