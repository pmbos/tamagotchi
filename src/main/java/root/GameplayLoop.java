package root;

import tamagotchi.Tamagotchi;

import java.util.Locale;

public class GameplayLoop {
    private final Tamagotchi tamagotchi;

    private boolean isRunning;

    public GameplayLoop () {
        int energy = 5;
        int hunger = 0;
        this.tamagotchi = Tamagotchi.of(energy, hunger);
    }

    public void run() {
        isRunning = true;

        while(isRunning) {
            printStatus();
            var action = promptUserInput();

            switch (action.toLowerCase(Locale.ROOT)) {
                case "t":
                    stop();
                    IO.println("Bye-bye");
                    break;
                case "f":
                    tamagotchi.eat(2);
                    break;
                case "s":
                    tamagotchi.sleep();
                    break;
                default:
                    IO.println("Invalid action, try again");
                    continue;
            }

            tamagotchi.progressTime();

            if(!tamagotchi.isAlive()) {
                IO.println("Your tamagotchi has become an angel...");
                stop();
            }
        }
    }

    public void stop() {
        isRunning = false;
    }

    private void printStatus() {
        IO.println(tamagotchi);
    }

    private String promptUserInput() {
        return IO.readln("What do you want to do? (F = feed, S = sleep, T = terminate): ");
    }
}
