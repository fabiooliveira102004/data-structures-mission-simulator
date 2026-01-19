/**
 * Implementation of a graph using an adjacency matrix.
 *
 * @param <T> the type of elements in this graph
 */
package ToCruz.Estruturas;

import ToCruz.Estruturas.Array.ArrayUnorderedList;
import ToCruz.Estruturas.Queue.LinkedQueue;
import ToCruz.Estruturas.Stack.LinkedStack;

import java.util.Iterator;

public class Graph<T> implements GraphADT<T> {
    protected final int DEFAULT_CAPACITY = 10;
    protected int numVertices;
    protected boolean[][] adjMatrix;
    protected T[] vertices;

    /**
     * Constructs an empty graph with the default capacity.
     */
    public Graph() {
        numVertices = 0;
        this.adjMatrix = new boolean[DEFAULT_CAPACITY][DEFAULT_CAPACITY];
        this.vertices = (T[])(new Object[DEFAULT_CAPACITY]);
    }

    /**
     * Adds an edge between two vertices in the graph.
     *
     * @param vertex1 the first vertex
     * @param vertex2 the second vertex
     */
    @Override
    public void addEdge (T vertex1, T vertex2) {
        addEdge (getIndex(vertex1), getIndex(vertex2));
    }

    /**
     * Adds an edge between two vertices in the graph given their indices.
     *
     * @param index1 the index of the first vertex
     * @param index2 the index of the second vertex
     */
    public void addEdge (int index1, int index2) {
        if (indexIsValid(index1) && indexIsValid(index2))
        {
            adjMatrix[index1][index2] = true;
            adjMatrix[index2][index1] = true;
        }
    }

    /**
     * Adds a vertex to the graph.
     *
     * @param vertex the vertex to add
     */
    @Override
    public void addVertex (T vertex) {
        if (numVertices == vertices.length)
            expandCapacity();
        vertices[numVertices] = vertex;
        for (int i = 0; i <= numVertices; i++) {
            adjMatrix[numVertices][i] = false;
            adjMatrix[i][numVertices] = false;
        }
        numVertices++;
    }

    /**
     * Removes a vertex from the graph.
     *
     * @param vertex the vertex to remove
     */
    @Override
    public void removeVertex(T vertex) {
        int indexToRemove = this.getIndex(vertex);

        int i;
        for(i = indexToRemove; i < this.numVertices - 1; ++i) {
            this.vertices[i] = this.vertices[i + 1];

            int j;
            for(j = 0; j < this.numVertices; ++j) {
                this.adjMatrix[i][j] = this.adjMatrix[i + 1][j];
            }

            for(j = 0; j < this.numVertices; ++j) {
                this.adjMatrix[j][i] = this.adjMatrix[j][i + 1];
            }
        }

        --this.numVertices;

        for(i = 0; i < this.numVertices; ++i) {
            this.adjMatrix[this.numVertices][i] = false;
            this.adjMatrix[i][this.numVertices] = false;
        }

    }

    /**
     * Removes an edge between two vertices in the graph.
     *
     * @param vertex1 the first vertex
     * @param vertex2 the second vertex
     */
    @Override
    public void removeEdge(T vertex1, T vertex2) {
        this.adjMatrix[this.getIndex(vertex1)][this.getIndex(vertex2)] = false;
        this.adjMatrix[this.getIndex(vertex2)][this.getIndex(vertex1)] = false;
    }

    /**
     * Returns an iterator for a breadth-first traversal starting from a vertex.
     *
     * @param startVertex the starting vertex
     * @return an iterator for the BFS traversal
     */
    @Override
    public Iterator<T> iteratorBFS(T startVertex) {
        return iteratorBFS(getIndex(startVertex));
    }

