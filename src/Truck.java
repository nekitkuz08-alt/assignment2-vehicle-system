// Truck is a subclass of Vehicle
public class Truck extends Vehicle {
    private double capacity;
    private int numAxles;

    public Truck(String brand, int year, double capacity, int numAxles) {
        // call the parent constructor
        super(brand, year);
        this.capacity = capacity;
        this.numAxles = numAxles;
    }

    // overrides the abstract method from Vehicle
    @Override
    public void startEngine() {
        System.out.println("Truck " + brand + ": engine started");
    }

    @Override
    public void stopEngine() {
        System.out.println("Truck " + brand + ": engine stopped");
    }

    @Override
    public void displayInfo() {
        // print common info first, then own fields
        super.displayInfo();
        System.out.println("Capacity: " + capacity + " t, axles: " + numAxles);
    }
}
