package org.example;

public class Main {
    public static void main(String[] args) {

        // --- ТОВАРЫ ---
        Product[] productsArray = new Product[5];

        productsArray[0] = new Product("Samsung S25 Ultra", "01.02.2025",
                "Samsung Corp.", "Korea", 5599, true);

        productsArray[1] = new Product("iPhone 16 Pro", "10.01.2025",
                "Apple Inc.", "USA", 6299, false);

        productsArray[2] = new Product("Xiaomi 15", "15.03.2025",
                "Xiaomi", "China", 3999, true);

        productsArray[3] = new Product("Google Pixel 9", "20.02.2025",
                "Google", "USA", 4999, false);

        productsArray[4] = new Product("OnePlus 13", "05.03.2025",
                "OnePlus", "China", 4599, true);

        for (Product p : productsArray) {
            p.printInfo();
        }

        // --- ПАРК ---
        Park park = new Park();

        Park.Attraction a1 = park.new Attraction("Американские горки", "10:00-20:00", 15);
        Park.Attraction a2 = park.new Attraction("Колесо обозрения", "09:00-22:00", 10);

        a1.printInfo();
        a2.printInfo();
    }
}