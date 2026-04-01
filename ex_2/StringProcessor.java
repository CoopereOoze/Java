package ex_2;

public class StringProcessor {

    public static int countVowels(String text) {
        String vowels = "аеёиоуыэюяaeiouyАЕЁИОУЫЭЮЯAEIOUY";
        int count = 0;

        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (vowels.indexOf(c) != -1) {
                count++;
            }
        }
        return count;
    }

    public static boolean isPalindrome(String text) {
        String clean = text.toLowerCase().replaceAll("[^а-яa-z0-9]", "");

        int left = 0;
        int right = clean.length() - 1;

        while (left < right) {
            if (clean.charAt(left) != clean.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    public static String reverse(String text) {
        char[] chars = text.toCharArray();
        int left = 0;
        int right = chars.length - 1;

        while (left < right) {
            char temp = chars[left];
            chars[left] = chars[right];
            chars[right] = temp;
            left++;
            right--;
        }
        return new String(chars);
    }

    public static String findLongestWord(String sentence) {
        String[] words = sentence.split("[\\s,.!?;:()-]+");
        String longest = "";

        for (String word : words) {
            if (word.length() > longest.length()) {
                longest = word;
            }
        }
        return longest;
    }

    public static void main(String[] args) {
        String[] tests = {
                "Привет, Java-разработчик!",
                "топот",
                "Madam",
                "hello",
                "А роза упала на лапу Азора",
                "The quick brown fox jumps over the lazy dog"
        };

        System.out.println("Подсчёт гласных");
        for (String test : tests) {
            System.out.printf("\"%s\" -> %d гласных%n", test, countVowels(test));
        }

        System.out.println("\nПроверка на палиндром");
        for (String test : tests) {
            System.out.printf("\"%s\" -> %s%n", test, isPalindrome(test) ? "палиндром" : "не палиндром");
        }

        System.out.println("\nРеверс строки");
        for (String test : tests) {
            System.out.printf("\"%s\" -> \"%s\"%n", test, reverse(test));
        }

        System.out.println("\nСамое длинное слово");
        for (String test : tests) {
            System.out.printf("\"%s\" -> \"%s\"%n", test, findLongestWord(test));
        }
    }
}
