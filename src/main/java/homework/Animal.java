package homework;

public abstract class Animal {
    private static int animalsCount = 0;

    protected final String name;
    protected final int maxRun;
    protected final int maxSwim;

    protected Animal(String name, int maxRun, int maxSwim) {
        this.name = name;
        this.maxRun = maxRun;
        this.maxSwim = maxSwim;
        animalsCount++;
    }

    public void run(int distance) {
        if (distance <= maxRun) {
            System.out.println(name + " пробежал " + distance + " м.");
        } else {
            System.out.println(name + " не смог пробежать " + distance
                    + " м. (максимум " + maxRun + " м.)");
        }
    }

    public void swim(int distance) {
        if (distance <= maxSwim) {
            System.out.println(name + " проплыл " + distance + " м.");
        } else {
            System.out.println(name + " не смог проплыть " + distance
                    + " м. (максимум " + maxSwim + " м.)");
        }
    }

    public String getName() {
        return name;
    }

    public static int getAnimalsCount() {
        return animalsCount;
    }
}
