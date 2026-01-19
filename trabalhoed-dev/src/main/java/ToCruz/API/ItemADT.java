package ToCruz.API;

/**
 * Defines the contract for an item in a mission simulation.
 */
public interface ItemADT {

    /**
     * Gets the division where the item is located.
     *
     * @return the division of the item
     */
    String getDivision();

    /**
     * Sets the division where the item is located.
     *
     * @param division the new division of the item
     */
    void setDivision(String division);

    /**
     * Gets the type of the item.
     *
     * @return the type of the item
     */
    String getType();

    /**
     * Sets the type of the item.
     *
     * @param type the new type of the item
     */
    void setType(String type);

    /**
     * Gets the type of points the item provides.
     *
     * @return the type of points ("Points Recuperados" or "Points Extras")
     */
    String getTypePoints();

    /**
     * Gets the amount of points the item provides.
     *
     * @return the number of recovered or extra points
     */
    int getPoints();

    /**
     * Returns a string representation of the item.
     *
     * @return a string with the item's details
     */
    String toString();
}
