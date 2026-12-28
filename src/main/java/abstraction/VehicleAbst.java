package abstraction;

public abstract class VehicleAbst{

    protected String brand;
    protected String model;

    public VehicleAbst(String brand, String model) {
        this.brand = brand;
        this.model = model;
    }

    // Abstract method
    public abstract void start();

    // Regular method
    public void stop() {
        System.out.println("Vehicle is stopping.");
    }

    public void displayInfo() {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
    }
}