package org.schildawg.game;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents the current state of the game, including the current room
 * and the player's inventory of game objects.
 */
@Data
public class GameState {
    private Room currentRoom;
    private final List<GameObject> inventory = new ArrayList<>();

    /**
     * Adds a game object to the player's inventory.
     *
     * @param gameObject The game object to add.
     */
    public void addToInventory(GameObject gameObject) {
        inventory.add(gameObject);
    }

    /**
     * Removes a game object from the player's inventory.
     *
     * @param gameObject The game object to remove.
     */
    public void removeFromInventory(GameObject gameObject) {
        inventory.remove(gameObject);
    }

    public GameObject findObject(String input) {
        // Search in current room
        for (var obj : getCurrentRoom().getGameObjects()) {
            if (obj.matches(input, new String[]{})) {
                return obj;
            }
        }

        // Search inventory
        for (var obj : getInventory()) {
            if (obj.matches(input, new String[]{})) {
                return obj;
            }
        }
        return new GameObject("Nothing");
    }
}