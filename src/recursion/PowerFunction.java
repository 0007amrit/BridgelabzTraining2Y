package recursion;

import java.util.Scanner;

public class PowerFunction {
    public static double powerNaive(double x, int n) {
        if (n == 0) {
            return 1;
        }
        if (n < 0) {
            return 1.0 / powerNaive(x, -n);
        }
        return x * powerNaive(x, n - 1);
    }

    public static double powerOptimized(double x, int n) {
        if (n == 0) {
            return 1;
        }
        if (n < 0) {
            return 1.0 / powerOptimized(x, -n);
        }
        if (n % 2 == 0) {
            double half = powerOptimized(x, n / 2);
            return half * half;
        } else {
            return x * powerOptimized(x, n - 1);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter base (x): ");
        double x = scanner.nextDouble();
        System.out.print("Enter exponent (n): ");
        int n = scanner.nextInt();

        double naiveResult = powerNaive(x, n);
        double optimizedResult = powerOptimized(x, n);

        System.out.println("Naive approach: " + x + "^" + n + " = " + naiveResult);
        System.out.println("Optimized approach: " + x + "^" + n + " = " + optimizedResult);
    }
}
