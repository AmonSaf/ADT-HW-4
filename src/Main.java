import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        VehicleFactory factory = null;

        System.out.println("Выбери транспорт: car / moto / truck / bus");
        String choice = sc.nextLine();

        switch (choice) {
            case "car":
                System.out.print("Марка: ");
                String brand = sc.nextLine();
                System.out.print("Модель: ");
                String model = sc.nextLine();
                System.out.print("Топливо: ");
                String fuel = sc.nextLine();
                factory = new CarFactory(brand, model, fuel);
                break;

            case "moto":
                System.out.print("Тип: ");
                String type = sc.nextLine();
                System.out.print("Объем двигателя: ");
                int vol = sc.nextInt();
                factory = new MotorcycleFactory(type, vol);
                break;

            case "truck":
                System.out.print("Грузоподъемность: ");
                int cap = sc.nextInt();
                System.out.print("Осей: ");
                int ax = sc.nextInt();
                factory = new TruckFactory(cap, ax);
                break;

            case "bus":
                System.out.print("Количество мест: ");
                int seats = sc.nextInt();
                factory = new BusFactory(seats);
                break;
        }

        if (factory != null) {
            IVehicle vehicle = factory.createVehicle();
            vehicle.drive();
            vehicle.refuel();
        }
    }
}
