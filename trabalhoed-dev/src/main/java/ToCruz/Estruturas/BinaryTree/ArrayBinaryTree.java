package ToCruz.Estruturas.BinaryTree;

import ToCruz.Estruturas.Array.ArrayUnorderedList;
import ToCruz.Estruturas.Exceptions.*;

import java.util.Iterator;

/**
 * Implementation of a binary tree using an array as the underlying data structure.
 * Provides basic operations for binary trees, including traversals and element searching.
 *
 * @param <T> the type of elements stored in the binary tree
 */
public class ArrayBinaryTree<T> implements BinaryTreeADT<T> {
    protected int count;
    protected T[] tree;
    private final int CAPACITY = 50;

    /**
     * Constructs an empty binary tree with default capacity.
     */
    public ArrayBinaryTree() {
        count = 0;
        tree = (T[]) new Object[CAPACITY];
    }

    /**
     * Constructs a binary tree with the specified root element.
     *
     * @param element the root element of the tree
     */
    public ArrayBinaryTree(T element) {
        count = 1;
        tree = (T[]) new Object[CAPACITY];
        tree[0] = element;
    }

    /**
     * Returns the root element of the tree.
     *
     * @return the root element, or null if the tree is empty
     */
    @Override
    public T getRoot() {
        if (isEmpty()) {
            return null;
        } else {
            return tree[0];
        }
    }

    /**
     * Checks if the tree is empty.
     *
     * @return true if the tree is empty, false otherwise
     */
    @Override
    public boolean isEmpty() {
        return (count == 0);
    }

    /**
     * Returns the number of elements in the tree.
     *
     * @return the size of the tree
     */
    @Override
    public int size() {
        return count;
    }

    /**
     * Checks if the tree contains the specified target element.
     *
     * @param targetElement the element to search for
     * @return true if the element is found, false otherwise
     */
    @Override
    public boolean contains(T targetElement) {
        try {
            find(targetElement);
            return true;
        } catch (ElementNotFound ex) {
            return false;
        }
    }

    /**
     * Finds and returns the specified target element in the tree.
     *
     * @param targetElement the element to find
     * @return the target element
     * @throws ElementNotFound if the element is not found in the tree
     */
    @Override
    public T find(T targetElement) throws ElementNotFound {
        T temp = null;
        boolean found = false;

        for (int ct = 0; ct < count && !found; ct++) {
            if (targetElement.equals(tree[ct])) {
                found = true;
                temp = tree[ct];
            }
        }

        if (!found) {
            throw new ElementNotFound("binary tree");
        }

        return temp;
    }

    /**
     * Returns an iterator for in-order traversal of the tree.
     *
     * @return an in-order iterator
     */
    @Override
    public Iterator<T> iteratorInOrder() {
        ArrayUnorderedList<T> tempList = new ArrayUnorderedList<T>();
        inorder(0, tempList);
        return tempList.iterator();
    }

    /**
     * Helper method for in-order traversal.
     *
     * @param node     the current node index
     * @param tempList the list to store traversal elements
     */
    protected void inorder(int node, ArrayUnorderedList<T> tempList) {
        if (node < tree.length) {
            if (tree[node] != null) {
                inorder(node * 2 + 1, tempList);
                tempList.addToRear(tree[node]);
                inorder((node + 1) * 2, tempList);
            }
        }
    }

    /**
     * Returns an iterator for pre-order traversal of the tree.
     *
     * @return a pre-order iterator
     */
    @Override
    public Iterator<T> iteratorPreOrder() {
        ArrayUnorderedList<T> tempList = new ArrayUnorderedList<T>();
        preOrder(0, tempList);
        return tempList.iterator();
    }

    /**
     * Helper method for pre-order traversal.
     *
     * @param node     the current node index
     * @param tempList the list to store traversal elements
     */
    protected void preOrder(int node, ArrayUnorderedList<T> tempList) {
        if (node < tree.length) {
            if (tree[node] != null) {
                tempList.addToRear(tree[node]);
                preOrder(node * 2 + 1, tempList);
                preOrder((node + 1) * 2, tempList);
            }
        }
    }

    /**
     * Returns an iterator for post-order traversal of the tree.
     *
     * @return a post-order iterator
     */
    @Override
    public Iterator<T> iteratorPostOrder() {
        ArrayUnorderedList<T> tempList = new ArrayUnorderedList<T>();
        postOrder(0, tempList);
        return tempList.iterator();
    }

    /**
     * Helper method for post-order traversal.
     *
     * @param node     the current node index
     * @param tempList the list to store traversal elements
     */
    protected void postOrder(int node, ArrayUnorderedList<T> tempList) {
        if (node < tree.length) {
            if (tree[node] != null) {
                postOrder(node * 2 + 1, tempList);
                postOrder((node + 1) * 2, tempList);
                tempList.addToRear(tree[node]);
            }
        }
    }

    /**
     * Returns an iterator for level-order traversal of the tree.
     *
     * @return a level-order iterator
     */
    @Override
    public Iterator<T> iteratorLevelOrder() {
        ArrayUnorderedList<T> tempList = new ArrayUnorderedList<>();
        for (int i = 0; i < count; i++) {
            tempList.addToRear(tree[i]);
        }
        return tempList.iterator();
    }

    /**
     * Expands the capacity of the tree array.
     */
    protected void expandCapacity() {
        T[] temp = (T[]) new Object[tree.length * 2];
        for (int ct = 0; ct < tree.length; ct++) {
            temp[ct] = tree[ct];
        }
        tree = temp;
    }

    /**
     * Returns a string representation of the tree (in-order traversal).
     *
     * @return a string containing the elements of the tree
     */
    @Override
    public String toString() {
        ArrayUnorderedList<T> tempList = new ArrayUnorderedList<T>();
        inorder(0, tempList);
        return tempList.toString();
    }
}
