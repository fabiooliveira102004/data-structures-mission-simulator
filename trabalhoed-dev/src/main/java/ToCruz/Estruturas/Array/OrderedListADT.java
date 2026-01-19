package ToCruz.Estruturas.Array;

import ToCruz.Estruturas.List.ListADT;

/**
 * An interface for an ordered list.
 * Extends the {@link ListADT} interface and provides a method to add elements in an ordered manner.
 *
 * @param <T> the type of elements stored in the list
 */
public interface OrderedListADT<T> extends ListADT<T> {

    /**
     * Adds an element to the ordered list, maintaining its natural order.
     *
     * @param element the element to be added
     */
    public void add(T element);
}
