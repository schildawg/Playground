package org.schildawg.game;

import lombok.Data;
import lombok.AllArgsConstructor;
import org.schildawg.utils.Console;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Represents a room in the game, containing a name, description, exits to other rooms,
 * and a list of game objects.
 */
@Data
@AllArgsConstructor
public class Room {
    protected final String name;
    protected final String description;
    protected final Map<String, Room> exits; // Maps directions (e.g., "north") to other rooms
    protected final List<GameObject> gameObjects;

    /**
     * Adds a game object to the room.
     *
     * @param gameObject The game object to add.
     */
    public void addGameObject(GameObject gameObject) {
        gameObjects.add(gameObject);
    }

    /**
     * Removes a game object from the room.
     *
     * @param gameObject The game object to remove.
     */
    public void removeGameObject(GameObject gameObject) {
        gameObjects.remove(gameObject);
    }

    /**
     * Gets the room linked to the specified direction.
     *
     * @param direction The direction of the exit (e.g., "north").
     * @return The room linked to the specified direction, or {@code null} if no exit exists.
     */
    public Room getExit(String direction) {
        return exits.get(direction);
    }

    /**
     * Sets an exit linking a direction to another room.
     *
     * @param direction The direction of the exit (e.g., "north").
     * @param room      The room to link to the specified direction.
     */
    public void setExit(String direction, Room room) {
        exits.put(direction, room);
    }

    /**
     * Displays the room's description, game objects, and exits.
     */
    public void display() {
        Console.writeLn(description);

        if (!gameObjects.isEmpty()) {
            String objects = String.join(", ", gameObjects.stream()
                .map(Object::toString)
                .toArray(String[]::new));
            Console.writeLn("You can see: " + objects);
        }

        if (!exits.isEmpty()) {
            String directions = String.join(", ", exits.keySet());
            Console.writeLn("Exits: " + directions);
        }
    }
}