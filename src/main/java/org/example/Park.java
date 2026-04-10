package org.example;

public class Park {

    class Attraction {
        String name;
        String workingHours;
        double price;

        public Attraction(String name, String workingHours, double price) {
            this.name = name;
            this.workingHours = workingHours;
            this.price = price;
        }

        public void printInfo() {
            System.out.println("Аттракцион: " + name);
            System.out.println("Время: " + workingHours);
            System.out.println("Цена: " + price);
            System.out.println("----------------------");
        }
    }
}
