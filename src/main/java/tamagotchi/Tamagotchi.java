package tamagotchi;

public class Tamagotchi {
    private final int maxEnergy;
    private int energy;
    private int hunger;
    private Status status;

    private Tamagotchi (int energy, int hunger) {
        this.maxEnergy = energy;
        this.energy = energy;
        this.hunger = hunger;
        this.status = Status.ALIVE;
    }

    public static Tamagotchi of(int energy, int hunger) {
        return new Tamagotchi(energy, hunger);
    }

    public void progressTime() {
        this.energy = Math.max(this.energy - Constants.ENERGY_PER_TIMESTEP, 0);
        this.hunger += Constants.HUNGER_PER_TIMESTEP;

        updateStatus();
    }

    public void eat(int nutrition) {
        if(checkCanPerformAction())
            this.hunger = Math.max(this.hunger - nutrition, 0);
    }

    public void sleep() {
        if(checkCanPerformAction())
            this.energy = maxEnergy;
    }

    public boolean isAlive() {
        return status != Status.DEAD;
    }

    private void updateStatus() {
        if(this.energy <= 0)
            this.status = Status.DEAD;
    }

    private boolean checkCanPerformAction() {
        return isAlive();
    }

    @Override
    public String toString() {

        return "Your tamagotchi:" + "\n" +
                "Energy: " + this.energy + "\n" +
                "Hunger: " + this.hunger + "\n";
    }
}
