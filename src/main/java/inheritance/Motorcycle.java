package inheritance;

public class Motorcycle extends Vehicle {

    // Extends Vehicle.

    // Field: hasSidecar.
    protected boolean hasSidecar;

    // Constructor that uses super().
    public Motorcycle(String brand, String model, int year, boolean hasSidecar) {
        super(brand, model, year);
        this.hasSidecar = hasSidecar;
    }

    // Method: displayMotorcycleInfo().
    public void displayMotorcycleInfo() {
        displayInfo();
        System.out.println("Has Sidecar: " + hasSidecar);
    }
}
