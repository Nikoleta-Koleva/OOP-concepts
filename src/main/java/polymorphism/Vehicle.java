package polymorphism;

public class Vehicle {
    protected String brand;
    protected String model;
    protected int year;

    public Vehicle(String brand, String model, int year) {
        this.brand = brand;
        this.model = model;
        this.year = year;
    }

    public void start() {
        System.out.println("The vehicle is starting.");
    }

    public void stop() {
        System.out.println("The vehicle is stopping.");
    }

    // Method overloading
    public void displayInfo() {
        System.out.println("Displaying vehicle information.");
    }

    public void displayInfo(boolean includeYear) {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);

        if (includeYear) {
            System.out.println("Year: " + year);
        }
    }
}
