import java.util.Arrays;
public class Main {
    public static void main(String[] args) {

        // Task 1
        System.out.println("Task 1");

        int[] allNumbers = new int[3];
        allNumbers[0] = 1;
        allNumbers[1] = 2;
        allNumbers[2] = 3;
        double[] allDecimalNumbers = {1.57, 7.654, 9.986};
        String[] allFruits = new String[]{"Apple", "Banana", "Cherry", "Date"};

        System.out.println("Целочисленный массив:");
        for (int num : allNumbers) {
            System.out.print(num + " ");
        }

        System.out.println("\nДробный массив:");
        for (double dec : allDecimalNumbers) {
            System.out.print(dec + " ");
        }

        System.out.println("\nМассив фруктов:");
        for (String fruit : allFruits) {
            System.out.print(fruit + " ");
        }

        // Task 2
        System.out.println("Task 2");

        // Целочисленный массив
        int[] numbers = {1, 2, 3};

        // Массив дробных чисел
        double[] decimalNumbers = {1.57, 7.654, 9.986};

        // Произвольный массив строк
        String[] fruits = {"Apple", "Banana", "Cherry", "Date"};

        // Печать целочисленного массива
        printArray(numbers);

        // Печать дробного массива
        printArray(decimalNumbers);

        // Печать массива фруктов
        printArray(fruits);
    }

    // Метод для печати целочисленного массива
    public static void printArray(int[] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]);
            if (i < array.length - 1) {
                System.out.print(", "); // Добавляем запятую между элементами
            }
        }
        System.out.println(); // Переход на новую строку
    }

    // Метод для печати дробного массива
    public static void printArray(double[] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]);
            if (i < array.length - 1) {
                System.out.print(", "); // Добавляем запятую между элементами
            }
        }
        System.out.println(); // Переход на новую строку
    }

    // Метод для печати строкового массива
    public static void printArray(String[] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]);
            if (i < array.length - 1) {
                System.out.print(", "); // Добавляем запятую между элементами
            }
        }
        System.out.println(); // Переход на новую строку


        // Task 3
        System.out.println("Task 3");

        // Целочисленный массив
        int[] numbers = {1, 2, 3};

        // Массив дробных чисел
        double[] decimalNumbers = {1.57, 7.654, 9.986};

        // Произвольный массив строк
        String[] fruits = {"Apple", "Banana", "Cherry", "Date"};

        // Печать целочисленного массива в обратном порядке
        printArrayReverse(numbers);

        // Печать дробного массива в обратном порядке
        printArrayReverse(decimalNumbers);

        // Печать массива фруктов в обратном порядке
        printArrayReverse(fruits);
    }

    // Метод для печати целочисленного массива в обратном порядке
    public static void printArrayReverse(int[] array) {
        for (int i = array.length - 1; i >= 0; i--) {
            System.out.print(array[i]);
            if (i > 0) {
                System.out.print(", "); // Добавляем запятую между элементами
            }
        }
        System.out.println(); // Переход на новую строку
    }

    // Метод для печати дробного массива в обратном порядке
    public static void printArrayReverse(double[] array) {
        for (int i = array.length - 1; i >= 0; i--) {
            System.out.print(array[i]);
            if (i > 0) {
                System.out.print(", "); // Добавляем запятую между элементами
            }
        }
        System.out.println(); // Переход на новую строку
    }

    // Метод для печати строкового массива в обратном порядке
    public static void printArrayReverse(String[] array) {
        for (int i = array.length - 1; i >= 0; i--) {
            System.out.print(array[i]);
            if (i > 0) {
                System.out.print(", "); // Добавляем запятую между элементами
            }
        }
        System.out.println(); // Переход на новую строку


        //Task 4
        System.out.println("Task 4");

        // Инициализация целочисленного массива
        int[] numbers = {1, 2, 3, 4, 5, 6, 7, 8, 9};

        // Преобразование нечетных чисел в четные
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] % 2 != 0) { // Проверка на нечетность
                numbers[i] += 1; // Преобразование нечетного числа в четное
            }
        }

        // Вывод преобразованного массива в консоль
        System.out.println(Arrays.toString(numbers));


    }
}