package root;

import tamagotchi.Tamagotchi;

import java.util.concurrent.TimeUnit;

public class Main {
    static void main() {
        IO.println("Tamagotchi!");
        var gameplayLoop = new GameplayLoop();

        try {
            gameplayLoop.run();
        } catch (Exception e) {
            IO.println("Error encountered, terminating...");
        }

    }
}
