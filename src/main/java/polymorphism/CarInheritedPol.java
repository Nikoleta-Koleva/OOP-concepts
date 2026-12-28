package polymorphism;

public class CarInheritedPol extends Vehicle {
    protected int numberOfDoors;

    // add constructor that takes brand, model, year, and numberOfDoors as parameters
    public CarInheritedPol(String brand, String model, int year, int numberOfDoors) {
        super(brand, model, year);
        this.numberOfDoors = numberOfDoors;
    }

    // Overriding - same method name, same parameters, different implementation
    @Override
    public void start() {
        // call the start() method of the superclass (Vehicle).
        // as output we will see "The vehicle is starting." and then "Car engine is starting."
        super.start();

        System.out.println("Car engine is starting.");
    }
}
