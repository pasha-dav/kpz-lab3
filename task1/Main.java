package task1;

import java.io.IOException;
import java.util.Random;
import java.util.Scanner;

// Варіант 7: дохід 10 магазинів за кожен місяць року.
// Визначити дохід обраного магазину за обраний квартал.
public class Main {
    private static final int SHOPS = 10;
    private static final int MONTHS = 12;
    private static final String FILE_NAME = "matrix.txt";

    public static void main(String[] args) {
        int[][] data = generate();

        try (MatrixWriter writer = new MatrixWriter(FILE_NAME)) {
            writer.write(data);
        } catch (IOException e) {
            System.out.println("Помилка запису: " + e.getMessage());
            return;
        }

        int[][] matrix;
        try (MatrixReader reader = new MatrixReader(FILE_NAME)) {
            matrix = reader.read();
        } catch (IOException e) {
            System.out.println("Помилка читання: " + e.getMessage());
            return;
        }

        print(matrix);

        Scanner scanner = new Scanner(System.in);
        int shop = readNumber(scanner, "Номер магазину (1-10): ", 1, SHOPS);
        int quarter = readNumber(scanner, "Номер кварталу (1-4): ", 1, 4);

        System.out.println("Дохід магазину " + shop + " за " + quarter + " квартал: "
                + quarterIncome(matrix, shop, quarter));
    }

    private static int[][] generate() {
        Random random = new Random();
        int[][] matrix = new int[SHOPS][MONTHS];
        for (int i = 0; i < SHOPS; i++) {
            for (int j = 0; j < MONTHS; j++) {
                matrix[i][j] = 1000 + random.nextInt(9001); // від 1000 до 10000
            }
        }
        return matrix;
    }

    private static int quarterIncome(int[][] matrix, int shop, int quarter) {
        int start = (quarter - 1) * 3;
        int sum = 0;
        for (int month = start; month < start + 3; month++) {
            sum += matrix[shop - 1][month];
        }
        return sum;
    }

    private static void print(int[][] matrix) {
        System.out.println("Дохід магазинів (рядки - магазини, стовпці - місяці):");
        for (int i = 0; i < matrix.length; i++) {
            System.out.printf("%2d |", i + 1);
            for (int value : matrix[i]) {
                System.out.printf("%6d", value);
            }
            System.out.println();
        }
    }

    private static int readNumber(Scanner scanner, String message, int min, int max) {
        while (true) {
            System.out.print(message);
            try {
                int value = Integer.parseInt(scanner.nextLine().trim());
                if (value >= min && value <= max) {
                    return value;
                }
            } catch (NumberFormatException e) {
                // повторюємо введення
            }
            System.out.println("Введіть число від " + min + " до " + max);
        }
    }
}