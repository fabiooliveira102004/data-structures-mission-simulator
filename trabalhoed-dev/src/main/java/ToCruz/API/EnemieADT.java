package ToCruz.API;

/**
 * Defines the contract for an enemy in a mission simulation.
 */
public interface EnemieADT {

    /**
     * Gets the name of the enemy.
     *
     * @return the name of the enemy
     */
    String getName();

    /**
     * Sets the name of the enemy.
     *
     * @param name the new name of the enemy
     */
    void setName(String name);

    /**
     * Gets the attack power of the enemy.
     *
     * @return the attack power of the enemy
     */
    int getPower();

    /**
     * Sets the attack power of the enemy.
     *
     * @param power the new attack power of the enemy
     */
    void setPower(int power);

    /**
     * Gets the life points of the enemy.
     *
     * @return the life points of the enemy
     */
    int getLife();

    /**
     * Sets the life points of the enemy.
     *
     * @param life the new life points of the enemy
     */
    void setLife(int life);

    /**
     * Reduces the life points of the enemy by a specified amount of damage.
     *
     * @param damage the amount of damage to apply
     */
    void receiveDamage(int damage);

    /**
     * Returns a string representation of the enemy.
     *
     * @return a string with the enemy's details
     */
    String toString();
}
