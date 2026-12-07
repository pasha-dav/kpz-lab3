package task3;

public class Fighter extends Plane {
    private String group;      // група призначення
    private int missiles;
    private int maxOverload;   // g

    public Fighter() {
        super();
        this.group = "Невідомо";
        this.missiles = 0;
        this.maxOverload = 0;
    }

    public Fighter(String brand, String model, String group) {
        super(brand, model);
        this.group = group;
        this.missiles = 4;
        this.maxOverload = 9;
    }

    public Fighter(String brand, String model, int maxSpeed, int maxAltitude,
                   String group, int missiles, int maxOverload) {
        super(brand, model, maxSpeed, maxAltitude);
        this.group = group;
        this.missiles = missiles;
        this.maxOverload = maxOverload;
    }

    @Override
    public long cost() {
        return super.cost() * 3;
    }

    public void setGroup(String group) {
        this.group = group;
    }

    @Override
    public String show() {
        return super.show() + " [винищувач: група " + group
                + ", ракет " + missiles + ", перевантаження " + maxOverload + "g]";
    }
}