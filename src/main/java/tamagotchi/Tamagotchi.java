package tamagotchi;

public class Tamagotchi {
    private final int maxEnergy;
    private int energy;
    private int hunger;

    private Tamagotchi (int energy, int hunger) {
        this.maxEnergy = energy;
        this.energy = energy;
        this.hunger = hunger;
    }

    public static Tamagotchi of(int energy, int hunger) {
        return new Tamagotchi(energy, hunger);
    }

    public void progressTime() {
        this.energy = Math.max(this.energy - Constants.ENERGY_PER_TIMESTEP, 0);
        this.hunger += Constants.HUNGER_PER_TIMESTEP;
    }

    public void eat(int nutrition) {
        this.hunger = Math.max(this.hunger - nutrition, 0);
    }

    public void sleep() {
        this.energy = maxEnergy;
    }

    @Override
    public String toString() {

        return "Your tamagotchi:" + "\n" +
                "Energy: " + this.energy + "\n" +
                "Hunger: " + this.hunger + "\n";
    }
}
