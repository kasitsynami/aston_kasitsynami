package org.example;

public class Cat extends Animal {
    private static int catCount = 0;
    private boolean isFull;

    public Cat(String name) {
        super(name, 200, 0);
        this.isFull = false;
        catCount++;
    }

    public void eat(Bowl bowl) {
        int appetite = 15;

        if (bowl.takeFood(appetite)) {
            isFull = true;
            System.out.println(name + " поел.");
        } else {
            System.out.println(name + " не поел (недостаточно еды).");
        }
    }

    public boolean isFull() {
        return isFull;
    }

    public static int getCatCount() {
        return catCount;
    }
}