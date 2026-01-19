package ToCruz.API;

/**
 * Represents a connection between two locations in a building.
 */
public class Connections implements ConnectionsADT {
    private String origin;
    private String destination;

    /**
     * Constructs a new Connection with the specified origin and destination.
     *
     * @param origin      the starting location of the connection
     * @param destination the ending location of the connection
     */
    public Connections(String origin, String destination) {
        this.origin = origin;
        this.destination = destination;
    }

    /**
     * Gets the origin of the connection.
     *
     * @return the origin of the connection
     */
    public String getOrigin() {
        return origin;
    }

    /**
     * Sets the origin of the connection.
     *
     * @param origin the new origin of the connection
     */
    public void setOrigin(String origin) {
        this.origin = origin;
    }

    /**
     * Gets the destination of the connection.
     *
     * @return the destination of the connection
     */
    public String getDestination() {
        return destination;
    }

    /**
     * Sets the destination of the connection.
     *
     * @param destination the new destination of the connection
     */
    public void setDestination(String destination) {
        this.destination = destination;
    }

    /**
     * Returns a string representation of the connection.
     *
     * @return a string in the format "origin='value', destination='value'"
     */
    @Override
    public String toString() {
        return "origin='" + origin + '\'' + ", destination='" + destination + '\'';
    }
}
