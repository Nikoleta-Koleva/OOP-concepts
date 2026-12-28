package polymorphism;

public class MotorcyclePol extends Vehicle {
    private boolean hasSidecar;

    public MotorcyclePol(String brand, String model, int year,
                         boolean hasSidecar) {

        super(brand, model, year);
        this.hasSidecar = hasSidecar;
    }

    // Overriding - same method name, same parameters, different implementation
    @Override
    public void start() {
        System.out.println("The motorcycle engine is starting.");
    }
}