    /**
     * Returns an iterator for a breadth-first traversal starting from a vertex index.
     *
     * @param startIndex the index of the starting vertex
     * @return an iterator for the BFS traversal
     */
    public Iterator<T> iteratorBFS(int startIndex) {
        Integer x;
        LinkedQueue<Integer> traversalQueue = new LinkedQueue<Integer>();
        ArrayUnorderedList<T> resultList = new ArrayUnorderedList<T>();
        if (!indexIsValid(startIndex))
            return resultList.iterator();

        boolean[] visited = new boolean[numVertices];
        for (int i = 0; i < numVertices; i++)
            visited[i] = false;

        traversalQueue.enqueue(new Integer(startIndex));
        visited[startIndex] = true;
        while (!traversalQueue.isEmpty()) {
            x = traversalQueue.dequeue();
            resultList.addToRear(vertices[x.intValue()]);
            /** Find all vertices adjacent to x that have
             not been visited and queue them up */
            for (int i = 0; i < numVertices; i++) {
                if (adjMatrix[x.intValue()][i] && !visited[i]) {
                    traversalQueue.enqueue(new Integer(i));
                    visited[i] = true;
                }
            }
        }
        return resultList.iterator();
    }

    /**
     * Returns an iterator for a depth-first traversal starting from a vertex.
     *
     * @param startVertex the starting vertex
     * @return an iterator for the DFS traversal
     */
    @Override
    public Iterator<T> iteratorDFS(T startVertex) {
        return iteratorDFS(getIndex(startVertex));
    }

    /**
     * Returns an iterator for a depth-first traversal starting from a vertex index.
     *
     * @param startIndex the index of the starting vertex
     * @return an iterator for the DFS traversal
     */
    public Iterator<T> iteratorDFS(int startIndex) {
        Integer x;
        boolean found;
        LinkedStack<Integer> traversalStack = new LinkedStack<Integer>();
        ArrayUnorderedList<T> resultList = new ArrayUnorderedList<T>();
        boolean[] visited = new boolean[numVertices];
        if (!indexIsValid(startIndex))
            return resultList.iterator();
        for (int i = 0; i < numVertices; i++)
            visited[i] = false;

        traversalStack.push(new Integer(startIndex));
        resultList.addToRear(vertices[startIndex]);
        visited[startIndex] = true;
        while (!traversalStack.isEmpty()) {
            x = traversalStack.peek();
            found = false;
            /** Find a vertex adjacent to x that has not been visited
             and push it on the stack */
            for (int i = 0; (i < numVertices) && !found; i++) {
                if (adjMatrix[x.intValue()][i] && !visited[i]) {
                    traversalStack.push(new Integer(i));
                    resultList.addToRear(vertices[i]);
                    visited[i] = true;
                    found = true;
                }
            }
            if (!found && !traversalStack.isEmpty())
                traversalStack.pop();
        }
        return resultList.iterator();
    }

    /**
     * Returns an iterator for the shortest path between two vertices.
     *
     * @param startVertex the starting vertex
     * @param targetVertex the target vertex
     * @return an iterator for the shortest path
     */
    @Override
    public Iterator<T> iteratorShortestPath(T startVertex, T targetVertex) {
        ArrayUnorderedList<T> shortestPath = new ArrayUnorderedList<>();

        int[] parents = computeParents(startVertex);

        int startIndex = this.getIndex(startVertex);
        int targetIndex = this.getIndex(targetVertex);

        if (parents[targetIndex] == -1 && startIndex != targetIndex) {
            return null;
        }

        int currentIndex = targetIndex;
        while (currentIndex != -1) {
            shortestPath.addToFront(this.vertices[currentIndex]);
            currentIndex = parents[currentIndex];
        }

        return shortestPath.iterator();
    }

