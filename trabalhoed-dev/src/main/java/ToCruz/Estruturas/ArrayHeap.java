package ToCruz.Estruturas;

import ToCruz.Estruturas.BinaryTree.ArrayBinaryTree;
import ToCruz.Estruturas.Exceptions.EmptyCollectionException;
import ToCruz.Estruturas.Exceptions.EmptyListException;

/**
 * ArrayHeap class implements a heap using an array structure.
 *
 * @param <T> The type of elements stored in the heap.
 */
public class ArrayHeap<T> extends ArrayBinaryTree<T> implements HeapADT<T> {

    /**
     * Constructs an empty ArrayHeap.
     */
    public ArrayHeap() {
        super();
    }

    /**
     * Adds an element to the heap.
     *
     * @param obj The element to add.
     */
    @Override
    public void addElement(T obj) {
        if (count == tree.length) {
            expandCapacity();
        }
        tree[count] = obj;
        count++;
        if (count > 1) {
            heapifyAdd();
        }
    }

    /**
     * Reorganizes the heap after adding a new element to maintain the heap property.
     */
    private void heapifyAdd() {
        T temp;
        int next = count - 1;

        temp = tree[next];

        while ((next != 0) && (((Comparable) temp).compareTo(tree[(next - 1) / 2]) < 0)) {
            tree[next] = tree[(next - 1) / 2];
            next = (next - 1) / 2;
        }
        tree[next] = temp;
    }

    /**
     * Removes and returns the minimum element from the heap.
     *
     * @return The minimum element in the heap.
     * @throws EmptyCollectionException If the heap is empty.
     */
    @Override
    public T removeMin() throws EmptyCollectionException {
        if (isEmpty()) {
            throw new EmptyCollectionException("Empty Heap");
        }
        T minElement = tree[0];
        tree[0] = tree[count - 1];
        heapifyRemove();
        count--;

        return minElement;
    }

    /**
     * Reorganizes the heap after removing the root element to maintain the heap property.
     */
    private void heapifyRemove() {
        T temp;
        int node = 0;
        int left = 1;
        int right = 2;
        int next;

        if ((tree[left] == null) && (tree[right] == null)) {
            next = count;
        } else if (tree[left] == null) {
            next = right;
        } else if (tree[right] == null) {
            next = left;
        } else if (((Comparable) tree[left]).compareTo(tree[right]) < 0) {
            next = left;
        } else {
            next = right;
        }

        temp = tree[node];

        while ((next < count) && (((Comparable) tree[next]).compareTo(temp) < 0)) {
            tree[node] = tree[next];
            node = next;
            left = 2 * node + 1;
            right = 2 * (node + 1);

            if ((tree[left] == null) && (tree[right] == null)) {
                next = count;
            } else if (tree[left] == null) {
                next = right;
            } else if (tree[right] == null) {
                next = left;
            } else if (((Comparable) tree[left]).compareTo(tree[right]) < 0) {
                next = left;
            } else {
                next = right;
            }
        }
        tree[node] = temp;
    }

    /**
     * Returns the minimum element in the heap without removing it.
     *
     * @return The minimum element in the heap.
     * @throws EmptyListException If the heap is empty.
     */
    @Override
    public T findMin() throws EmptyListException {
        if (isEmpty()) {
            throw new EmptyListException("array heap");
        }

        return tree[0];
    }

    /**
     * Returns a string representation of the heap showing elements by level.
     *
     * @return A string representation of the heap.
     */
    @Override
    public String toString() {
        StringBuilder result = new StringBuilder("Heap:\n");
        int level = 0;
        int elementsInLevel = 1;

        for (int i = 0; i < count; ) {
            result.append("Level ").append(level).append(": ");
            for (int j = 0; j < elementsInLevel && i < count; j++, i++) {
                result.append(tree[i]).append(" ");
            }
            result.append("\n");
            level++;
            elementsInLevel *= 2;
        }

        return result.toString();
    }
}