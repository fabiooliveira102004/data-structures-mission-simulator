/**
 * Implementation of an ordered list using an array.
 *
 * @param <T> the type of elements in this list
 */
package ToCruz.Estruturas.Array;

import ToCruz.Estruturas.Exceptions.ElementNotFoundException;
import ToCruz.Estruturas.Exceptions.EmptyCollectionException;
import ToCruz.Estruturas.Exceptions.NonComparableElementException;

import java.util.Iterator;

public class ArrayOrderedList<T> implements OrderedListADT<T> {
    private T[] list;
    private int rear, count, modCount;
    private static final int DEFAULT_CAPACITY = 2;

    /**
     * Constructs an empty ordered list with the default capacity.
     */
    public ArrayOrderedList() {
        list = (T[]) new Comparable[DEFAULT_CAPACITY];
        rear = 0;
        modCount = 0;
        count = 0;
    }

    /**
     * Adds a new element to the ordered list, maintaining the order.
     *
     * @param element the element to add
     * @throws NonComparableElementException if the element is not comparable
     */
    @Override
    public void add(T element) throws NonComparableElementException {
        if (!(element instanceof Comparable)) {
            throw new NonComparableElementException("Element is not comparable");
        } else {
            if (this.size() == this.list.length) {
                this.expandCapacity();
            }

            int index;
            for (index = 0; index < this.count && ((Comparable) element).compareTo(this.list[index]) > 0; ++index) {
            }

            for (int i = this.count; i > index; --i) {
                this.list[i] = this.list[i - 1];
            }

            this.list[index] = element;
            ++this.count;
            ++this.modCount;
        }
    }

    /**
     * Removes the specified element from the list.
     *
     * @param element the element to remove
     * @return the removed element, or null if not found
     */
    @Override
    public T remove(T element) {
        int index = 0;
        T result = null;

        for (int i = 0; i < rear - 1; i++) {
            if (list[i] == element) {
                index = i;
                result = list[i];
                break;
            }
        }

        for (int i = index; i < rear - 1; i++) {
            list[i] = list[i + 1];
        }

        list[--rear] = null;

        modCount--;

        return result;
    }

    /**
     * Removes and returns the first element in the list.
     *
     * @return the first element in the list
     * @throws ElementNotFoundException if the list is empty
     */
    @Override
    public T removeFirst() throws ElementNotFoundException {
        T result = list[0];

        if (isEmpty()) {
            throw new ElementNotFoundException("A lista está vazia.");
        }

        for (int i = 0; i < rear - 1; i++) {
            list[i] = list[i + 1];
        }

        list[--rear] = null;

        return result;
    }

    /**
     * Removes and returns the last element in the list.
     *
     * @return the last element in the list
     * @throws ElementNotFoundException if the list is empty
     */
    @Override
    public T removeLast() throws ElementNotFoundException {
        T result = list[rear - 1];

        if (isEmpty()) {
            throw new ElementNotFoundException("A lista está vazia.");
        }

        list[--rear] = null;

        return result;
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
            return list[0];
        }
    }

    /**
     * Returns the last element in the list without removing it.
     *
     * @return the last element in the list, or null if the list is empty
     */
    @Override
    public T last() {
        if (this.isEmpty()) {
            return null;
        } else {
            return list[rear - 1];
        }
    }

    /**
     * Checks if the list contains the specified element.
     *
     * @param target the element to search for
     * @return true if the element is found, false otherwise
     */
    @Override
    public boolean contains(T target) {
        for (int i = 0; i < rear - 1; i++) {
            if (list[i] == target) {
                return true;
            }
        }

        return false;
    }

    /**
     * Checks if the list is empty.
     *
     * @return true if the list is empty, false otherwise
     */
    @Override
    public boolean isEmpty() {
        return rear == 0;
    }

    /**
     * Returns the number of elements in the list.
     *
     * @return the size of the list
     */
    @Override
    public int size() {
        return rear;
    }

    /**
     * Returns an iterator for the list.
     *
     * @return an iterator for the list
     */
    @Override
    public Iterator<T> iterator() {
        return new ArrayIterator();
    }

    /**
     * Expands the capacity of the internal array.
     */
    private void expandCapacity() {
        T[] newList = (T[]) new Comparable[list.length * 2];

        for (int i = 0; i < list.length; i++) {
            newList[i] = list[i];
        }

        list = newList;
    }

    /**
     * Returns a string representation of the list.
     *
     * @return a string containing all elements in the list
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("ArrayOrderedList{")
                .append("list=[");

        for (int i = 0; i < list.length; i++) {
            sb.append(list[i]);
            if (i < list.length - 1) {
                sb.append(", ");
            }
        }

        sb.append("]}");

        return sb.toString();
    }

    /**
     * Inner class for iterating over the list.
     */
    private class ArrayIterator implements Iterator<T> {
        private int current = 0;

        /**
         * Checks if there are more elements to iterate.
         *
         * @return true if there are more elements, false otherwise
         */
        @Override
        public boolean hasNext() {
            return current < rear;
        }

        /**
         * Returns the next element in the iteration.
         *
         * @return the next element in the iteration
         */
        @Override
        public T next() {
            if (!hasNext()) {
                try {
                    throw new ElementNotFoundException("Elemento não encontrado");
                } catch (ElementNotFoundException e) {
                    throw new RuntimeException(e);
                }
            }
            current++;
            return list[current - 1];
        }
    }
}
