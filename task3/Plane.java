package task3;

// У Java немає деструкторів, тому використано AutoCloseable:
// метод close() викликається автоматично в кінці try-with-resources
public class Plane implements AutoCloseable {
    private String brand;
    private String model;
    private int maxSpeed;      // км/год
    private int maxAltitude;   // м

    // конструктор за замовчуванням
    public Plane() {
        this("Невідомо", "Невідомо", 0, 0);
    }

    // перевантажений конструктор
    public Plane(String brand, String model) {
        this(brand, model, 900, 10000);
    }

    // конструктор ініціалізації
    public Plane(String brand, String model, int maxSpeed, int maxAltitude) {
        this.brand = brand;
        this.model = model;
        this.maxSpeed = maxSpeed;
        this.maxAltitude = maxAltitude;
    }

    public long cost() {
        return maxSpeed * 1000L + maxAltitude * 100L;
    }

    public void update(int maxSpeed, int maxAltitude) {
        this.maxSpeed = maxSpeed;
        this.maxAltitude = maxAltitude;
    }

    public String show() {
        return "Літак: марка " + brand + ", модель " + model
                + ", макс. швидкість " + maxSpeed + " км/год"
                + ", макс. висота " + maxAltitude + " м"
                + ", вартість " + cost();
    }

    @Override
    public void close() {
        System.out.println("Лабораторна робота виконана студентом 2 курсу Даведюк Павло");
    }
}