package ex_1;

public class ObjectDescriber {

    public static String describe(Object obj) {
        if (obj == null) {
            return "Это null";
        } else if (obj instanceof Integer i) {
            if (i > 0) {
                return "Положительное число: " + i;
            } else {
                return "Не положительное число: " + i;
            }
        } else if (obj instanceof String s) {
            if (s.isEmpty()) {
                return "Пустая строка";
            } else {
                return "Непустая строка: " + s;
            }
        } else if (obj instanceof Double d) {
            return "Число с плавающей точкой: " + d;
        } else if (obj instanceof int[]) {
            int[] arr = (int[]) obj;
            return "Массив целых чисел длины " + arr.length;
        } else {
            return "Объект типа: " + obj.getClass().getSimpleName();
        }
    }

    public static void main(String[] args) {
        System.out.println(describe(null));
        System.out.println(describe(42));
        System.out.println(describe(-5));
        System.out.println(describe(""));
        System.out.println(describe("Привет"));
        System.out.println(describe(3.14));
        System.out.println(describe(new int[]{1, 2, 3}));
        System.out.println(describe(true));
    }
}