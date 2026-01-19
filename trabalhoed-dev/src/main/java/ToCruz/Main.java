package ToCruz;

import ToCruz.API.*;
import ToCruz.Estruturas.Exceptions.EmptyCollectionException;
import ToCruz.Estruturas.Network;
import ToCruz.Estruturas.Stack.ArrayStack;
import ToCruz.Menus.Menu;
import ToCruz.Metodos.ImportJson;
import ToCruz.Utils.Map;


import java.io.PrintStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

/**
 * The {@code Main} class serves as the entry point for the application. It initializes
 * the necessary components and starts the main menu, allowing the user to interact with
 * the simulation system.
 */
public class Main {

    /**
     * The main method initializes the player and menu system, setting up the simulation
     * environment. It handles any exceptions related to data structures or encoding.
     *
     * @param args Command-line arguments (not used in this application).
     * @throws EmptyCollectionException If a required data structure is empty during execution.
     * @throws UnsupportedEncodingException If an unsupported encoding is encountered.
     */
    public static void main(String[] args) throws EmptyCollectionException, UnsupportedEncodingException {
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));
        Player player = new Player(new ArrayStack<>());

        Menu menu = new Menu(player);

        menu.InicialMenu();
    }
}