    /**
     * Computes the parent array for shortest path computation.
     *
     * @param startVertex the starting vertex
     * @return the parent array
     */
    private int[] computeParents(T startVertex) {
        int startIndex = this.getIndex(startVertex);
        int[] distances = new int[this.numVertices];
        boolean[] visited = new boolean[this.numVertices];
        int[] parents = new int[this.numVertices];

        for (int i = 0; i < this.numVertices; i++) {
            distances[i] = Integer.MAX_VALUE;
            parents[i] = -1;
            visited[i] = false;
        }

        distances[startIndex] = 0;

        for (int i = 0; i < numVertices; i++) {
            int current = findMinDistanceVertex(distances, visited);
            if (current == -1) break;

            visited[current] = true;

            for (int neighbor = 0; neighbor < numVertices; neighbor++) {
                if (!visited[neighbor] && adjMatrix[current][neighbor]) { // Verifica conexão
                    int newDistance = distances[current] + 1;
                    if (newDistance < distances[neighbor]) {
                        distances[neighbor] = newDistance;
                        parents[neighbor] = current;
                    }
                }
            }
        }

        return parents;
    }

    /**
     * Finds the vertex with the minimum distance that has not been visited.
     *
     * @param distances the distances array
     * @param visited the visited array
     * @return the index of the vertex with the minimum distance
     */
    private static int findMinDistanceVertex(int[] distances, boolean[] visited) {
        int minDistance = Integer.MAX_VALUE;
        int minVertex = -1;

        for (int i = 0; i < distances.length; i++) {
            if (!visited[i] && distances[i] < minDistance) {
                minDistance = distances[i];
                minVertex = i;
            }
        }

        return minVertex;
    }

    /**
     * Checks if the graph is empty.
     *
     * @return true if the graph is empty, false otherwise
     */
    @Override
    public boolean isEmpty() {
        return (numVertices == 0);
    }

    /**
     * Checks if the graph is connected.
     *
     * @return true if the graph is connected, false otherwise
     */
    @Override
    public boolean isConnected() {
        if (isEmpty()) {
            return false;
        }

        Iterator<T> it = iteratorBFS(0);
        int count = 0;

        while (it.hasNext()) {
            it.next();
            count++;
        }
        return (count == numVertices);
    }

    /**
     * Returns the number of vertices in the graph.
     *
     * @return the number of vertices in the graph
     */
    @Override
    public int size() {
        return numVertices;
    }

    /**
     * Returns the index of a vertex in the graph.
     *
     * @param vertex the vertex to search for
     * @return the index of the vertex, or -1 if not found
     */
    public int getIndex(T vertex) {
        for (int i = 0; i < numVertices; i++) {
            if (vertices[i].equals(vertex)) {
                return i;
            }
        }
        return -1;
    }

    /**
     * Checks if an index is valid in the graph.
     *
     * @param index the index to check
     * @return true if the index is valid, false otherwise
     */
    protected boolean indexIsValid(int index) {
        return ((index < numVertices) && (index >= 0));
    }

    /**
     * Expands the capacity of the graph.
     */
    protected void expandCapacity() {
        T[] largerVertices = (T[]) (new Object[vertices.length * 2]);
        boolean[][] largerAdjMatrix
                = new boolean[vertices.length * 2][vertices.length * 2];

        for (int i = 0; i < numVertices; i++) {
            for (int j = 0; j < numVertices; j++) {
                largerAdjMatrix[i][j] = adjMatrix[i][j];
            }
            largerVertices[i] = vertices[i];
        }

        vertices = largerVertices;
        adjMatrix = largerAdjMatrix;
    }

    /**
     * Returns a string representation of the graph.
     *
     * @return a string containing the vertices and adjacency matrix of the graph
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Vertices:\n");
        for (int i = 0; i < numVertices; i++) {
            sb.append(i).append(": ").append(vertices[i]).append("\n");
        }
        sb.append("Adjacency Matrix:\n");
        for (int i = 0; i < numVertices; i++) {
            for (int j = 0; j < numVertices; j++) {
                sb.append(adjMatrix[i][j] ? "1 " : "0 ");
            }
            sb.append("\n");
        }
        return sb.toString();
    }
}
