package ToCruz.API;

/**
 * Defines the contract for a connection between two locations.
 */
public interface ConnectionsADT {

    /**
     * Gets the origin of the connection.
     *
     * @return the origin of the connection
     */
    String getOrigin();

    /**
     * Sets the origin of the connection.
     *
     * @param origin the new origin of the connection
     */
    void setOrigin(String origin);

    /**
     * Gets the destination of the connection.
     *
     * @return the destination of the connection
     */
    String getDestination();

    /**
     * Sets the destination of the connection.
     *
     * @param destination the new destination of the connection
     */
    void setDestination(String destination);

    /**
     * Returns a string representation of the connection.
     *
     * @return a string representation of the connection
     */
    String toString();
}
