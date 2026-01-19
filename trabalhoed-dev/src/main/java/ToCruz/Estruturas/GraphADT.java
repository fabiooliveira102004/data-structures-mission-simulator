/**
 * Interface for a graph data structure.
 *
 * @param <T> the type of elements in the graph
 */
package ToCruz.Estruturas;

import ToCruz.Estruturas.Exceptions.EmptyCollectionException;
import ToCruz.Estruturas.Exceptions.EmptyListException;

import java.util.Iterator;

public interface GraphADT<T> {
    /**
     * Adds a vertex to the graph.
     *
     * @param vertex the vertex to add
     */
    public void addVertex (T vertex);

    /**
     * Removes a vertex from the graph.
     *
     * @param vertex the vertex to remove
     */
    public void removeVertex (T vertex);

    /**
     * Adds an edge between two vertices in the graph.
     *
     * @param vertex1 the first vertex
     * @param vertex2 the second vertex
     */
    public void addEdge (T vertex1, T vertex2);

    /**
     * Removes an edge between two vertices in the graph.
     *
     * @param vertex1 the first vertex
     * @param vertex2 the second vertex
     */
    public void removeEdge (T vertex1, T vertex2);

    /**
     * Returns an iterator for a breadth-first traversal starting from a vertex.
     *
     * @param startVertex the starting vertex
     * @return an iterator for the BFS traversal
     */
    public Iterator<T> iteratorBFS(T startVertex);

    /**
     * Returns an iterator for a depth-first traversal starting from a vertex.
     *
     * @param startVertex the starting vertex
     * @return an iterator for the DFS traversal
     */
    public Iterator<T> iteratorDFS(T startVertex);

    /**
     * Returns an iterator for the shortest path between two vertices.
     *
     * @param startVertex the starting vertex
     * @param targetVertex the target vertex
     * @return an iterator for the shortest path
     * @throws EmptyCollectionException if the graph is empty
     * @throws EmptyListException if there is no path between the vertices
     */
    public Iterator<T> iteratorShortestPath(T startVertex, T targetVertex) throws EmptyCollectionException, EmptyListException;

    /**
     * Checks if the graph is empty.
     *
     * @return true if the graph is empty, false otherwise
     */
    public boolean isEmpty();

    /**
     * Checks if the graph is connected.
     *
     * @return true if the graph is connected, false otherwise
     */
    public boolean isConnected();

    /**
     * Returns the number of vertices in the graph.
     *
     * @return the number of vertices in the graph
     */
    public int size();

    /**
     * Returns a string representation of the graph.
     *
     * @return a string containing the vertices and edges of the graph
     */
    public String toString();
}
