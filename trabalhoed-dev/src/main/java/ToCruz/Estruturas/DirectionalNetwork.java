package ToCruz.Estruturas;

import ToCruz.Estruturas.Array.ArrayUnorderedList;
import ToCruz.Estruturas.Exceptions.EmptyCollectionException;
import ToCruz.Estruturas.Queue.LinkedQueue;
import ToCruz.Estruturas.Stack.LinkedStack;

import java.util.Iterator;

/**
 * The {@code DirectionalNetwork} class represents a directional network of vertices and edges using an adjacency matrix.
 * It supports the addition and removal of vertices and edges, as well as various graph traversal and shortest path algorithms.
 *
 * <p>This class implements the {@link NetworkADT} interface and provides methods for adding and removing vertices and edges,
 * performing breadth-first search (BFS), depth-first search (DFS), calculating the shortest path, and other graph-related operations.</p>
 *
 * @param <T> the type of elements (vertices) in this network
 */
public class DirectionalNetwork<T> implements NetworkADT<T> {
    protected final int DEFAULT_CAPACITY = 10;
    protected int numVertices; // number of vertices in the graph
    public double[][] adjMatrix; // adjacency matrix
    public T[] vertices;

    /**
     * Constructs an empty directional network with a default capacity.
     * The adjacency matrix and vertex array are initialized with a default capacity.
     */
    public DirectionalNetwork() {
        numVertices = 0;
        this.adjMatrix = new double[DEFAULT_CAPACITY][DEFAULT_CAPACITY];
        this.vertices = (T[]) (new Object[DEFAULT_CAPACITY]);
    }

    /**
     * Adds an edge between two vertices with a specified weight.
     *
     * @param vertex1 the first vertex
     * @param vertex2 the second vertex
     * @param weight the weight of the edge
     */
    @Override
    public void addEdge(T vertex1, T vertex2, double weight) {
        this.addEdge(this.getIndex(vertex1), this.getIndex(vertex2), weight);
    }


    /**
     * Adds an edge between two vertices identified by their indices with a specified weight.
     *
     * @param index1 the index of the first vertex
     * @param index2 the index of the second vertex
     * @param weight the weight of the edge
     */
    private void addEdge(int index1, int index2, double weight) {
        if (this.indexIsValid(index1) && this.indexIsValid(index2)) {
            this.adjMatrix[index1][index2] = weight;
        }
    }

    /**
     * Adds an unweighted edge between two vertices.
     *
     * @param vertex1 the first vertex
     * @param vertex2 the second vertex
     */
    @Override
    public void addEdge (T vertex1, T vertex2) {
        addEdge (getIndex(vertex1), getIndex(vertex2));
    }


    /**
     * Adds an unweighted edge between two vertices identified by their indices.
     *
     * @param index1 the index of the first vertex
     * @param index2 the index of the second vertex
     */
    public void addEdge (int index1, int index2) {
        if (indexIsValid(index1) && indexIsValid(index2))
        {
            adjMatrix[index1][index2] = 1.0;
            adjMatrix[index2][index1] = 1.0;
        }
    }


    /**
     * Calculates the total weight of the shortest path between two vertices.
     *
     * @param startVertex the starting vertex
     * @param targetVertex the target vertex
     * @return the total weight of the shortest path
     * @throws EmptyCollectionException if no path is found between the vertices
     */
    @Override
    public double shortestPathWeight(T startVertex, T targetVertex) throws EmptyCollectionException {
        Iterator<T> it = this.iteratorShortestPath(startVertex, targetVertex);

        if (it == null) {
            throw new EmptyCollectionException("No path found between the specified vertices.");
        }

        T previous = null;
        double total = 0.0;

        while (it.hasNext()) {
            T current = it.next();
            if (previous != null) {
                total += this.edgeWeight(previous, current);
            }
            previous = current;
        }

        return total;
    }

    /**
     * Gets the weight of the edge between two vertices.
     *
     * @param vertex1 the first vertex
     * @param vertex2 the second vertex
     * @return the weight of the edge
     */
    private double edgeWeight(T vertex1, T vertex2){
        return this.adjMatrix[this.getIndex(vertex1)][this.getIndex(vertex2)];
    }

