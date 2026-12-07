package task2;

import java.time.Year;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Bicycle bike = new Bicycle();

        System.out.print("Марка: ");
        bike.setBrand(scanner.nextLine());
        System.out.print("Тип: ");
        bike.setType(scanner.nextLine());
        System.out.print("Колір: ");
        bike.setColor(scanner.nextLine());
        System.out.print("Рік випуску: ");
        bike.setYear(Integer.parseInt(scanner.nextLine().trim()));
        System.out.print("Кількість передач: ");
        bike.setGears(Integer.parseInt(scanner.nextLine().trim()));
        System.out.print("Вага (кг): ");
        bike.setWeight(readDouble(scanner));
        System.out.print("Ціна (грн): ");
        bike.setPrice(readDouble(scanner));
        System.out.print("Пробіг (км): ");
        bike.setMileage(readDouble(scanner));

        int currentYear = Year.now().getValue();
        System.out.println(bike.show());
        System.out.println("Вік: " + bike.getAge(currentYear) + " р.");
        System.out.printf("Поточна вартість: %.2f грн%n", bike.currentPrice(currentYear));

        System.out.print("Скільки кілометрів проїхати? ");
        bike.ride(readDouble(scanner));
        System.out.println(bike.show());
        System.out.println("Потрібне ТО: " + (bike.needsService() ? "так" : "ні"));
    }

    private static double readDouble(Scanner scanner) {
        return Double.parseDouble(scanner.nextLine().trim().replace(',', '.'));
    }
}