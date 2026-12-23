public class Main {
    public static void main(String[] args) {
        Car c = new Car("Toyota", 2022, 4, "Petrol");
        c.startEngine();
        c.displayInfo();
        c.stopEngine();
    }
}