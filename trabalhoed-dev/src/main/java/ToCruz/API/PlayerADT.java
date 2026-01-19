package ToCruz.API;

import ToCruz.Estruturas.Stack.ArrayStack;

/**
 * Defines the contract for the player in the mission simulation.
 * The player has attributes like name, life, power, and a backpack for carrying items.
 */
public interface PlayerADT {

    /**
     * Gets the name of the player.
     *
     * @return the player's name
     */
    String getname();

    /**
     * Sets the name of the player.
     *
     * @param name the name to set
     */
    void setname(String name);

    /**
     * Gets the player's life points.
     *
     * @return the player's life points
     */
    int getLife();

    /**
     * Sets the player's life points.
     *
     * @param life the life points to set
     */
    void setLife(int life);

    /**
     * Gets the player's power points.
     *
     * @return the player's power points
     */
    int getPower();

    /**
     * Sets the player's power points.
     *
     * @param power the power points to set
     */
    void setPower(int power);

    /**
     * Gets the player's backpack.
     *
     * @return the player's backpack
     */
    ArrayStack<Item> getBackpack();

    /**
     * Sets the player's backpack.
     *
     * @param backpack the backpack to set
     */
    void setBackpack(ArrayStack<Item> backpack);

    /**
     * Returns a string representation of the player.
     *
     * @return a string with the player's details
     */
    String toString();
}
