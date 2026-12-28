package abstraction;

public class MotorcycleAbstImpl extends VehicleAbst{
    public MotorcycleAbstImpl(String brand, String model) {
        super(brand, model);
    }

    // If this child class doesn't implement all inherited abstract methods, Java will report a compilation error.
    @Override
    public void start() {
        System.out.println("Motorcycle engine is starting.");
    }

}
