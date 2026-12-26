package homework;

public class Dog extends Animal {
    private static int dogsCount = 0;

    public Dog(String name) {
        super(name, 500, 10);
        dogsCount++;
    }

    public static int getDogsCount() {
        return dogsCount;
    }
}