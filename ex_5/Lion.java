package ex_5;

public class Lion extends Predator implements Trainable {

    public Lion(String name, int age, double weight) {
        super(name, age, weight);
    }

    @Override
    public void makeSound() {
        System.out.println(name + " издаёт звук: P-p-p!");
    }

    public void roar() {
        System.out.println(name + " рычит: РРРРР!");
    }

    @Override
    public void train(String command) {
        if (energyLevel >= 30) {
            System.out.println(name + " выполняет команду: " + command);
            energyLevel -= 10;
        } else {
            System.out.println(name + " устал и не хочет тренироваться");
        }
    }

    @Override
    public void listCommands() {
        System.out.println(name + " знает команды: сидеть, лежать, голос, прыжок");
    }
}