package task3;

public class Bomber extends Plane {
    private String pilotName;
    private int bombLoad;      // кг
    private int crewSize;

    public Bomber() {
        super();
        this.pilotName = "Невідомо";
        this.bombLoad = 0;
        this.crewSize = 1;
    }

    public Bomber(String brand, String model, String pilotName) {
        super(brand, model);
        this.pilotName = pilotName;
        this.bombLoad = 0;
        this.crewSize = 2;
    }

    public Bomber(String brand, String model, int maxSpeed, int maxAltitude,
                  String pilotName, int bombLoad, int crewSize) {
        super(brand, model, maxSpeed, maxAltitude);
        this.pilotName = pilotName;
        this.bombLoad = bombLoad;
        this.crewSize = crewSize;
    }

    @Override
    public long cost() {
        return super.cost() * 2;
    }

    public void setPilotName(String pilotName) {
        this.pilotName = pilotName;
    }

    @Override
    public String show() {
        return super.show() + " [бомбардувальник: пілот " + pilotName
                + ", бомбове навантаження " + bombLoad + " кг, екіпаж " + crewSize + "]";
    }
}