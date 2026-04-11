package org.example;

public class Main {
    public static void main(String[] args) {

        Dog dog1 = new Dog("Бобик");
        Cat cat1 = new Cat("Мурзик");
        Cat cat2 = new Cat("Барсик");

        dog1.run(150);
        dog1.swim(5);

        cat1.run(100);
        cat1.swim(5);

        System.out.println("\nСоздано животных: " + Animal.animalCount);
        System.out.println("Создано собак: " + Dog.getDogCount());
        System.out.println("Создано котов: " + Cat.getCatCount());

        System.out.println("\n--- Кормление котов ---");

        Cat[] cats = {cat1, cat2};
        Bowl bowl = new Bowl(20);

        for (Cat cat : cats) {
            cat.eat(bowl);
            bowl.info();
        }

        System.out.println("\nСытость котов:");
        for (Cat cat : cats) {
            System.out.println(cat.name + " сытость: " + cat.isFull());
        }

        System.out.println("\nДобавляем еду...");
        bowl.addFood(30);
        bowl.info();
    }
}