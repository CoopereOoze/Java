package ex_3_1;

public class ElectricCar extends Car implements Electric {
    private double batteryLevel;
    private double maxRangeKm;

    public ElectricCar(String brand, String model, int year, double fuelLevel,
                       int doors, boolean automatic, double batteryLevel, double maxRangeKm) {
        super(brand, model, year, fuelLevel, doors, automatic);
        this.batteryLevel = Math.max(0.0, Math.min(1.0, batteryLevel));
        this.maxRangeKm = maxRangeKm;
    }

    @Override
    public double getFuelConsumption() {
        return 0;
    }

    @Override
    public String getType() {
        return "Электромобиль";
    }

    @Override
    public double getBatteryLevel() {
        return batteryLevel;
    }

    @Override
    public double getRangeKm() {
        return maxRangeKm * batteryLevel;
    }

    @Override
    public void charge(double hours) {
        batteryLevel = Math.min(1.0, batteryLevel + (hours * 0.2));
    }
}