package abstraction;

public class CarAbstImpl extends VehicleAbst{
    public CarAbstImpl(String brand, String model) {
        super(brand, model);
    }

    // If this child class doesn't implement all inherited abstract methods, Java will report a compilation error.
    @Override
    public void start() {
        System.out.println("Car engine is starting.");
    }
}
