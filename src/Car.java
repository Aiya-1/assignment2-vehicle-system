public class Car extends Vehicle {

    private int doors;
    private String fuelType;

    public Car(String brand, int year, int doors, String fuelType) {
        super(brand, year);
        this.doors = doors;
        this.fuelType = fuelType;
    }

    @Override
    public void startEngine() {
        logAction("starting");
        System.out.println("Car engine starts (" + fuelType + ")");
    }

    @Override
    public void stopEngine() {
        System.out.println("Car engine stops");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Doors: " + doors + ", Fuel: " + fuelType);
    }

    public int getAge(int currentYear) {
        return currentYear - year;
    }
}
