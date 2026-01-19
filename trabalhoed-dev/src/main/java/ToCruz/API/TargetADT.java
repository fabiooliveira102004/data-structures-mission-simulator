package ToCruz.API;

/**
 * Defines the contract for a target in the mission simulation.
 */
public interface TargetADT {

    /**
     * Gets the division where the target is located.
     *
     * @return the division of the target
     */
    String getDivision();

    /**
     * Sets the division where the target is located.
     *
     * @param division the new division of the target
     */
    void setDivision(String division);

    /**
     * Gets the type of the target.
     *
     * @return the type of the target
     */
    String getType();

    /**
     * Sets the type of the target.
     *
     * @param type the new type of the target
     */
    void setType(String type);

    /**
     * Returns a string representation of the target.
     *
     * @return a string with the target's details
     */
    String toString();
}
