// Abstract parent class for all vehicles
public abstract class Vehicle {
    // protected: subclasses can use it directly
    protected String brand;
    // no modifier: visible only inside the package
    int year;
    // private: accessed only through getter and setter
    private Driver driver;

    public Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }

    // each subclass must implement its own version
    public abstract void startEngine();

    public abstract void stopEngine();

    public void displayInfo() {
        System.out.println("Brand: " + brand + ", year: " + year);
    }

    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    public Driver getDriver() {
        return driver;
    }
}
