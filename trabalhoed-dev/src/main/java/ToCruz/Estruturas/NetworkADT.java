package ToCruz.Estruturas;

import ToCruz.Estruturas.Exceptions.EmptyCollectionException;

/**
 * Interface representing a network (graph) with weighted edges.
 * Extends the basic graph operations provided by {@link GraphADT}.
 *
 * @param <T> The type of elements stored in the network.
 */
public interface NetworkADT<T> extends GraphADT<T> {

    /**
     * Adds an edge between two vertices with a specified weight.
     *
     * @param vertex1 The first vertex.
     * @param vertex2 The second vertex.
     * @param weight  The weight of the edge.
     */
    public void addEdge(T vertex1, T vertex2, double weight);

    /**
     * Computes the weight of the shortest path between two vertices.
     *
     * @param vertex1 The starting vertex.
     * @param vertex2 The target vertex.
     * @return The weight of the shortest path.
     * @throws EmptyCollectionException If no path exists between the vertices.
     */
    public double shortestPathWeight(T vertex1, T vertex2) throws EmptyCollectionException;
}
