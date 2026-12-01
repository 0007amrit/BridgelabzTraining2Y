package stack;

import java.util.Arrays;
import java.util.Scanner;
import java.util.Stack;

public class StockSpanProblem {
    public static int[] calculateStockSpan(int[] prices) {
        if (prices == null || prices.length == 0) {
            return new int[0];
        }

        int n = prices.length;
        int[] spans = new int[n];
        Stack<Integer> indexStack = new Stack<>();

        for (int i = 0; i < n; i++) {
            while (!indexStack.isEmpty() && prices[indexStack.peek()] <= prices[i]) {
                indexStack.pop();
            }
            spans[i] = indexStack.isEmpty() ? (i + 1) : (i - indexStack.peek());
            indexStack.push(i);
        }

        return spans;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter number of days: ");
        int n = scanner.hasNextInt() ? scanner.nextInt() : 0;

        int[] prices;
        if (n > 0) {
            prices = new int[n];
            System.out.println("Enter stock prices:");
            for (int i = 0; i < n; i++) {
                prices[i] = scanner.nextInt();
            }
        } else {
            prices = new int[]{100, 80, 60, 70, 60, 75, 85};
        }

        int[] spans = calculateStockSpan(prices);
        System.out.println("Prices: " + Arrays.toString(prices));
        System.out.println("Spans:  " + Arrays.toString(spans));
    }
}
