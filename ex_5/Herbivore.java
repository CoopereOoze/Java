package ex_5;

public abstract class Herbivore extends Animal {

    public Herbivore(String name, int age, double weight) {
        super(name, age, weight);
    }

    public void graze() {
        energyLevel = Math.min(100, energyLevel + 15);
        weight += 0.3;
        System.out.println(name + " пасётся. Энергия: " + energyLevel + ", вес: " + weight);
    }
}