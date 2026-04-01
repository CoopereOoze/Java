package ex_5;

public abstract class Animal {
    protected String name;
    protected int age;
    protected double weight;
    protected int energyLevel;

    public Animal(String name, int age, double weight) {
        this.name = name;
        this.age = age;
        this.weight = weight;
        this.energyLevel = 50;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public double getWeight() {
        return weight;
    }

    public int getEnergyLevel() {
        return energyLevel;
    }

    public void eat(int calories) {
        energyLevel = Math.min(100, energyLevel + calories / 10);
        weight += calories / 1000.0;
        System.out.println(name + " поел. Энергия: " + energyLevel);
    }

    public void sleep(int hours) {
        energyLevel = Math.min(100, energyLevel + hours * 10);
        System.out.println(name + " поспал " + hours + " ч. Энергия: " + energyLevel);
    }

    public abstract void makeSound();
}