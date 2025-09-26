package org.schildawg.world;

import org.schildawg.game.GameObject;
import org.schildawg.game.Room;
import org.schildawg.utils.Console;

import java.util.ArrayList;
import java.util.Map;

public class MainRoom extends Room {
    public MainRoom() {
        super("Nice", "A really nice room", Map.of(), new ArrayList<>());
    }
    public void display() {
        Console.writeLn("""
                [cyan]
                    ___  __                                     __
                   / _ \\/ /__ ___ _____ ________  __ _____  ___/ /
                  / ___/ / _ `/ // / _ `/ __/ _ \\/ // / _ \\/ _  /\s
                 /_/  /_/\\_,_/\\_, /\\_, /_/  \\___/\\_,_/_//_/\\_,_/ \s
                             /___//___/                          \s [reset]
                """);

        if (!gameObjects.isEmpty()) {
            String objects = String.join(", ", gameObjects.stream()
                .map(GameObject::getDescription)
                .toArray(String[]::new));
            Console.writeLn("You can see " + objects + ".");
            Console.writeLn("");
        }
    }
}
