package org.example;

public class Bowl {
    private int food;

    public Bowl(int food) {
        this.food = food;
    }

    public boolean takeFood(int amount) {
        if (food >= amount) {
            food -= amount;
            return true;
        }
        return false;
    }

    public void addFood(int amount) {
        food += amount;
        System.out.println("Добавили еды: " + amount);
    }

    public void info() {
        System.out.println("В миске осталось: " + food);
    }
}
