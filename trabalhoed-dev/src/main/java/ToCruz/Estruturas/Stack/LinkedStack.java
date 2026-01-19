package ToCruz.Estruturas.Stack;

import ToCruz.Estruturas.Queue.Node;

/**
 * LinkedStack class implements a stack using linked nodes.
 *
 * @param <T> The type of elements stored in the stack.
 */
public class LinkedStack<T> implements StackADT<T> {

    /**
     * The number of elements in the stack.
     */
    private int count;

    /**
     * Reference to the top node of the stack.
     */
    private Node<T> top;

    /**
     * Constructs an empty LinkedStack.
     */
    public LinkedStack() {
        count = 0;
        top = null;
    }

    /**
     * Adds an element to the top of the stack.
     *
     * @param element The element to be added to the stack.
     */
    public void push(T element) {
        Node<T> newNode = new Node<T>(element);

        if (top != null) {
            newNode.setNext(top);
        }

        top = newNode;

        count++;
    }

    /**
     * Removes and returns the top element of the stack.
     *
     * @return The element removed from the top of the stack, or null if the stack is empty.
     */
    @Override
    public T pop() {
        T result = null;

        if (top != null) {
            result = top.getElement();
            top = top.getNext();

            count--;
        }

        return result;
    }

    /**
     * Returns the top element of the stack without removing it.
     *
     * @return The top element of the stack, or null if the stack is empty.
     */
    @Override
    public T peek() {
        if (isEmpty()) {
            return null;
        } else {
            return top.getElement();
        }
    }

    /**
     * Returns the number of elements in the stack.
     *
     * @return The size of the stack.
     */
    @Override
    public int size() {
        return count;
    }

    /**
     * Checks if the stack is empty.
     *
     * @return True if the stack is empty, false otherwise.
     */
    @Override
    public boolean isEmpty() {
        return count == 0;
    }

    /**
     * Returns a string representation of the stack.
     *
     * @return A string representing the stack.
     */
    @Override
    public String toString() {
        return "LinkedStack{" +
                "count=" + count +
                ", next=" + top +
                '}';
    }
}
