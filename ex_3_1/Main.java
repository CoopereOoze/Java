package ex_3_1;

public class Main {
    public static void main(String[] args) {
        Car car = new Car("Toyota", "Camry", 2022, 0.6, 4, true);
        System.out.println(car);
        System.out.printf("Расход топлива: %.1f л/100км%n", car.getFuelConsumption());
        System.out.printf("Нужно топлива на 100 км: %.2f л%n", car.calculateFuelNeeded(100));
        car.honk();

        System.out.println();

        Truck truck = new Truck("Volvo", "FH16", 2021, 0.5, 15);
        System.out.println(truck);
        System.out.printf("Расход топлива: %.1f л/100км%n", truck.getFuelConsumption());
        System.out.printf("Может проехать 200 км с баком 500 л? %b%n",
                truck.canTravel(200, 500));

        System.out.println();

        ElectricCar eCar = new ElectricCar("Tesla", "Model 3", 2023, 1.0, 4, true, 0.4, 500);
        System.out.println(eCar);
        System.out.printf("Уровень батареи: %.0f%%%n", eCar.getBatteryLevel() * 100);
        System.out.printf("Запас хода: %.0f км%n", eCar.getRangeKm());
        eCar.charge(2);
        System.out.printf("После зарядки 2 часа: %.0f%%%n", eCar.getBatteryLevel() * 100);
        System.out.printf("Запас хода после зарядки: %.0f км%n", eCar.getRangeKm());
    }
}
