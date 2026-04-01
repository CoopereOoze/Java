package ex_5;

import java.util.Optional;

public class Main {
    public static void main(String[] args) {
        Zoo zoo = new Zoo();

        Lion lion = new Lion("Симба", 5, 180);
        Elephant elephant = new Elephant("Дамбо", 10, 3500);

        zoo.addAnimal(lion);
        zoo.addAnimal(elephant);

        zoo.printAllAnimals();

        lion.hunt();
        elephant.graze();

        zoo.makeNoise();

        lion.roar();
        elephant.trumpet();

        System.out.println("\n--- Тренировка льва ---");
        lion.listCommands();
        lion.train("сидеть");
        lion.train("прыжок");

        System.out.println("\n--- Кормление ---");
        zoo.feedAll();

        System.out.println("\n--- Голодные животные ---");
        for (Animal a : zoo.getHungryAnimals()) {
            System.out.println(a.getName() + " голоден! Энергия: " + a.getEnergyLevel());
        }

        System.out.println("\n--- Поиск животного ---");
        Optional<Animal> found = zoo.findAnimal("Симба");
        if (found.isPresent()) {
            System.out.println("Найден: " + found.get().getName());
            found.get().makeSound();
        }

        Optional<Animal> notFound = zoo.findAnimal("Нету");
        if (notFound.isEmpty()) {
            System.out.println("Животное не найдено");
        }

        System.out.println("\n--- Статистика ---");
        zoo.printAllAnimals();
    }
}