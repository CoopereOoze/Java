package ex_2;

public class Fibonacci {

    public static int fibIterative(int n) {
        if (n <= 1) return n;

        int prev = 0;
        int curr = 1;
        int i = 2;

        while (i <= n) {
            int next = prev + curr;
            prev = curr;
            curr = next;
            i++;
        }
        return curr;
    }

    public static int fibFor(int n) {
        if (n <= 1) return n;

        int prev = 0;
        int curr = 1;

        for (int i = 2; i <= n; i++) {
            int next = prev + curr;
            prev = curr;
            curr = next;
        }
        return curr;
    }

    public static void main(String[] args) {
        System.out.println("Числа Фибоначчи F(0)..F(15):");
        for (int i = 0; i <= 15; i++) {
            System.out.printf("F(%2d) = %d%n", i, fibFor(i));
        }

        System.out.println("\nПоиск первого числа Фибоначчи > 1000:");
        int n = 0;
        while (true) {
            int fib = fibIterative(n);
            if (fib > 1000) {
                System.out.printf("F(%d) = %d%n", n, fib);
                break;
            }
            n++;
        }
    }
}