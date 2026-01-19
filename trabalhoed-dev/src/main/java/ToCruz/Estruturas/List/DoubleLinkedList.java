/**
 * Implementation of a double-linked list.
 *
 * @param <T> the type of elements in this list
 */
package ToCruz.Estruturas.List;

import ToCruz.Estruturas.Exceptions.ElementNotFoundException;
import ToCruz.Estruturas.Exceptions.EmptyCollectionException;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class DoubleLinkedList<T> implements ListADT<T> {
    protected DoubleLinkedNode<T> head = null;
    protected DoubleLinkedNode<T> tail = null;
    protected int count = 0;
    protected int modCount = 0;

    /**
     * Constructs an empty double-linked list.
     */
    public DoubleLinkedList() {
    }

    /**
     * Removes and returns the first element in the list.
     *
     * @return the first element in the list
     * @throws ElementNotFoundException if the list is empty
     */
    public T removeFirst() throws ElementNotFoundException {
        if (this.isEmpty()) {
            throw new ElementNotFoundException("Empty List");
        } else {
            T elementToRemove = this.head.getElement();
            this.head = this.head.getNext();
            --this.count;
            if (this.isEmpty()) {
                this.tail = null;
            } else {
                this.head.setPrevious((DoubleLinkedNode) null);
            }

            ++this.modCount;
            return elementToRemove;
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
            throw new ElementNotFoundException("Empty List");
        } else {
            T elementToRemove = this.tail.getElement();
            this.tail = this.tail.getPrevious();
            --this.count;
            if (this.isEmpty()) {
                this.head = null;
            } else {
                this.tail.setNext((DoubleLinkedNode) null);
            }

            ++this.modCount;
            return elementToRemove;
        }
    }

    /**
     * Removes and returns the specified element from the list.
     *
     * @param element the element to remove
     * @return the removed element
     * @throws EmptyCollectionException if the list is empty
     * @throws ElementNotFoundException if the element is not found
     */
    public T remove(T element) throws EmptyCollectionException, ElementNotFoundException {
        if (this.isEmpty()) {
            throw new EmptyCollectionException("Empty List");
        } else {
            DoubleLinkedNode current;
            for (current = this.head; current != null && !element.equals(current.getElement()); current = current.getNext()) {
            }

            if (current == null) {
                throw new ElementNotFoundException("Element not found");
            } else {
                if (this.size() == 1) {
                    this.head = this.tail = null;
                } else if (current == this.head) {
                    this.head = current.getNext();
                    this.head.setPrevious((DoubleLinkedNode) null);
                } else if (current == this.tail) {
                    this.tail = current.getPrevious();
                    this.tail.setNext((DoubleLinkedNode) null);
                } else {
                    current.getPrevious().setNext(current.getNext());
                    current.getNext().setPrevious(current.getPrevious());
                }

                --this.count;
                ++this.modCount;
                return (T) current.getElement();
            }
        }
    }

    /**
     * Returns the first element in the list without removing it.
     *
     * @return the first element in the list
     */
    public T first() {
        return this.head.getElement();
    }

    /**
     * Returns the last element in the list without removing it.
     *
     * @return the last element in the list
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
     * @throws EmptyCollectionException if the list is empty
     */
    public boolean contains(T target) throws EmptyCollectionException {
        if (this.isEmpty()) {
            throw new EmptyCollectionException("Empty List");
        } else {
            for (DoubleLinkedNode<T> current = this.head; current != null; current = current.getNext()) {
                if (target.equals(current.getElement())) {
                    return true;
                }
            }

            return false;
        }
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
     * Returns the number of elements in the list.
     *
     * @return the size of the list
     */
    public int size() {
        return this.count;
    }

    /**
     * Returns a string representation of the list.
     *
     * @return a string containing all elements in the list
     */
    public String toString() {
        String result = "";

        for (DoubleLinkedNode<T> current = this.head; current != null; current = current.getNext()) {
            result = result + current.getElement().toString() + "\n";
        }

        return result;
    }

    /**
     * Returns an iterator for the list.
     *
     * @return an iterator for the list
     */
    public Iterator<T> iterator() {
        return new DoubleLinkedList<T>.DoubleLinkedListIterator<T>() {
        };
    }

    /**
     * Inner class for iterating over the list.
     *
     * @param <E> the type of elements returned by the iterator
     */
    public abstract class DoubleLinkedListIterator<E> implements Iterator<T> {
        protected DoubleLinkedNode<T> current;
        protected int expectedModCount;
        protected boolean okToRemove;

        /**
         * Constructs a new iterator for the double-linked list.
         */
        public DoubleLinkedListIterator() {
            this.current = DoubleLinkedList.this.head;
            this.expectedModCount = DoubleLinkedList.this.modCount;
            this.okToRemove = false;
        }

        /**
         * Checks if there are more elements to iterate.
         *
         * @return true if there are more elements, false otherwise
         */
        public boolean hasNext() {
            if (this.expectedModCount != DoubleLinkedList.this.modCount) {
                throw new ConcurrentModificationException();
            } else {
                return this.current != null;
            }
        }

        /**
         * Returns the next element in the iteration.
         *
         * @return the next element in the iteration
         */
        public T next() {
            if (this.expectedModCount != DoubleLinkedList.this.modCount) {
                throw new ConcurrentModificationException();
            } else if (!this.hasNext()) {
                throw new NoSuchElementException();
            } else {
                T result = this.current.getElement();
                this.current = this.current.getNext();
                this.okToRemove = true;
                return result;
            }
        }

        /**
         * Removes the last element returned by the iterator.
         *
         * @throws ConcurrentModificationException if the list was modified
         * @throws IllegalStateException if the next method has not yet been called
         */
        public void remove() {
            if (this.expectedModCount != DoubleLinkedList.this.modCount) {
                throw new ConcurrentModificationException();
            } else if (!this.okToRemove) {
                throw new IllegalStateException();
            } else {
                try {
                    DoubleLinkedList.this.remove(this.current.getPrevious().getElement());
                } catch (ElementNotFoundException | EmptyCollectionException var2) {
                    Exception e = (Exception) var2;
                    throw new RuntimeException(e);
                }

                this.okToRemove = false;
            }
        }
    }

}
