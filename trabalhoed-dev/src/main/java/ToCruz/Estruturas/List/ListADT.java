package ToCruz.Estruturas.List;

import ToCruz.Estruturas.Exceptions.ElementNotFoundException;
import ToCruz.Estruturas.Exceptions.EmptyCollectionException;

import java.util.Iterator;

/**
 * Interface ListADT defines the methods required for a list data structure.
 *
 * @param <T> The type of elements stored in the list.
 */
public interface ListADT<T> {

    /**
     * Removes and returns the first element in the list.
     *
     * @return The first element in the list.
     * @throws ElementNotFoundException If the list is empty.
     */
    T removeFirst() throws ElementNotFoundException;

    /**
     * Removes and returns the last element in the list.
     *
     * @return The last element in the list.
     * @throws ElementNotFoundException If the list is empty.
     */
    T removeLast() throws ElementNotFoundException;

    /**
     * Removes the specified element from the list.
     *
     * @param element The element to be removed.
     * @return The removed element.
     * @throws EmptyCollectionException  If the list is empty.
     * @throws ElementNotFoundException If the element is not found in the list.
     */
    T remove(T element) throws EmptyCollectionException, ElementNotFoundException;

    /**
     * Returns the first element in the list.
     *
     * @return The first element in the list.
     * @throws ElementNotFoundException If the list is empty.
     */
    T first() throws ElementNotFoundException;

    /**
     * Returns the last element in the list.
     *
     * @return The last element in the list.
     * @throws ElementNotFoundException If the list is empty.
     */
    T last() throws ElementNotFoundException;

    /**
     * Checks if the list contains the specified element.
     *
     * @param element The element to check for.
     * @return True if the list contains the element, false otherwise.
     * @throws EmptyCollectionException If the list is empty.
     */
    boolean contains(T element) throws EmptyCollectionException;

    /**
     * Checks if the list is empty.
     *
     * @return True if the list is empty, false otherwise.
     */
    boolean isEmpty();

    /**
     * Returns the number of elements in the list.
     *
     * @return The size of the list.
     */
    int size();

    /**
     * Returns an iterator for the list.
     *
     * @return An iterator for the elements in the list.
     */
    Iterator<T> iterator();

    /**
     * Returns a string representation of the list.
     *
     * @return A string representation of the list.
     */
    String toString();
}
