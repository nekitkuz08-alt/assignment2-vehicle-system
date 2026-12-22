// Car is a subclass of Vehicle
public class Car extends Vehicle {
    private int doors;
    private String fuelType;

    public Car(String brand, int year, int doors, String fuelType) {
        // call the parent constructor
        super(brand, year);
        this.doors = doors;
        this.fuelType = fuelType;
    }

    // overrides the abstract method from Vehicle
    @Override
    public void startEngine() {
        System.out.println("Car " + brand + ": engine started");
    }

    @Override
    public void stopEngine() {
        System.out.println("Car " + brand + ": engine stopped");
    }

    @Override
    public void displayInfo() {
        // print common info first, then own fields
        super.displayInfo();
        System.out.println("Doors: " + doors + ", fuel: " + fuelType);
    }
}
