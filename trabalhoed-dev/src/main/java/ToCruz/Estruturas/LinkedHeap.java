/**
 * Implementation of a linked heap.
 *
 * @param <T> the type of elements stored in the heap
 */
package ToCruz.Estruturas;

import ToCruz.Estruturas.Exceptions.EmptyCollectionException;
import ToCruz.Estruturas.Exceptions.EmptyListException;

import java.util.LinkedList;
import java.util.Queue;

public class LinkedHeap<T> extends BinaryTreeNode.LinkedBinaryTree<T> implements HeapADT<T> {

    /**
     * The last node added to the heap.
     */
    public HeapNode<T> lastNode;

    /**
     * Constructs an empty linked heap.
     */
    public LinkedHeap() {
        super();
    }

    /**
     * Adds an element to the heap, maintaining heap order.
     *
     * @param obj the element to add
     */
    public void addElement(T obj) {
        HeapNode<T> node = new HeapNode<T>(obj);
        if (root == null)
            root = node;
        else {
            HeapNode<T> next_parent = getNextParentAdd();
            if (next_parent.left == null)
                next_parent.left = node;
            else
                next_parent.right = node;

            node.parent = next_parent;
        }
        lastNode = node;
        count++;
        if (count > 1)
            heapifyAdd();
    }

    /**
     * Finds the next parent node to which a new node can be added.
     *
     * @return the next parent node
     */
    private HeapNode<T> getNextParentAdd() {
        HeapNode<T> result = lastNode;
        while ((result != root) &&
                (result.parent.left != result))
            result = result.parent;
        if (result != root)
            if (result.parent.right == null)
                result = result.parent;
            else {
                result = (HeapNode<T>) result.parent.right;
                while (result.left != null)
                    result = (HeapNode<T>) result.left;
            }
        else
            while (result.left != null)
                result = (HeapNode<T>) result.left;

        return result;
    }

    /**
     * Restores heap order after adding an element.
     */
    private void heapifyAdd() {
        T temp;
        HeapNode<T> next = lastNode;

        temp = next.element;

        while ((next != root) && (((Comparable) temp).compareTo
                (next.parent.element) < 0)) {
            next.element = next.parent.element;
            next = next.parent;
        }
        next.element = temp;
    }

    /**
     * Removes and returns the minimum element from the heap.
     *
     * @return the minimum element in the heap
     * @throws EmptyCollectionException if the heap is empty
     */
    @Override
    public T removeMin() throws EmptyCollectionException {
        if (isEmpty())
            throw new EmptyCollectionException("Empty Heap");
        T minElement = root.element;
        if (count == 1) {
            root = null;
            lastNode = null;
        } else {
            HeapNode<T> next_last = getNewLastNode();
            if (lastNode.parent.left == lastNode)
                lastNode.parent.left = null;
            else
                lastNode.parent.right = null;
            root.element = lastNode.element;
            lastNode = next_last;
            heapifyRemove();
        }
        count--;

        return minElement;
    }

    /**
     * Finds the new last node after removing an element.
     *
     * @return the new last node
     */
    private HeapNode<T> getNewLastNode() {
        HeapNode<T> result = lastNode;
        while ((result != root) && (result.parent.left == result))
            result = result.parent;

        if (result != root)
            result = (HeapNode<T>) result.parent.left;
        while (result.right != null)
            result = (HeapNode<T>) result.right;
        return result;
    }

    /**
     * Restores heap order after removing an element.
     */
    private void heapifyRemove() {
        T temp;
        HeapNode<T> node = (HeapNode<T>) root;
        HeapNode<T> left = (HeapNode<T>) node.left;
        HeapNode<T> right = (HeapNode<T>) node.right;
        HeapNode<T> next;

        if ((left == null) && (right == null))
            next = null;
        else if (left == null)
            next = right;
        else if (right == null)
            next = left;
        else if (((Comparable) left.element).compareTo(right.element) < 0)
            next = left;
        else
            next = right;
        temp = node.element;
        while ((next != null) && (((Comparable) next.element).compareTo
                (temp) < 0)) {
            node.element = next.element;
            node = next;
            left = (HeapNode<T>) node.left;
            right = (HeapNode<T>) node.right;

            if ((left == null) && (right == null))
                next = null;
            else if (left == null)
                next = right;
            else if (right == null)
                next = left;
            else if (((Comparable) left.element).compareTo(right.element) < 0)
                next = left;
            else
                next = right;
        }
        node.element = temp;
    }

    /**
     * Returns the minimum element in the heap without removing it.
     *
     * @return the minimum element in the heap
     * @throws EmptyListException if the heap is empty
     */
    @Override
    public T findMin() throws EmptyListException {
        if (isEmpty())
            throw new EmptyListException("Empty Heap");

        return root.element;
    }

    /**
     * Returns a string representation of the heap.
     *
     * @return a string containing the elements of the heap by level
     */
    @Override
    public String toString() {
        if (root == null) {
            return "LinkedHeap: [Empty]";
        }

        StringBuilder result = new StringBuilder("LinkedHeap:\n");
        int level = 0;

        Queue<HeapNode<T>> queue = new LinkedList<>();
        queue.add((HeapNode<T>) root);

        while (!queue.isEmpty()) {
            int nodesAtCurrentLevel = queue.size();
            result.append("Level ").append(level).append(": ");

            while (nodesAtCurrentLevel > 0) {
                HeapNode<T> node = queue.poll();
                result.append(node.element).append(" ");

                if (node.left != null) {
                    queue.add((HeapNode<T>) node.left);
                }
                if (node.right != null) {
                    queue.add((HeapNode<T>) node.right);
                }
                nodesAtCurrentLevel--;
            }

            result.append("\n");
            level++;
        }

        return result.toString();
    }

    /**
     * Removes all elements from the heap.
     */
    public void removeAllElements() {
        root = null;
        lastNode = null;
        count = 0;
    }

    /**
     * Helper method for constructing a string representation of the heap.
     *
     * @param node the current node
     * @param result the string builder to append to
     */
    private void toStringHelper(HeapNode<T> node, StringBuilder result) {
        if (node == null) {
            return;
        }
        result.append(node.element).append(", ");
        toStringHelper((HeapNode<T>) node.left, result);
        toStringHelper((HeapNode<T>) node.right, result);
    }

}
