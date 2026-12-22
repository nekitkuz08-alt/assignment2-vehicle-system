public class Main {
    public static void main(String[] args) {
        // create vehicles
        Car car = new Car("Toyota", 2022, 4, "Petrol");
        Motorcycle moto = new Motorcycle("Ural", 2019, true);
        Truck truck = new Truck("KamAZ", 2020, 15.0, 3);

        // create drivers
        Driver driver1 = new Driver("Aidar", "KZ-100245");
        Driver driver2 = new Driver("Dana", "KZ-200873");

        // driver1 is shared by two vehicles
        car.setDriver(driver1);
        moto.setDriver(driver1);
        truck.setDriver(driver2);

        // one array stores all vehicle types
        Vehicle[] vehicles = {car, moto, truck};

        for (Vehicle v : vehicles) {
            v.startEngine();
            v.displayInfo();
            v.stopEngine();

            // check for null before using the driver
            if (v.getDriver() != null) {
                v.getDriver().displayDriverInfo();
            } else {
                System.out.println("No driver assigned");
            }
            System.out.println();
        }
    }
}
