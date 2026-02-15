public class CarFactory extends VehicleFactory {
    private String brand;
    private String model;
    private String fuel;

    public CarFactory(String brand, String model, String fuel) {
        this.brand = brand;
        this.model = model;
        this.fuel = fuel;
    }

    @Override
    public IVehicle createVehicle() {
        return new Car(brand, model, fuel);
    }
}
