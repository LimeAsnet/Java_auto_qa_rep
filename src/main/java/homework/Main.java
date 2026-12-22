package homework;


import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Main m = new Main();

        System.out.println("Решение задания 1");
        m.printThreeWords();

        System.out.println("Решение задания 2. Проверяем знак суммы двух чисел  int a = 10 и b = -20");
        m.checkSumSign();

        System.out.println("Решение задания 3. Выводим цвет в зависимости от значения. Проверяем на значении value = 1");
        m.printColor();

        System.out.println("Решение задания 4. Сравниваем два числа int a = 10 и b = -20");
        m.compareNumbers();

        System.out.println("Решение задания 5. Проверяем сумму двух чисел 11 и 9.");
        System.out.println(m.checkSummTwoNum(11,9));

        System.out.println("Решение задания 6. Определяем является ли значение -3 положительным или отрицательным");
        m.checkNumSign(-3);

        System.out.println("Решение задания 7. Определяем является ли число 9 отрицательным");
        System.out.println(m.isNegativeNum(9));

        System.out.println("Решение задания 8. Выводим текст \"Выведи меня\" 5 раз");
        m.printLineByCount("Выведи меня", 5);

        System.out.println("Решение задания 9. Определяем на значениях 404, 1900 и 2024 являются ли эти года высокосными или нет");
        System.out.println(m.isLeapYear(404));
        System.out.println(m.isLeapYear(1900));
        System.out.println(m.isLeapYear(2024));

        System.out.println("Решение задания 10. Заменяем значение элемента массива на 0 и 1 исходя из исходного значения элемента");
        m.replaceDataInArr();

        System.out.println("Решение задания 11. Выводим заполнный массив");
        m.fillArrData();

        System.out.println("Решение задания 12. Обрабатываем значения элеметов массива по условию");
        m.processArrData();

        System.out.println("Решение задания 13. Заполняем двоичный массив матрицу нулями, а далее заполняем его диагоняли значением 1");
        m.fillMatrixData();

        System.out.println("Решение задания 14. Заполняем массив одинаковыми значениями");
        System.out.println("Массив длинной 5 заполнен значением 15 \n"+ Arrays.toString(m.getArrWithValue(5,15)));

    }
    //1.
    private void printThreeWords(){
        //Вариат 1
        /*
        System.out.println("Orange");
        System.out.println("Banana");
        System.out.println("Apple");
        */
        //Вариант 2
        System.out.print("Orange\nBanana\nApple\n");

    }
    //2.
    private void checkSumSign(){
        int a = 10;
        int b = -20;

        int sum = a + b;

        if (sum >= 0) {
            System.out.println("Сумма положительная");
        }
        else {
            System.out.println("Сумма отрицательная");
        }
    }
    //3.
    private void printColor() {
        int value = 1;

        if (value <= 0) {
            System.out.println("Красный");
        } else if (value <= 100) {
            System.out.println("Желтый");
        } else {
            System.out.println("Зеленый");
        }
    }
    //4.
    private void compareNumbers() {
        int a = 10;
        int b = -20;

        System.out.println(a >= b ? "a >= b" : "a >= b");
    }
    //5.
    private boolean checkSummTwoNum(int a, int b) {
        int sum = a+b;

        return sum >= 10 && sum <= 20 ? true : false;
    }
    //6.
    private void checkNumSign(int x){
        System.out.println(x >= 0 ? "Положительное число" : "Отрицательное число");
    }
    //7.
    private boolean isNegativeNum(int x){
        boolean result = true;

        if (x >= 0) {
            result = false;
        }

        return result;
    }
    //8.
    private void printLineByCount(String line, int printCount){
        //int countToPrintLine = printCount; //счетчик для второго способа, повтороно вывести текст

        if (printCount <= 0 || line.isEmpty()) {
            return;
        }

        //1 способ, просто использую обычный цикл
        while (printCount > 0){

            System.out.println(line);

            printCount--;
        }
        //2  использую метод строки
        /*
        line+="\n";

        System.out.println(line.repeat(countToPrintLine));
         */
    }
    //9.
    private boolean isLeapYear(int year){
        //Реализовал без использования стандартного метода  Year.isLeap(1990), но правильнее использовать его
        boolean result = false;

        if (year > 0 && ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0))){
            result = true;
        }

        return result;
    }
    //10.
    private void replaceDataInArr(){
        int[] arr = {1, 1, 0, 0, 1, 0, 1, 1, 0, 0};
        System.out.println("Исходный массив "+ Arrays.toString(arr));

        for (int i = 0; i < arr.length; i++) {
            arr[i] = arr[i] == 1 ? 0 : 1;
        }

        System.out.println("Массив после изменения "+Arrays.toString(arr));
    }
    //11.
    private void fillArrData() {
        int[] arr = new int[100];

        for (int i = 0; i < arr.length; i++) {
            arr[i] = i+1;
        }

        System.out.println("Массив заполенный значениями от 1 до 100 "+Arrays.toString(arr));
    }
    //12.
    private void processArrData(){
        int[] arr = {1, 5, 3, 2, 11, 4, 5, 2, 4, 8, 9, 1};
        System.out.println("Исходный массив "+ Arrays.toString(arr));

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < 6){
                arr[i] *= 2;
            }
        }

        System.out.println("Массив после изменения "+Arrays.toString(arr));
    }
    //13.
    private void fillMatrixData() {
        int[][] matrix = new int[10][10];
        System.out.println("Исходный массив");
        this.printMatrix(matrix);

        for (int i = 0; i < matrix.length; i++) {
            matrix[i][i] = 1;
            matrix[matrix.length-i-1][i] = 1;
        }

        System.out.println("Массив диагонали которого заполнены значением 1");
        this.printMatrix(matrix);

    }
    //Отдельный метод для вывода двумерного массива в консоль
    private void printMatrix(int[][] matrix) {

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();   // перевод строки после каждой строки матрицы
        }
    }
    //14.
    private int[] getArrWithValue(int len, int initialValue){
        int[] arr = new int[len];

        Arrays.fill(arr, initialValue);
        /*
        //Второй способ заполнения, просто в цикле
        for (int i = 0; i < arr.length; i++) {
            arr[i] = initialValue;
            }
         */
        return arr;
    }

}