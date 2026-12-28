package abstraction;

public class ElectricCarImpl extends VehicleAbst implements Rechargeable {

    private int batteryLevel;

    public ElectricCarImpl(String brand, String model, int batteryLevel) {
        super(brand, model);
        this.batteryLevel = batteryLevel;
    }

    @Override
    public void start() {
        System.out.println("Electric motor is starting silently.");
    }

    @Override
    public void chargeBattery() {
        batteryLevel = Math.min(batteryLevel + 10, 100);

        System.out.println("Battery level: " + batteryLevel + "%");
    }
}
