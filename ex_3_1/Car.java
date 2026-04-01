package ex_3_1;

public class Car extends Vehicle {
    private int doors;
    private boolean automatic;

    public Car(String brand, String model, int year, double fuelLevel, int doors, boolean automatic) {
        super(brand, model, year, fuelLevel);
        this.doors = doors;
        this.automatic = automatic;
    }

    public int getDoors() {
        return doors;
    }

    public boolean isAutomatic() {
        return automatic;
    }

    @Override
    public double getFuelConsumption() {
        return automatic ? 9.5 : 8.0;
    }

    @Override
    public String getType() {
        return "Легковой автомобиль";
    }

    public void honk() {
        System.out.println("Beep-beep!");
    }
}