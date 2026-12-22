// Motorcycle is a subclass of Vehicle
public class Motorcycle extends Vehicle {
    private boolean hasSidecar;

    public Motorcycle(String brand, int year, boolean hasSidecar) {
        // call the parent constructor
        super(brand, year);
        this.hasSidecar = hasSidecar;
    }

    // overrides the abstract method from Vehicle
    @Override
    public void startEngine() {
        System.out.println("Motorcycle " + brand + ": engine started");
    }

    @Override
    public void stopEngine() {
        System.out.println("Motorcycle " + brand + ": engine stopped");
    }

    @Override
    public void displayInfo() {
        // print common info first, then own fields
        super.displayInfo();
        System.out.println("Sidecar: " + hasSidecar);
    }
}
