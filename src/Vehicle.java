public abstract class Vehicle {

    private String brand;
    protected int year;

    public Vehicle(String brand, int year) {
        if (brand == null || brand.trim().isEmpty()) {
            throw new IllegalArgumentException("Brand cannot be empty");
        }
        if (year <= 0) {
            throw new IllegalArgumentException("Year must be positive");
        }
        this.brand = brand;
        this.year = year;
    }

    public abstract void startEngine();
    public abstract void stopEngine();

    public void displayInfo() {
        System.out.println("Brand: " + brand + ", Year: " + year);
    }

    void logAction(String message) {
        System.out.println("[LOG] " + brand + ": " + message);
    }

    public String getBrand() {
        return brand;
    }

    public int getYear() {
        return year;
    }
}