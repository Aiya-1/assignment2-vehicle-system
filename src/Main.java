public class Main {
    public static void main(String[] args) {

        Car car = new Car("Lamborghini Veneno", 2013, 2, "Petrol");
        Motorcycle bike = new Motorcycle("Ducati", 2018, false);
        Truck truck = new Truck("Kenworth", 1961, 36, 3);
        Car spare = new Car("Tesla", 2023, 4, "All-electric");   // no driver on purpose

        Driver d1 = new Driver("Ayagul", "270AYA");
        Driver d2 = new Driver("Botagoz", "365BTA");

        car.setDriver(d1);
        bike.setDriver(d2);
        truck.setDriver(d1);

        Vehicle[] vehicles = {car, bike, truck, spare};

        for (Vehicle v : vehicles) {
            if (v == null) {
                continue;
            }
            v.startEngine();
            v.displayInfo();
            v.stopEngine();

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