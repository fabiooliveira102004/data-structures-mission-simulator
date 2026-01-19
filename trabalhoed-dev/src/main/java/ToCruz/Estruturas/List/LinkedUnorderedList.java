package ToCruz.Estruturas.List;

import ToCruz.Estruturas.Array.UnorderedListADT;
import ToCruz.Estruturas.Exceptions.ElementNotFoundException;
import ToCruz.Estruturas.Exceptions.EmptyCollectionException;
import ToCruz.Estruturas.Queue.Node;

import java.util.Spliterator;
import java.util.function.Consumer;

/**
 * The {@code LinkedUnorderedList} class implements an unordered list using a linked list structure.
 * It provides methods for adding elements to the front, rear, or after a specific element in the list.
 * The list is unordered, meaning elements can be inserted in any order.
 *
 * <p>This class extends {@link LinkedList} and implements {@link UnorderedListADT} to provide standard
 * operations for managing an unordered list of elements. It also supports the addition of elements at
 * specific locations within the list.</p>
 *
 * @param <T> the type of elements in this list
 */
public class LinkedUnorderedList<T> extends LinkedList<T> implements UnorderedListADT<T> {

    /**
     * Adds an element to the front of the list.
     *
     * <p>This method creates a new node with the specified element and inserts it at the front of the list,
     * shifting the previous head node to the next position.</p>
     *
     * @param element the element to be added to the front of the list
     */
    @Override
    public void addToFront(T element) {
        Node<T> newNode = new Node(element);
        if (this.isEmpty()) {
            this.head = newNode;
            this.tail = newNode;
        } else {
            newNode.setNext(this.head);
            this.head = newNode;
        }

        ++this.size;
        ++this.modCount;
    }

    /**
     * Adds an element to the rear of the list.
     *
     * <p>This method creates a new node with the specified element and inserts it at the rear of the list,
     * making it the new tail of the list.</p>
     *
     * @param element the element to be added to the rear of the list
     */
    @Override
    public void addToRear(T element) {
        Node<T> newNode = new Node(element);
        if (this.isEmpty()) {
            this.head = newNode;
        } else {
            this.tail.setNext(newNode);
        }

        this.tail = newNode;
        ++this.size;
        ++this.modCount;
    }

    /**
     * Adds an element after a specific target element in the list.
     *
     * <p>This method traverses the list to find the target element and inserts the new element
     * immediately after it. If the list is empty or the target element cannot be found,
     * an {@link EmptyCollectionException} or {@link ElementNotFoundException} is thrown.</p>
     *
     * @param element the element to be added after the target element
     * @param target the element after which the new element will be added
     * @throws ElementNotFoundException if the target element is not found in the list
     * @throws EmptyCollectionException if the list is empty
     */
    @Override
    public void addAfter(T element, T target) throws ElementNotFoundException, ElementNotFoundException, EmptyCollectionException {
        if (this.isEmpty()) {
            throw new EmptyCollectionException("LinkedList");
        } else {
            Node<T> newNode = new Node(element);

            Node current;
            for(current = this.head; !current.getElement().equals(target); current = current.getNext()) {
            }

            newNode.setNext(current.getNext());
            current.setNext(newNode);
            if (newNode.getNext() == null) {
                this.tail = newNode;
            }

            ++this.size;
            ++this.modCount;
        }
    }
}
