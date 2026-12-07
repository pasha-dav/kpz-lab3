package task3;

import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("--- Літак ---");
        try (Plane plane = new Plane(text("Марка: "), text("Модель: "),
                     number("Макс. швидкість: "), number("Макс. висота: "));
             Bomber bomber = createBomber();
             Fighter fighter = createFighter()) {

            Plane[] planes = {plane, bomber, fighter};

            System.out.println("\nІнформація про об'єкти:");
            print(planes);

            System.out.println("\n--- Оновлення ---");
            for (Plane p : planes) {
                System.out.println(p.show());
                p.update(number("Нова макс. швидкість: "), number("Нова макс. висота: "));
            }
            bomber.setPilotName(text("Новий пілот бомбардувальника: "));
            fighter.setGroup(text("Нова група винищувача: "));

            System.out.println("\nПісля оновлення:");
            print(planes);
            System.out.println();
        }
    }

    private static Bomber createBomber() {
        System.out.println("--- Бомбардувальник ---");
        return new Bomber(text("Марка: "), text("Модель: "),
                number("Макс. швидкість: "), number("Макс. висота: "),
                text("ПІБ пілота: "), number("Бомбове навантаження: "), number("Екіпаж: "));
    }

    private static Fighter createFighter() {
        System.out.println("--- Винищувач ---");
        return new Fighter(text("Марка: "), text("Модель: "),
                number("Макс. швидкість: "), number("Макс. висота: "),
                text("Група призначення: "), number("Кількість ракет: "), number("Перевантаження (g): "));
    }

    // динамічний поліморфізм: викликається show() та cost() потрібного класу
    private static void print(Plane[] planes) {
        for (Plane p : planes) {
            System.out.println(p.show());
        }
    }

    private static String text(String message) {
        System.out.print(message);
        return scanner.nextLine();
    }

    private static int number(String message) {
        return Integer.parseInt(text(message).trim());
    }
}