// File: main/src/test/java/org/schildawg/game/RoomTest.java
package org.schildawg.game;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class RoomTest {

    @Test
    void testRoomInitialization() {
        Map<String, Room> exits = new HashMap<>();
        List<GameObject> gameObjects = new ArrayList<>();
        Room room = new Room("Living Room", "A cozy living room.", exits, gameObjects);

        assertEquals("Living Room", room.getName(), "Room name should be 'Living Room'");
        assertEquals("A cozy living room.", room.getDescription(), "Room description should match");
        assertTrue(room.getExits().isEmpty(), "Exits should be empty");
        assertTrue(room.getGameObjects().isEmpty(), "Game objects should be empty");
    }

    @Test
    void testAddAndRemoveGameObject() {
        Room room = new Room("Living Room", "A cozy living room.", new HashMap<>(), new ArrayList<>());
        GameObject gameObject = new GameObject("a Sofa");

        room.addGameObject(gameObject);
        assertTrue(room.getGameObjects().contains(gameObject), "Game object should be added");

        room.removeGameObject(gameObject);
        assertFalse(room.getGameObjects().contains(gameObject), "Game object should be removed");
    }

    @Test
    void testSetAndGetExit() {
        Room room1 = new Room("Living Room", "A cozy living room.", new HashMap<>(), new ArrayList<>());
        Room room2 = new Room("Kitchen", "A modern kitchen.", new HashMap<>(), new ArrayList<>());

        room1.setExit("north", room2);
        assertEquals(room2, room1.getExit("north"), "Exit to the north should lead to the kitchen");

        assertNull(room1.getExit("south"), "Exit to the south should be null");
    }
}