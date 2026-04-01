package ex_5;

public class Elephant extends Herbivore {

    public Elephant(String name, int age, double weight) {
        super(name, age, weight);
    }

    @Override
    public void makeSound() {
        System.out.println(name + " издаёт звук: Tyyyyt!");
    }

    public void trumpet() {
        System.out.println(name + " трубит: ТУ-РУ-РУ!");
    }
}