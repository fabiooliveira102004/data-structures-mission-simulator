package ToCruz.API;

/**
 * Represents a target in the mission simulation.
 * A target has a division where it is located and a specific type.
 */
public class Target implements TargetADT {
    private String division;
    private String type;

    /**
     * Constructs a Target with the specified division and type.
     *
     * @param division the division where the target is located
     * @param type     the type of the target
     */
    public Target(String division, String type) {
        this.division = division;
        this.type = type;
    }

    /**
     * Gets the division where the target is located.
     *
     * @return the division of the target
     */
    public String getDivision() {
        return division;
    }

    /**
     * Sets the division where the target is located.
     *
     * @param division the new division of the target
     */
    public void setDivision(String division) {
        this.division = division;
    }

    /**
     * Gets the type of the target.
     *
     * @return the type of the target
     */
    public String getType() {
        return type;
    }

    /**
     * Sets the type of the target.
     *
     * @param type the new type of the target
     */
    public void setType(String type) {
        this.type = type;
    }

    /**
     * Returns a string representation of the target.
     *
     * @return a string with the target's details
     */
    @Override
    public String toString() {
        return "Target{" +
                "division='" + division + '\'' +
                ", type='" + type + '\'' +
                '}';
    }
}
