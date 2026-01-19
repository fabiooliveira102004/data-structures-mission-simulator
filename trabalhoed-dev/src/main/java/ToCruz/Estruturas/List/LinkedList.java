/**
 * Implementation of a singly linked list.
 *
 * @param <T> the type of elements in this list
 */
package ToCruz.Estruturas.List;

import ToCruz.Estruturas.Exceptions.ElementNotFoundException;
import ToCruz.Estruturas.Exceptions.EmptyCollectionException;
import ToCruz.Estruturas.Queue.Node;

import java.util.Iterator;

public class LinkedList<T> implements ListADT<T> {
    protected Node<T> head, tail;
    protected int size = 0;
    protected int count, modCount;

    /**
     * Constructs an empty linked list.
     */
    public LinkedList() {
        head = new Node<>(null);
        tail = new Node<>(null);
    }

    /**
     * Removes and returns the first element in the list.
     *
     * @return the first element in the list
     * @throws ElementNotFoundException if the list is empty
     */
    public T removeFirst() throws ElementNotFoundException {
        if (this.isEmpty()) {
            throw new ElementNotFoundException("LinkedList");
        } else {
            T removed = this.head.getElement();
            this.head = this.head.getNext();
            --this.size;
            ++this.modCount;
            return head.getElement();
        }
    }

    /**
     * Removes and returns the last element in the list.
     *
     * @return the last element in the list
     * @throws ElementNotFoundException if the list is empty
     */
    public T removeLast() throws ElementNotFoundException {
        if (this.isEmpty()) {
            throw new ElementNotFoundException("LinkedList");
        } else {
            T removed = this.tail.getElement();

            Node current;
            for(current = this.head; current.getNext() != this.tail; current = current.getNext()) {
            }

            current.setNext((Node)null);
            this.tail = current;
            --this.size;
            ++this.modCount;
            return removed;
        }
    }

    /**
     * Removes and returns the specified element from the list.
     *
     * @param targetElement the element to remove
     * @return the removed element
     * @throws EmptyCollectionException if the list is empty
     * @throws ElementNotFoundException if the element is not found
     */
    public T remove(T targetElement) throws EmptyCollectionException, ElementNotFoundException {
        if (isEmpty())
            throw new EmptyCollectionException ("List");

        boolean found = false;
        Node<T> previous = null;
        Node<T> current = head;

        while (current != null && !found)
            if (targetElement.equals (current.getElement()))
                found = true;
            else{
                previous = current;
                current = current.getNext();
            }

        if (!found)
            throw new ElementNotFoundException ("List");

        if (size() == 1)
            head = tail = null;
        else if (current.equals (head))
            head = current.getNext();
        else if (current.equals (tail))
        {
            tail = previous;
            tail.setNext(null);
        }
        else
            previous.setNext(current.getNext());

        count--;

        return current.getElement();
    }

    /**
     * Returns the first element in the list without removing it.
     *
     * @return the first element in the list, or null if the list is empty
     */
    public T first() {
        if (this.isEmpty()) {
            return null;
        } else {
            return this.head.getElement();
        }
    }

    /**
     * Returns the last element in the list without removing it.
     *
     * @return the last element in the list, or null if the list is empty
     */
    public T last() {
        if (this.isEmpty()) {
            return null;
        } else {
            return this.tail.getElement();
        }
    }

    /**
     * Checks if the list contains the specified target element.
     *
     * @param target the element to search for
     * @return true if the element is found, false otherwise
     */
    public boolean contains(T target) {
        if (this.isEmpty()) {
            return false;
        } else {
            for (Node<T> current = this.head; current != null; current = current.getNext()) {
                if (current.getElement().equals(target)) {
                    return true;
                }
            }
            return false;
        }
    }

    /**
     * Returns the number of elements in the list.
     *
     * @return the size of the list
     */
    public int size() {
        return this.size;
    }

    /**
     * Checks if the list is empty.
     *
     * @return true if the list is empty, false otherwise
     */
    public boolean isEmpty() {
        return this.size() == 0;
    }

    /**
     * Clears the list by removing all elements.
     */
    public void clear() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    
    

    /**
     * Prints all elements in the list to the console.
     */
    public void print() {
        for(Node<T> current = this.head; current != null; current = current.getNext()) {
            System.out.println(current.getElement());
        }

    }

    /**
     * Recursively prints all elements in the list to the console.
     */
    public void printRecursive() {
        this.printNode(this.head);
    }

    /**
     * Helper method for recursive printing.
     *
     * @param node the current node to print
     */
    private void printNode(Node<T> node) {
        if (node != null) {
            System.out.println(node.getElement());
            this.printNode(node.getNext());
        }
    }

    /**
     * Returns an iterator for the list.
     *
     * @return an iterator for the list
     */
    public Iterator<T> iterator() {
        return new LinkedList<T>.BasicIterator<T>() {
        };
    }

    /**
     * Inner class for iterating over the list.
     *
     * @param <E> the type of elements returned by the iterator
     */
    private abstract class BasicIterator<E> implements Iterator<T> {
        private Node<T> current;
        private int expectedModCount;
        private boolean okToRemove;

        /**
         * Constructs a new iterator for the linked list.
         */
        public BasicIterator() {
            this.current = LinkedList.this.head;
            this.expectedModCount = LinkedList.this.modCount;
            this.okToRemove = false;
        }

        /**
         * Checks if there are more elements to iterate.
         *
         * @return true if there are more elements, false otherwise
         */
        public boolean hasNext() {
            return this.current != null;
        }

        /**
         * Returns the next element in the iteration.
         *
         * @return the next element in the iteration
         */
        public T next() {

            T next = this.current.getElement();
            this.current = this.current.getNext();
            this.okToRemove = true;
            return next;

        }


    }

    /**
     * Returns a string representation of the list.
     *
     * @return a string containing all elements in the list
     */
    @Override
    public String toString() {
        StringBuilder result = new StringBuilder();
        if (!this.isEmpty()) {
            for (Node<T> current = this.head; current != null; current = current.getNext()) {
                result.append(current.getElement());
                if (current.getNext() != null) {
                    result.append(", ");
                }
            }
        }
        return result.toString();
    }

}
