package constructor;

public class Car {
    // Private attributes
    public String brand;
    public String model;
    public String color;

    // Parameterized constructor
    public Car(String brand, String model, String color) {
        this.brand = brand;
        this.model = model;
        this.color = color;
    }

    /* Non-parameterized constructor
    public Car() {
        model = "Unknown";
    }
    */

    // No-argument constructor
    public Car() {
        this("Unknown", "Unknown", "Unknown");
    }

    // Start method
    public void start() {
        System.out.println("The engine is starting" + " for the " + brand + " " + model + ".");
    }

    // Stop method
    public void stop() {
        System.out.println("The engine is stopping" + " for the " + brand + " " + model + ".");
    }

}