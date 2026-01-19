/**
 * Implementation of an ArrayList using generics.
 *
 * @param <T> the type of elements in this list
 */
package ToCruz.Estruturas.Array;

import ToCruz.Estruturas.Exceptions.ElementNotFoundException;
import ToCruz.Estruturas.Exceptions.EmptyCollectionException;
import ToCruz.Estruturas.List.ListADT;

import java.util.Iterator;

public class ArrayList<T> implements ListADT<T> {
    protected static final int DEFAULT_CAPACITY = 100;
    protected T[] list = (T[]) new Object[100];
    protected int count = 0;
    protected int modCount = 0;

    /**
     * Constructs an empty ArrayList.
     */
    public ArrayList() {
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
            T element = this.list[0];

            for (int i = 0; i < this.list.length - 1; ++i) {
                this.list[i] = this.list[i + 1];
            }

            this.list[this.count - 1] = null;
            --this.count;
            ++this.modCount;
            return element;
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
            --this.count;
            T element = this.list[this.count];
            this.list[this.count] = null;
            ++this.modCount;
            return element;
        }
    }

    /**
     * Removes and returns the specified element from the list.
     *
     * @param element the element to be removed
     * @return null (operation result)
     * @throws EmptyCollectionException if the list is empty
     * @throws ElementNotFoundException if the element is not found
     */
    public T remove(T element) throws EmptyCollectionException, ElementNotFoundException {
        if (this.isEmpty()) {
            throw new EmptyCollectionException("Empty List");
        } else {
            int index;
            for (index = 0; index < this.count && !this.list[index].equals(element); ++index) {
            }

            if (index == this.count) {
                throw new ElementNotFoundException("Element not found");
            } else {
                for (int i = index; i < this.count; ++i) {
                    this.list[i] = this.list[i + 1];
                }

                this.list[this.count] = null;
                --this.count;
                ++this.modCount;
                return null;
            }
        }
    }

    /**
     * Returns the first element in the list without removing it.
     *
     * @return the first element in the list, or null if the list is empty
     */
    public T first() {
        T element = null;
        if (!this.isEmpty()) {
            element = this.list[0];
        }

        return element;
    }

    /**
     * Returns the last element in the list without removing it.
     *
     * @return the last element in the list
     */
    public T last() {
        return this.list[this.count - 1];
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
            do {
                if (!this.iterator().hasNext()) {
                    return false;
                }
            } while (!this.iterator().next().equals(target));

            return true;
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
     * Expands the capacity of the internal array.
     */
    protected void expandCapacity() {
        T[] tempList = (T[]) new Object[this.list.length * 2];

        for (int i = 0; i < this.list.length; ++i) {
            tempList[i] = this.list[i];
        }

        this.list = tempList;
    }

    /**
     * Sets the element at the specified index.
     *
     * @param index the index to set the element at
     * @param value the new value of the element
     */
    public void set(int index, T value) {
        this.checkIndex(index, 0, this.count - 1);
        this.list[index] = value;
    }

    /**
     * Validates the index is within bounds.
     *
     * @param index the index to validate
     * @param min the minimum valid index
     * @param max the maximum valid index
     * @throws ArrayIndexOutOfBoundsException if the index is invalid
     */
    private void checkIndex(int index, int min, int max) {
        if (index < min || index > max) {
            throw new ArrayIndexOutOfBoundsException("Invalid index " + index);
        }
    }

    /**
     * Returns the element at the specified index.
     *
     * @param index the index of the element
     * @return the element at the specified index
     */
    public T get(int index) {
        this.checkIndex(index, 0, this.count - 1);
        return this.list[index];
    }

    /**
     * Returns a string representation of the list.
     *
     * @return a string containing all elements in the list
     */
    public String toString() {
        String str = "";

        for (int i = 0; i < this.count; ++i) {
            str = str + this.list[i] + " ";
        }

        return str;
    }

    /**
     * Returns an iterator for the list.
     *
     * @return an iterator for the list
     */
    public Iterator<T> iterator() {
        return new ArrayList<T>.ArrayIterator() {
        };
    }

    /**
     * Inner class for iterating over the list.
     */
    protected class ArrayIterator implements Iterator<T> {
        private int current = 0;
        private int expectedModCount;
        private boolean okToRemove;

        /**
         * Constructs a new ArrayIterator.
         */
        public ArrayIterator() {
            this.expectedModCount = ArrayList.this.modCount;
            this.okToRemove = false;
        }

        /**
         * Checks if there are more elements to iterate.
         *
         * @return true if there are more elements, false otherwise
         */
        public boolean hasNext() {
            return this.current < ArrayList.this.size();
        }

        /**
         * Returns the next element in the iteration.
         *
         * @return the next element in the iteration
         */
        public T next() {
            this.okToRemove = true;
            return ArrayList.this.list[this.current++];
        }
    }
}
