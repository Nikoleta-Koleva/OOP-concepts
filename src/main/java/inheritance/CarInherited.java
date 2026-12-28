package inheritance;

public class CarInherited extends Vehicle {
    // Extends Vehicle.

    // Field: numberOfDoors.
    protected int numberOfDoors;

    // Constructor that uses super().
    public CarInherited(String brand, String model, int year, int numberOfDoors) {
        super(brand, model, year);
        this.numberOfDoors = numberOfDoors;
    }

    // Method: displayCarInfo().
    public void displayCarInfo() {
        displayInfo();
        System.out.println("Number of Doors: " + numberOfDoors);
    }

}
