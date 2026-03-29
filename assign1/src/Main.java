import java.util.*;

public class Main {

    public static int findMin(int[] arr) {
        int min = arr[0];
        for (int num : arr) {
            if (num < min) {
                min = num;
            }
        }
        return min;
    }

    public static double findAverage(int[] arr) {
        int sum = 0;
        for (int num : arr) {
            sum += num;
        }
        return (double) sum / arr.length;
    }

    public static boolean isPrime(int n) {
        if (n < 2) return false;

        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }

        return true;
    }

    public static int factorial(int n) {
        if (n == 0 || n == 1)
            return 1;

        return n * factorial(n - 1);
    }

    public static int fibonacci(int n) {
        if (n == 0)
            return 0;

        if (n == 1)
            return 1;

        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static int power(int a, int n) {
        if (n == 0)
            return 1;

        return a * power(a, n - 1);
    }

    public static void permutations(String str, String result) {
        if (str.length() == 0) {
            System.out.println(result);
            return;
        }

        for (int i = 0; i < str.length(); i++) {
            char current = str.charAt(i);
            String remaining = str.substring(0, i) + str.substring(i + 1);
            permutations(remaining, result + current);
        }
    }

    public static boolean isDigits(String s) {
        for (char c : s.toCharArray()) {
            if (!Character.isDigit(c))
                return false;
        }
        return true;
    }

    public static int binomial(int n, int k) {
        if (k == 0 || k == n)
            return 1;

        return binomial(n - 1, k - 1) + binomial(n - 1, k);
    }

    public static int gcd(int a, int b) {
        if (b == 0)
            return a;

        return gcd(b, a % b);
    }


    public static void main(String[] args) {

        int[] arr = {10, 1, 32, 3, 45};

        System.out.println("Min: " + findMin(arr));
        System.out.println("Average: " + findAverage(arr));

        int n = 7;
        System.out.println(n + (isPrime(n) ? " Prime" : " Composite"));

        System.out.println("Factorial 5: " + factorial(5));

        System.out.println("Fibonacci 5: " + fibonacci(5));

        System.out.println("2^10: " + power(2, 10));

        System.out.println("Permutations of IOX:");
        permutations("IOX", "");

        String s = "123456";
        System.out.println(isDigits(s) ? "Yes" : "No");

        System.out.println("C(7,3): " + binomial(7,3));

        System.out.println("GCD(32,48): " + gcd(32,48));
    }
}