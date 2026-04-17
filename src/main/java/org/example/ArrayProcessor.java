package org.example;

public class ArrayProcessor {

    public static int processArray(String[][] array)
            throws MyArraySizeException, MyArrayDataException {

        // Проверка размера 4x4
        if (array.length != 4) {
            throw new MyArraySizeException("Массив должен быть 4x4");
        }

        for (int i = 0; i < array.length; i++) {
            if (array[i].length != 4) {
                throw new MyArraySizeException("Массив должен быть 4x4");
            }
        }

        int sum = 0;

        // Обход массива
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                try {
                    sum += Integer.parseInt(array[i][j]);
                } catch (NumberFormatException e) {
                    throw new MyArrayDataException(
                            "Ошибка в ячейке [" + i + "][" + j + "]: "
                                    + array[i][j]
                    );
                }
            }
        }

        return sum;
    }
}
