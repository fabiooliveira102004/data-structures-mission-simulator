/**
 * Implementation of an unordered list using an array.
 *
 * @param <T> the type of elements in this list
 */
package ToCruz.Estruturas.Array;

import ToCruz.Estruturas.Exceptions.*;

import java.util.Iterator;

public class ArrayUnorderedList<T> implements UnorderedListADT<T> {
    private final int DEFAULT_CAPACITY = 10;
    protected int rear;
    protected T[] list;

    /**
     * Constructs an empty unordered list with the default capacity.
     */
    public ArrayUnorderedList() {
        rear = 0;
        list = (T[]) (new Object[DEFAULT_CAPACITY]);
    }

    /**
     * Constructs an empty unordered list with the specified initial capacity.
     *
     * @param iniciaCapicity the initial capacity of the list
     */
    public ArrayUnorderedList(int iniciaCapicity) {
        rear = 0;
        list = (T[]) (new Object[iniciaCapicity]);
    }

    /**
     * Adds the specified element to the front of the list.
     *
     * @param element the element to add
     */
    @Override
    public void addToFront(T element) {
        if (size() == list.length) {
            expandCapacity();
        }

        for (int scan = rear; scan > 0; scan--) {
            list[scan] = list[scan - 1];
        }

        list[0] = element;
        rear++;
    }

    /**
     * Adds the specified element to the rear of the list.
     *
     * @param element the element to add
     */
    @Override
    public void addToRear(T element) {
        if (size() == list.length) {
            expandCapacity();
        }

        list[rear] = element;
        rear++;
    }

    /**
     * Adds the specified element after the target element in the list.
     *
     * @param element the element to add
     * @param target the element after which the new element will be added
     * @throws ElementNotFoundException if the target element is not found
     */
    @Override
    public void addAfter(T element, T target) throws ElementNotFoundException {
        if (size() == list.length) {
            expandCapacity();
        }

        int scan = 0;
        while (scan < rear && !target.equals(list[scan])) {
            scan++;
        }

        if (scan == rear) {
            throw new ElementNotFoundException("lista");
        }

        scan++;
        for (int scan2 = rear; scan2 > scan; scan2--) {
            list[scan2] = list[scan2 - 1];
        }

        list[scan] = element;
        rear++;

    }

    /**
     * Removes and returns the first element in the list.
     *
     * @return the first element in the list
     * @throws ElementNotFoundException if the list is empty
     */
    @Override
    public T removeFirst() throws ElementNotFoundException {
        if (isEmpty()) {
            throw new ElementNotFoundException("lista");
        }

        T result = list[0];

        for (int i = 0; i < rear - 1; i++) {
            list[i] = list[i + 1];
        }
        rear--;
        list[rear] = null;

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
        if (isEmpty()) {
            throw new ElementNotFoundException("lista");
        }

        rear--;
        T result = list[rear];

        list[rear] = null;

        return result;
    }

    /**
     * Removes and returns the specified element from the list.
     *
     * @param element the element to remove
     * @return the removed element
     */
    @Override
    public T remove(T element) {
        int index;
        T result;

        index = exist(element);

        result = list[index];
        rear--;

        for (int i = index; i < rear; i++) {
            list[i] = list[i + 1];
        }

        list[rear] = null;

        return result;
    }

    /**
     * Returns the first element in the list without removing it.
     *
     * @return the first element in the list
     * @throws ElementNotFoundException if the list is empty
     */
    @Override
    public T first() throws ElementNotFoundException {
        if (isEmpty()) {
            throw new ElementNotFoundException("list");
        }

        return list[0];
    }

    /**
     * Returns the last element in the list without removing it.
     *
     * @return the last element in the list
     * @throws ElementNotFoundException if the list is empty
     */
    @Override
    public T last() throws ElementNotFoundException {
        if (isEmpty()) {
            throw new ElementNotFoundException("list");
        }

        return list[rear - 1];
    }

    /**
     * Checks if the list contains the specified target element.
     *
     * @param target the element to search for
     * @return true if the element is found, false otherwise
     */
    @Override
    public boolean contains(T target) {
        for (int i = 0; i < rear; i++) {
            if (list[i].equals(target)) {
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
        return (rear == 0);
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
        return new ArrayIterator<T>(list, rear);
    }

    /**
     * Returns a string representation of the list.
     *
     * @return a string containing all elements in the list
     */
    @Override
    public String toString() {
        String result;
        result = "";
        for (int i = 0; i < size(); i++) {
            result += "[" + (i) + "]  " + list[i].toString() + "\n";
        }
        return result;
    }

    /**
     * Expands the capacity of the internal array.
     */
    public void expandCapacity() {
        T[] larger = (T[]) (new Object[list.length * 2]);

        for (int i = 0; i < list.length; i++) {
            larger[i] = list[i];
        }

        list = larger;
    }

    /**
     * Checks if the specified element exists in the list and returns its index.
     *
     * @param element the element to search for
     * @return the index of the element, or -1 if not found
     */
    public int exist(T element) {
        for (int i = 0; i < rear; i++) {
            if (list[i] == element) {
                return i;
            }
        }
        return -1;
    }
}
