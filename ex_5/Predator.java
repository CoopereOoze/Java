package ex_5;

public abstract class Predator extends Animal {

    public Predator(String name, int age, double weight) {
        super(name, age, weight);
    }

    public void hunt() {
        if (energyLevel >= 20) {
            energyLevel = Math.min(100, energyLevel + 30);
            weight -= 0.5;
            System.out.println(name + " охотился. Энергия: " + energyLevel + ", вес: " + weight);
        } else {
            System.out.println(name + " слишком устал для охоты");
        }
    }
}

