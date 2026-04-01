package ex_3_1;

public abstract class Vehicle {
    private String brand;
    private String model;
    private int year;
    private double fuelLevel;

    public Vehicle(String brand, String model, int year, double fuelLevel) {
        this.brand = brand;
        this.model = model;
        this.year = year;
        setFuelLevel(fuelLevel);
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public int getYear() {
        return year;
    }

    public double getFuelLevel() {
        return fuelLevel;
    }

    public void setFuelLevel(double fuelLevel) {
        if (fuelLevel >= 0.0 && fuelLevel <= 1.0) {
            this.fuelLevel = fuelLevel;
        } else {
            throw new IllegalArgumentException("Fuel level must be between 0.0 and 1.0");
        }
    }

    public abstract double getFuelConsumption();

    public abstract String getType();

    public double calculateFuelNeeded(double distanceKm) {
        return (getFuelConsumption() / 100.0) * distanceKm;
    }

    public boolean canTravel(double distanceKm, double tankCapacityLiters) {
        double fuelNeeded = calculateFuelNeeded(distanceKm);
        double fuelAvailable = tankCapacityLiters * fuelLevel;
        return fuelAvailable >= fuelNeeded;
    }

    @Override
    public String toString() {
        return String.format("%s %s %s %d (топливо: %.0f%%)",
                getType(), brand, model, year, fuelLevel * 100);
    }
}