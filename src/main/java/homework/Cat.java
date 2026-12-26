package homework;

public class Cat extends Animal {
    private static int catsCount = 0;

    // false — кот голоден, true — сыт
    private boolean satiety = false;

    public Cat(String name) {
        super(name, 200, 0);
        catsCount++;
    }

    @Override
    public void swim(int distance) {
        System.out.println(name + " не умеет плавать.");
    }

    public void eat(Bowl bowl, int portion) {
        if (satiety) {
            System.out.println(name + " уже сыт.");
            return;
        }

        if (portion <= 0) {
            System.out.println(name + " не стал есть.");
            return;
        }

        if (bowl.takeFood(portion)) {
            satiety = true;
            System.out.println(name + " покушал " + portion + " ед. из миски.");
        } else {
            System.out.println(name + " не смог покушать: в миске недостаточно еды ("
                    + bowl.getFoodAmount() + " ед.).");
        }
    }

    public boolean isSatiety() {
        return satiety;
    }

    public static int getCatsCount() {
        return catsCount;
    }
}