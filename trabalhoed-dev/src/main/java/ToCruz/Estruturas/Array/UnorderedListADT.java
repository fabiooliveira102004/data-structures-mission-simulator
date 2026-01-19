package ToCruz.Estruturas.Array;

import ToCruz.Estruturas.Exceptions.*;
import ToCruz.Estruturas.List.ListADT;

/**
 * An interface for an unordered list.
 * Extends the {@link ListADT} interface and provides methods to add elements at specific positions.
 *
 * @param <T> the type of elements stored in the list
 */
public interface UnorderedListADT<T> extends ListADT<T> {

    /**
     * Adds an element to the front of the list.
     *
     * @param element the element to add
     */
    public void addToFront(T element);

    /**
     * Adds an element to the rear of the list.
     *
     * @param element the element to add
     */
    public void addToRear(T element);

    /**
     * Adds an element after a specified target element in the list.
     *
     * @param element the element to add
     * @param target  the target element after which the new element will be added
     * @throws ElementNotFoundException if the target element is not found in the list
     */
    public void addAfter(T element, T target) throws ElementNotFoundException, ElementNotFoundException, EmptyCollectionException;
}
