public class Main {
    public static void main(String[] args) {

        Car car = new Car("Lamborghini Veneno", 2013, 2, "Petrol");
        Motorcycle motorcycle = new Motorcycle("Ducati", 2018, false);
        Truck truck = new Truck("Kenworth", 1961, 36, 3);

        Driver d1 = new Driver("Ayagul", "270AYA");
        Driver d2 = new Driver("Botagoz", "365BTA");
        Driver d3 = new Driver("Aidana", "676DON")

        car.setDriver(d1);
        motorcycle.setDriver(d2);
        truck.setDriver(d3);

        Vehicle[] vehicles = {car, motorcycle, truck};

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