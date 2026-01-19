/**
 * Interface for a heap data structure.
 *
 * @param <T> the type of elements in the heap
 */
package ToCruz.Estruturas;

import ToCruz.Estruturas.BinaryTree.BinaryTreeADT;
import ToCruz.Estruturas.Exceptions.EmptyCollectionException;
import ToCruz.Estruturas.Exceptions.EmptyListException;

public interface HeapADT<T> extends BinaryTreeADT<T> {
    /**
     * Adds an element to the heap.
     *
     * @param obj the element to add
     */
    public void addElement (T obj);

    /**
     * Removes and returns the minimum element from the heap.
     *
     * @return the minimum element in the heap
     * @throws EmptyCollectionException if the heap is empty
     */
    public T removeMin() throws EmptyCollectionException;

    /**
     * Returns the minimum element in the heap without removing it.
     *
     * @return the minimum element in the heap
     * @throws EmptyListException if the heap is empty
     */
    public T findMin() throws EmptyListException;

}
