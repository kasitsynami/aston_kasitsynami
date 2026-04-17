package org.example;

public class ArrayExceptionDemo {

    public static void generateException() {
        int[] arr = new int[3];

        try {
            arr[5] = 10; // выход за границы
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Поймана ArrayIndexOutOfBoundsException: " + e.getMessage());
        }
    }
}