    /**
     * Adds a vertex to the network.
     *
     * @param vertex the vertex to be added
     */
    @Override
    public void addVertex (T vertex) {
        if (numVertices == vertices.length)
            expandCapacity();
        vertices[numVertices] = vertex;
        for (int i = 0; i <= numVertices; i++)
        {
            adjMatrix[numVertices][i] = Double.POSITIVE_INFINITY;
            adjMatrix[i][numVertices] = Double.POSITIVE_INFINITY;
        }
        numVertices++;
    }

    /**
     * Removes a vertex from the network.
     *
     * @param vertex the vertex to be removed
     */
    @Override
    public void removeVertex(T vertex){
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
            this.adjMatrix[this.numVertices][i] = Double.POSITIVE_INFINITY;
            this.adjMatrix[i][this.numVertices] = Double.POSITIVE_INFINITY;
        }

    }

    /**
     * Removes an edge between two vertices.
     *
     * @param vertex1 the first vertex
     * @param vertex2 the second vertex
     */
    @Override
    public void removeEdge(T vertex1, T vertex2) {
        this.adjMatrix[this.getIndex(vertex1)][this.getIndex(vertex2)] = Double.POSITIVE_INFINITY;
        this.adjMatrix[this.getIndex(vertex2)][this.getIndex(vertex1)] = Double.POSITIVE_INFINITY;
    }

    /**
     * Performs a breadth-first search (BFS) starting from a specified vertex.
     *
     * @param startVertex the vertex to start the BFS from
     * @return an iterator over the vertices visited during the BFS traversal
     */
    @Override
    public Iterator<T> iteratorBFS(T startVertex) {
        return iteratorBFS(getIndex(startVertex));
    }

    /**
     * Performs a breadth-first search (BFS) starting from a vertex identified by its index.
     *
     * @param startIndex the index of the vertex to start the BFS from
     * @return an iterator over the vertices visited during the BFS traversal
     */
    private Iterator<T> iteratorBFS(int startIndex) {
        Integer x;
        LinkedQueue<Integer> traversalQueue = new LinkedQueue<Integer>();
        ArrayUnorderedList<T> resultList = new ArrayUnorderedList<T>();

        if (!indexIsValid(startIndex))
            return resultList.iterator();

        boolean[] visited = new boolean[this.numVertices];

        for(int i = 0; i < numVertices; ++i) {
            visited[i] = false;
        }

        traversalQueue.enqueue(new Integer(startIndex));
        visited[startIndex] = true;

        while(!traversalQueue.isEmpty()) {
            x = (Integer)traversalQueue.dequeue();


            resultList.addToRear(vertices[x.intValue()]);

            for(int i = 0; i < numVertices; ++i) {
                if (this.adjMatrix[x][i] != Double.POSITIVE_INFINITY && !visited[i]) {
                    traversalQueue.enqueue(new Integer(i));
                    visited[i] = true;
                }
            }
        }

        return resultList.iterator();

    }
    /**
     * Performs a depth-first search (DFS) starting from a specified vertex.
     *
     * @param startVertex the vertex to start the DFS from
     * @return an iterator over the vertices visited during the DFS traversal
     */
    @Override
    public Iterator<T> iteratorDFS(T startVertex) {
        return iteratorDFS(getIndex(startVertex));
    }

    /**
     * Performs a depth-first search (DFS) starting from a vertex identified by its index.
     *
     * @param startIndex the index of the vertex to start the DFS from
     * @return an iterator over the vertices visited during the DFS traversal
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
        while (!traversalStack.isEmpty())
        {
            x = traversalStack.peek();
            found = false;
            /** Find a vertex adjacent to x that has not been visited
             and push it on the stack */
            for (int i = 0; (i < numVertices) && !found; i++)
            {
                if (this.adjMatrix[x][i] != Double.POSITIVE_INFINITY && !visited[i])
                {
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
     * Computes the shortest path between two vertices and returns an iterator over the path.
     *
     * @param startVertex the starting vertex
     * @param targetVertex the target vertex
     * @return an iterator over the vertices in the shortest path
     */
    @Override
    public Iterator<T> iteratorShortestPath(T startVertex, T targetVertex) {
        int[] antecedent = computeParents(startVertex);

        int startIndex = getIndex(startVertex);
        int targetIndex = getIndex(targetVertex);

        if (antecedent[targetIndex] == -1 && startIndex != targetIndex) {
            return null;
        }

        ArrayUnorderedList<T> shortestPath = buildPath(antecedent, targetIndex);
        return shortestPath.iterator();
    }

    /**
     * Computes the parent vertices for the shortest path calculation.
     *
     * @param startVertex the starting vertex
     * @return an array of parent indices for each vertex
     */
    private int[] computeParents(T startVertex) {
        int startIndex = getIndex(startVertex);
        double[] distances = new double[numVertices];
        boolean[] visited = new boolean[numVertices];
        int[] antecedent = new int[numVertices];

        for (int i = 0; i < numVertices; i++) {
            distances[i] = Double.POSITIVE_INFINITY;
            antecedent[i] = -1;
            visited[i] = false;
        }

        distances[startIndex] = 0.0;

        for (int i = 0; i < numVertices; i++) {
            int current = findMinDistanceVertex(distances, visited);
            if (current == -1) break;

            visited[current] = true;

            for (int neighbor = 0; neighbor < numVertices; neighbor++) {
                double edgeWeight = adjMatrix[current][neighbor];
                if (!visited[neighbor] && edgeWeight != Double.POSITIVE_INFINITY) {
                    double newDistance = distances[current] + edgeWeight;
                    if (newDistance < distances[neighbor]) {
                        distances[neighbor] = newDistance;
                        antecedent[neighbor] = current;
                    }
                }
            }
        }

        return antecedent;
    }

    /**
     * Builds the shortest path using the computed antecedents.
     *
     * @param antecedent the array of parent vertices
     * @param targetIndex the index of the target vertex
     * @return an unordered list representing the shortest path
     */
    private ArrayUnorderedList<T> buildPath(int[] antecedent, int targetIndex) {
        ArrayUnorderedList<T> path = new ArrayUnorderedList<>();
        while (targetIndex != -1) {
            path.addToFront(vertices[targetIndex]);
            targetIndex = antecedent[targetIndex];
        }
        return path;
    }

    /**
     * Finds the vertex with the minimum distance that has not been visited yet.
     *
     * @param distances the array of distances
     * @param visited the array of visited flags
     * @return the index of the vertex with the minimum distance
     */
    private int findMinDistanceVertex(double[] distances, boolean[] visited) {
        int minVertex = -1;
        double minDistance = Double.POSITIVE_INFINITY;

        for (int i = 0; i < distances.length; i++) {
            if (!visited[i] && distances[i] < minDistance) {
                minDistance = distances[i];
                minVertex = i;
            }
        }

        return minVertex;
    }

    /**
     * Checks if the network is empty.
     *
     * @return true if the network has no vertices, false otherwise
     */
    @Override
    public boolean isEmpty() {
        return this.numVertices == 0;
    }

    /**
     * Checks if the network is connected, meaning there is a path between all vertices.
     *
     * @return true if the network is connected, false otherwise
     */
    @Override
    public boolean isConnected() {
        Iterator it = this.iteratorBFS(0);

        int i;
        for(i = 0; it.hasNext(); ++i) {
            it.next();
        }

        return i == this.numVertices;
    }

    /**
     * Returns the number of vertices in the network.
     *
     * @return the number of vertices
     */
    @Override
    public int size() {
        return this.numVertices;
    }


    /**
     * Returns a minimum spanning tree (MST) of the network using Prim's algorithm.
     *
     * @return the MST of the network
     * @throws EmptyCollectionException if the network is empty or disconnected
     */
    public Network mstNetwork() throws EmptyCollectionException {
        int x, y;
        int index;
        double weight;
        int[] edge = new int[2];
        LinkedHeap<Double> minHeap = new LinkedHeap<Double>();
        Network<T> resultGraph = new Network<T>();
        if (isEmpty() || !isConnected())
            return resultGraph;
        resultGraph.adjMatrix = new double[numVertices][numVertices];
        for (int i = 0; i < numVertices; i++)
            for (int j = 0; j < numVertices; j++)
                resultGraph.adjMatrix[i][j] = Double.POSITIVE_INFINITY;
        resultGraph.vertices = (T[])(new Object[numVertices]);
        boolean[] visited = new boolean[numVertices];
        for (int i = 0; i < numVertices; i++)
            visited[i] = false;

        edge[0] = 0;
        resultGraph.vertices[0] = this.vertices[0];
        resultGraph.numVertices++;
        visited[0] = true;
        /** Add all edges, which are adjacent to the starting vertex,
         to the heap */
        for (int i = 0; i < numVertices; i++)
            minHeap.addElement(new Double(adjMatrix[0][i]));
        while ((resultGraph.size() < this.size()) && !minHeap.isEmpty())
        {
            /** Get the edge with the smallest weight that has exactly
             one vertex already in the resultGraph */
            do
            {
                weight = (minHeap.removeMin()).doubleValue();
                edge = getEdgeWithWeightOf(weight, visited);
            } while (!indexIsValid(edge[0]) || !indexIsValid(edge[1]));
            x = edge[0];
            y = edge[1];
            if (!visited[x])
                index = x;
            else
                index = y;
            /** Add the new edge and vertex to the resultGraph */
            resultGraph.vertices[index] = this.vertices[index];
            visited[index] = true;
            resultGraph.numVertices++;
            resultGraph.adjMatrix[x][y] = this.adjMatrix[x][y];
            resultGraph.adjMatrix[y][x] = this.adjMatrix[y][x];
            for (int i = 0; i < numVertices; i++)
            {
                if (!visited[i] && (this.adjMatrix[i][index] <
                        Double.POSITIVE_INFINITY))
                {
                    edge[0] = index;
                    edge[1] = i;
                    minHeap.addElement(new Double(adjMatrix[index][i]));
                }
            }
        }
        return resultGraph;
    }

    /**
     * Gets the edge with a specified weight and valid vertices.
     *
     * @param weight the weight of the edge
     * @param visited the visited flags for vertices
     * @return the edge as an array of two indices
     */
    protected int[] getEdgeWithWeightOf(double weight, boolean[] visited) {
        int[] edge = new int[2];
        for (int i = 0; i < numVertices; i++) {
            for (int j = 0; j < numVertices; j++) {
                if ((adjMatrix[i][j] == weight) && (visited[i] ^ visited[j])) {
                    edge[0] = i;
                    edge[1] = j;
                    return edge;
                }
            }
        }

        /**
         * Will only get to here if a valid edge is not found
         */
        edge[0] = -1;
        edge[1] = -1;
        return edge;
    }

    /**
     * Checks if a given index is valid for the current number of vertices.
     *
     * @param index the index to check
     * @return true if the index is valid, false otherwise
     */
    protected boolean indexIsValid(int index) {
        return ((index < numVertices) && (index >= 0));
    }

    /**
     * Gets the index of a vertex in the network.
     *
     * @param vertex the vertex whose index is needed
     * @return the index of the vertex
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
     * Expands the capacity of the vertex and adjacency matrix arrays.
     */
    private void expandCapacity() {
        T[] newVertex = (T[]) new Object[this.vertices.length * 2];

        for(int i = 0; i < this.numVertices; ++i) {
            newVertex[i] = this.vertices[i];
        }

        this.vertices = newVertex;
        double[][] newAdjMatrix = new double[this.vertices.length][this.vertices.length];

        for(int i = 0; i < this.numVertices; ++i) {
            for(int j = 0; j < this.numVertices; ++j) {
                newAdjMatrix[i][j] = this.adjMatrix[i][j];
            }
        }

        this.adjMatrix = newAdjMatrix;
    }

    /**
     * Returns a string representation of the adjacency matrix and the vertices with their respective connections.
     *
     * @return the string representation of the network
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        sb.append("\n\nAdjacency Matrix:\n");

        sb.append("                ");
        for (int i = 0; i < numVertices; i++) {
            sb.append(String.format("%-20s", vertices[i]));
        }
        sb.append("\n");

        for (int i = 0; i < numVertices; i++) {
            sb.append(String.format("%-20s", vertices[i]));
            for (int j = 0; j < numVertices; j++) {
                if (adjMatrix[i][j] == Double.POSITIVE_INFINITY) {
                    sb.append(String.format("%-20s", "∞"));
                } else {
                    sb.append(String.format("%-20.1f", adjMatrix[i][j]));
                }
            }
            sb.append("\n");
        }

        sb.append("\nVertices e respetivas ligações:\n");
        for (int i = 0; i < numVertices; i++) {
            sb.append(vertices[i]).append(": \n         ");
            for (int j = 0; j < numVertices; j++) {
                if (adjMatrix[i][j] != Double.POSITIVE_INFINITY && i != j) {
                    sb.append(vertices[j]).append(" (peso: ").append(adjMatrix[i][j]).append(") \n         ");
                }
            }
            if (sb.toString().endsWith(", ")) {
                sb.setLength(sb.length() - 2);
            }
            sb.append("\n");
        }

        return sb.toString();
    }
}