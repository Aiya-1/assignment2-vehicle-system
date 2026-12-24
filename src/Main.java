public class Main {
    public static void main(String[] args) {

        Car car = new Car("Toyota", 2022, 4, "Petrol");
        Motorcycle bike = new Motorcycle("Yamaha", 2020, false);
        Truck truck = new Truck("Volvo", 2019, 12.5, 3);
        Car spare = new Car("Honda", 2021, 2, "Hybrid");   // no driver on purpose

        Driver d1 = new Driver("Aigerim", "KZ-1001");
        Driver d2 = new Driver("Timur", "KZ-2002");

        car.setDriver(d1);
        bike.setDriver(d2);
        truck.setDriver(d1);

        // 4. Array of the parent type holding different child objects
        Vehicle[] vehicles = {car, bike, truck, spare};

        // 5. Loop through the array
        for (Vehicle v : vehicles) {
            if (v == null) {
                continue;                          // safe handling of null
            }
            v.startEngine();
            v.displayInfo();
            v.stopEngine();

            // 6. Driver information, with a null check
            Driver d = v.getDriver();
            if (d != null) {
                d.displayDriverInfo();
            } else {
                System.out.println("No driver assigned");
            }
            System.out.println("-----");
        }
    }
}