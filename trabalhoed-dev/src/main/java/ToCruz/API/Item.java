package ToCruz.API;

/**
 * Represents an item in a mission simulation, such as life kits or bulletproof vests.
 * Each item is located in a specific division, has a type, and provides either recovered points or extra points.
 */
public class Item implements ItemADT {
    private String division;
    private final int recoveredPoints;
    private final int extraPoints;
    private String type;

    /**
     * Constructs an item with specified attributes.
     *
     * @param division        the division where the item is located
     * @param recoveredPoints the points to recover (if applicable)
     * @param extraPoints     the extra points provided (if applicable)
     * @param type            the type of the item
     * @throws IllegalArgumentException if both recoveredPoints and extraPoints are greater than zero
     */
    public Item(String division, int recoveredPoints, int extraPoints, String type) {
        this.division = division;
        this.type = type;

        if (recoveredPoints > 0 && extraPoints > 0) {
            throw new IllegalArgumentException("Um item não pode ter ambos os types de pontos ao mesmo tempo.");
        }

        this.recoveredPoints = recoveredPoints;
        this.extraPoints = extraPoints;
    }

    /**
     * Gets the type of points the item provides.
     *
     * @return "Points Recuperados" if the item provides recovered points, or "Points Extras" otherwise
     */
    public String getTypePoints() {
        return recoveredPoints > 0 ? "Points Recuperados" : "Points Extras";
    }

    /**
     * Gets the amount of points the item provides.
     *
     * @return the number of recovered or extra points
     */
    public int getPoints() {
        return recoveredPoints > 0 ? recoveredPoints : extraPoints;
    }

    /**
     * Gets the division where the item is located.
     *
     * @return the division of the item
     */
    public String getDivision() {
        return division;
    }

    /**
     * Sets the division where the item is located.
     *
     * @param division the new division of the item
     */
    public void setDivision(String division) {
        this.division = division;
    }

    /**
     * Gets the type of the item.
     *
     * @return the type of the item
     */
    public String getType() {
        return type;
    }

    /**
     * Sets the type of the item.
     *
     * @param type the new type of the item
     */
    public void setType(String type) {
        this.type = type;
    }

    /**
     * Returns a string representation of the item.
     *
     * @return a string with the item's details
     */
    @Override
    public String toString() {
        return "Itens{" + "division='" + division + '\'' + ", " + getTypePoints() + "=" + getPoints() + ", type='" + type + '\'' + '}';
    }
}
