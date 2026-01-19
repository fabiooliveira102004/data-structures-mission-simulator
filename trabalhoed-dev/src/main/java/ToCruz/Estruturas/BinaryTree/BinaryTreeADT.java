package ToCruz.Estruturas.BinaryTree;

import ToCruz.Estruturas.Exceptions.ElementNotFound;
import ToCruz.Estruturas.Exceptions.ElementNotFoundException;

import java.util.Iterator;

/**
 * Defines the operations for a binary tree.
 *
 * @param <T> the type of elements stored in the binary tree
 */
public interface BinaryTreeADT<T> {

    /**
     * Retrieves the root element of the binary tree.
     *
     * @return the root element of the tree, or null if the tree is empty
     */
    public T getRoot();

    /**
     * Checks if the binary tree is empty.
     *
     * @return true if the tree is empty, false otherwise
     */
    public boolean isEmpty();

    /**
     * Returns the number of elements in the binary tree.
     *
     * @return the size of the tree
     */
    public int size();

    /**
     * Checks if the binary tree contains a specific element.
     *
     * @param targetElement the element to search for
     * @return true if the element is found, false otherwise
     */
    public boolean contains(T targetElement);

    /**
     * Finds and returns the specified element in the binary tree.
     *
     * @param targetElement the element to search for
     * @return the element if found
     * @throws ElementNotFound if the element is not found
     * @throws ElementNotFoundException if the element is not found (alternative exception)
     */
    public T find(T targetElement) throws ElementNotFound, ElementNotFoundException;

    /**
     * Returns a string representation of the binary tree.
     *
     * @return a string containing the elements of the tree
     */
    public String toString();

    /**
     * Returns an iterator for in-order traversal of the tree.
     *
     * @return an iterator for in-order traversal
     */
    public Iterator<T> iteratorInOrder();

    /**
     * Returns an iterator for pre-order traversal of the tree.
     *
     * @return an iterator for pre-order traversal
     */
    public Iterator<T> iteratorPreOrder();

    /**
     * Returns an iterator for post-order traversal of the tree.
     *
     * @return an iterator for post-order traversal
     */
    public Iterator<T> iteratorPostOrder();

    /**
     * Returns an iterator for level-order traversal of the tree.
     *
     * @return an iterator for level-order traversal
     */
    public Iterator<T> iteratorLevelOrder();
}
