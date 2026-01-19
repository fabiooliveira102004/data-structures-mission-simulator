package ToCruz.Estruturas.Array;

import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * An iterator for traversing elements in an array.
 *
 * @param <T> the type of elements in the array
 */
public class ArrayIterator<T> implements Iterator<T> {

    private int count;
    private int position;
    private T[] list;

    /**
     * Constructs an ArrayIterator for the specified array and element count.
     *
     * @param list  the array to iterate over
     * @param count the number of valid elements in the array
     */
    public ArrayIterator(T[] list, int count) {
        this.count = count;
        this.position = 0;
        this.list = list;
    }

    /**
     * Checks if there are more elements to iterate over.
     *
     * @return {@code true} if there are more elements, {@code false} otherwise
     */
    @Override
    public boolean hasNext() {
        return (position < count);
    }

    /**
     * Returns the next element in the iteration.
     *
     * @return the next element
     * @throws NoSuchElementException if there are no more elements to return
     */
    @Override
    public T next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        return list[position++];
    }

    /**
     * Unsupported operation for removing elements.
     *
     * @throws UnsupportedOperationException if invoked
     */
    @Override
    public void remove() throws UnsupportedOperationException {
        throw new UnsupportedOperationException("Remoção não suportada pelo iterador.");
    }
}
