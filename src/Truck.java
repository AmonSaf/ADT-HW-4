public class Truck implements IVehicle {
    private int loadCapacity;
    private int axles;

    public Truck(int loadCapacity, int axles) {
        this.loadCapacity = loadCapacity;
        this.axles = axles;
    }

    @Override
    public void drive() {
        System.out.println("Грузовик везет " + loadCapacity + " тонн.");
    }

    @Override
    public void refuel() {
        System.out.println("Грузовик заправляется. Осей: " + axles);
    }
}
