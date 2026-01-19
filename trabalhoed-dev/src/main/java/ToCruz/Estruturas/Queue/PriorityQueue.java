package ToCruz.Estruturas.Queue;

import ToCruz.Estruturas.ArrayHeap;
import ToCruz.Estruturas.Exceptions.*;

/**
 * PriorityQueue class represents a priority queue implemented using a heap.
 *
 * @param <T> The type of elements stored in the priority queue.
 */
public class PriorityQueue<T> extends ArrayHeap<PriorityQueueNode<T>> {

    /**
     * Constructs an empty PriorityQueue.
     */
    public PriorityQueue() {
        super();
    }

    /**
     * Adds an element to the priority queue with the specified priority.
     *
     * @param object   The element to be added.
     * @param priority The priority of the element.
     */
    public void addElement(T object, int priority) {
        PriorityQueueNode<T> node =
                new PriorityQueueNode<T>(object, priority);
        super.addElement(node);
    }

    /**
     * Removes and returns the element with the highest priority (lowest priority value).
     *
     * @return The element with the highest priority.
     * @throws EmptyCollectionException If the priority queue is empty.
     */
    public T removeNext() throws EmptyCollectionException {
        PriorityQueueNode<T> temp =
                (PriorityQueueNode<T>) super.removeMin();
        return temp.getElement();
    }
}
