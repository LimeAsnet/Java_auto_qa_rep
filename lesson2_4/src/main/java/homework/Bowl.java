package homework;

public class Bowl {
    private int food;

    public Bowl(int food) {
        this.food = Math.max(food, 0);
    }

    public void addFood(int amount) {
        if (amount > 0) {
            food += amount;
        }
    }

    public boolean takeFood(int amount) {
        if (amount <= 0 || food < amount) {
            return false;
        }

        food -= amount;
        return true;
    }

    public int getFoodAmount() {
        return food;
    }
}