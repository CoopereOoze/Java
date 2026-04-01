package ex_1;
public class NumberClassifier {

    public static String classify(int number) {
        if (number < 0) {
            return "отрицательное";
        } else if (number == 0) {
            return "ноль";
        } else if (number <= 9) {
            return "однозначное";
        } else if (number <= 99) {
            return "двузначное";
        } else if (number <= 999) {
            return "трёхзначное";
        } else {
            return "большое";
        }
    }

    public static void main(String[] args) {
        int[] testNumbers = {-5, 0, 7, 42, 100, 1000, -999};

        for (int num : testNumbers) {
            System.out.println(num + " -> " + classify(num));
        }
    }
}