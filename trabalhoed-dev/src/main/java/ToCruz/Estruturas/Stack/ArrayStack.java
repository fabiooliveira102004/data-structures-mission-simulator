package ToCruz.Estruturas.Stack;

import ToCruz.Estruturas.Exceptions.EmptyStackException;

/**
 * ArrayStack class implements a stack using an array.
 *
 * @param <T> The type of elements stored in the stack.
 */
public class ArrayStack<T> implements StackADT<T> {

    /**
     * Default initial capacity of the stack.
     */
    private static final int DEFAULT_CAPACITY = 1;

    /**
     * Array to store stack elements.
     */
    private T[] stack;

    /**
     * Index of the top element in the stack.
     */
    private int top;

    /**
     * Constructs an empty stack with the default capacity.
     */
    public ArrayStack() {
        stack = (T[]) new Object[DEFAULT_CAPACITY];
        top = 0;
    }

    /**
     * Adds an element to the top of the stack.
     *
     * @param element The element to be added to the stack.
     */
    @Override
    public void push(T element) {

        if (top == stack.length) {
            expandCapacity();
        }

        for (int i = top; i > 0; i--) {
            stack[i] = stack[i - 1];
        }

        stack[0] = element;

        top++;
    }

    /**
     * Removes and returns the top element of the stack.
     *
     * @return The element removed from the top of the stack.
     * @throws EmptyStackException If the stack is empty.
     */
    @Override
    public T pop() {
        if (isEmpty()) {
            throw new EmptyStackException("Pilha Vazia");
        }

        T result = stack[0];

        for (int i = 0; i < top - 1; i++) {
            stack[i] = stack[i + 1];
        }
        stack[top - 1] = null;

        top--;
        return result;
    }

    /**
     * Returns the top element of the stack without removing it.
     *
     * @return The top element of the stack.
     * @throws EmptyStackException If the stack is empty.
     */
    @Override
    public T peek() {
        if (isEmpty()) {
            throw new EmptyStackException("Pilha Vazia");
        }

        return stack[0];
    }

    /**
     * Checks if the stack is empty.
     *
     * @return True if the stack is empty, false otherwise.
     */
    @Override
    public boolean isEmpty() {
        if (top == 0) {
            return true;
        } else {
            return false;
        }
    }

    /**
     * Returns the number of elements in the stack.
     *
     * @return The size of the stack.
     */
    @Override
    public int size() {
        return top;
    }

    /**
     * Expands the capacity of the stack array by doubling its size.
     */
    private void expandCapacity() {
        T[] newStack = (T[]) new Object[stack.length * 2];

        for (int i = 0; i < stack.length; i++) {
            newStack[i] = stack[i];
        }

        stack = newStack;
    }

    /**
     * Returns a string representation of the stack.
     *
     * @return A string representing the stack.
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("ArrayStack{")
                .append("stack=[");

        for (int i = 0; i < stack.length; i++) {
            sb.append(stack[i]);
            if (i < stack.length - 1) {
                sb.append(", ");
            }
        }

        sb.append("], top=").append(top)
                .append("}");

        return sb.toString();
    }
}
