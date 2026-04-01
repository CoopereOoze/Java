package ex_4;

import java.util.ArrayList;
import java.util.List;

public class ShapeTest {
    public static void main(String[] args) {
        List<Shape> shapes = new ArrayList<>();
        shapes.add(new Circle("красный", 5));
        shapes.add(new Rectangle("синий", 4, 6));
        shapes.add(new Square("зелёный", 5));
        shapes.add(new Circle("жёлтый", 3));

        System.out.println("Все фигуры:");
        for (Shape s : shapes) {
            s.draw();
            System.out.println("  " + s);
        }

        System.out.println("\nСортировка по площади:");
        shapes.sort(Shape::compareArea);
        for (Shape s : shapes) {
            System.out.println(s);
        }

        System.out.println("\nТолько круги:");
        for (Shape s : shapes) {
            if (s instanceof Circle c) {
                System.out.printf("Круг с радиусом: %.1f%n", c.getRadius());
            }
        }

        double totalArea = shapes.stream().mapToDouble(Shape::area).sum();
        System.out.printf("%nОбщая площадь: %.2f%n", totalArea);
    }
}