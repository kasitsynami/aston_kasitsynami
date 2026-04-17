package org.example;

public class MainPhoneBook {
    public static void main(String[] args) {

        PhoneBook pb = new PhoneBook();

        pb.add("Иванов", "123");
        pb.add("Иванов", "456");
        pb.add("Петров", "999");

        System.out.println(pb.get("Иванов"));
        System.out.println(pb.get("Петров"));
    }
}
