package ToCruz.Estruturas.Queue;

/**
 * PriorityQueueNode class represents a node in a priority queue, containing an element, priority, and order.
 *
 * @param <T> The type of the element stored in the node.
 */
public class PriorityQueueNode<T> implements Comparable<PriorityQueueNode> {

    /**
     * Static counter to assign a unique order to each node.
     */
    private static int nextorder = 0;

    /**
     * The priority of the node.
     */
    private int priority;

    /**
     * The order of the node to maintain insertion order when priorities are equal.
     */
    private int order;

    /**
     * The element stored in the node.
     */
    private T element;

    /**
     * Constructs a PriorityQueueNode with the specified element and priority.
     *
     * @param obj  The element to be stored in the node.
     * @param prio The priority of the node.
     */
    public PriorityQueueNode(T obj, int prio) {
        element = obj;
        priority = prio;
        order = nextorder;
        nextorder++;
    }

    /**
     * Returns the element stored in the node.
     *
     * @return The element stored in the node.
     */
    public T getElement() {
        return element;
    }

    /**
     * Returns the priority of the node.
     *
     * @return The priority of the node.
     */
    public int getPriority() {
        return priority;
    }

    /**
     * Returns the order of the node.
     *
     * @return The order of the node.
     */
    public int getOrder() {
        return order;
    }

    /**
     * Returns a string representation of the node.
     *
     * @return A string representing the node.
     */
    public String toString() {
        String temp = ("(element: "+element.toString() +", priority: "+ priority +", order: "+ order + " ) ");
        return temp;
    }

    /**
     * Compares this node with another node based on priority and order.
     *
     * @param obj The node to compare against.
     * @return A negative integer, zero, or a positive integer as this node is less than,
     * equal to, or greater than the specified node.
     */
    @Override
    public int compareTo(PriorityQueueNode obj) {
        int result;
        PriorityQueueNode<T> temp = obj;
        if (priority > temp.getPriority()) {
            result = 1;
        } else if (priority < temp.getPriority()) {
            result = -1;
        } else if (order > temp.getOrder()) {
            result = 1;
        } else {
            result = -1;
        }
        return result;
    }
}
