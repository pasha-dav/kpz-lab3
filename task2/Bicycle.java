package task2;

public class Bicycle {
    private String brand;
    private String type;
    private String color;
    private int year;
    private int gears;
    private double weight;     // кг
    private double price;      // грн
    private double mileage;    // км

    public Bicycle() {
        this("Невідомо", "міський", "чорний", 2020, 1, 15.0, 5000.0, 0.0);
    }

    public Bicycle(String brand, String type, String color, int year, int gears,
                   double weight, double price, double mileage) {
        this.brand = brand;
        this.type = type;
        this.color = color;
        this.year = year;
        this.gears = gears;
        this.weight = weight;
        this.price = price;
        this.mileage = mileage;
    }

    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }
    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }
    public int getGears() { return gears; }
    public void setGears(int gears) { this.gears = gears; }
    public double getWeight() { return weight; }
    public void setWeight(double weight) { this.weight = weight; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public double getMileage() { return mileage; }
    public void setMileage(double mileage) { this.mileage = mileage; }

    // Проїхати відстань - збільшує пробіг
    public void ride(double distance) {
        if (distance > 0) {
            mileage += distance;
        }
    }

    // Вік велосипеда
    public int getAge(int currentYear) {
        return currentYear - year;
    }

    // Поточна вартість: -10% за кожен рік, але не менше 30% від початкової
    public double currentPrice(int currentYear) {
        double factor = Math.max(0.3, 1 - 0.1 * getAge(currentYear));
        return price * factor;
    }

    // Чи потрібне техобслуговування (пробіг від 1000 км)
    public boolean needsService() {
        return mileage >= 1000;
    }

    public String show() {
        return String.format("Велосипед: %s, тип: %s, колір: %s, рік: %d, передач: %d, "
                        + "вага: %.1f кг, ціна: %.2f грн, пробіг: %.1f км",
                brand, type, color, year, gears, weight, price, mileage);
    }
}