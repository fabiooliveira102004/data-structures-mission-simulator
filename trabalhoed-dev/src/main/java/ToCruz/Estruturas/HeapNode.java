/**
 * Represents a node in a heap.
 *
 * @param <T> the type of elements stored in the heap node
 */
package ToCruz.Estruturas;

public class HeapNode<T> extends BinaryTreeNode<T> {
    /**
     * The parent node of this heap node.
     */
    protected HeapNode<T> parent;

    /**
     * Constructs a new heap node with the specified element.
     *
     * @param obj the element to store in this node
     */
    HeapNode (T obj) {
        super(obj);
        parent = null;
    }
}
