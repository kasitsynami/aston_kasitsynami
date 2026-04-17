package org.example;

/public class Main {
    public static void main(String[] args) {

        String[][] array = {
                {"1", "2", "3", "4"},
                {"5", "6", "7", "8"},
                {"9", "10", "11", "12"},
                {"13", "14", "15", "16"}
        };

        // пример с ошибкой данных (раскомментируй для проверки)
        // array[1][2] = "abc";

        // пример с ошибкой размера
        // String[][] badArray = new String[3][4];

        try {
            int result = ArrayProcessor.processArray(array);
            System.out.println("Сумма: " + result);

        } catch (MyArraySizeException e) {
            System.out.println("Ошибка размера: " + e.getMessage());

        } catch (MyArrayDataException e) {
            System.out.println("Ошибка данных: " + e.getMessage());
        }

        // Демонстрация ArrayIndexOutOfBoundsException
        ArrayExceptionDemo.generateException();
    }
}