package polymorphism;

public class ElectricCarPol extends Vehicle {
    protected int batteryCapacity;
    protected int batteryLevel;

    // Constructor that uses super().
    public ElectricCarPol(String brand, String model, int year, int batteryCapacity, int batteryLevel) {
        super(brand, model, year);
        this.batteryCapacity = batteryCapacity;
        this.batteryLevel = batteryLevel;
    }

    // chargeBattery() — increases battery level by 10, without exceeding 100.
    public void chargeBattery() {
        while(batteryLevel < 100) {
            batteryLevel += 10;
        }
    }

    // displayElectricCarInfo() — displays inherited vehicle information and battery information.
    public void displayElectricCarInfo() {
        displayInfo();
        System.out.println("Battery Capacity: " + batteryCapacity);
        System.out.println("Battery Level: " + batteryLevel + "%");
    }

    // Overriding - same method name, same parameters, different implementation
    @Override
    public void start() {
        System.out.println("The electric motor is starting silently.");
    }
}
