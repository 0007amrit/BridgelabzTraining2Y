package stack;

import java.util.Scanner;
import java.util.Stack;

public class SortStackUsingRecursion {
    public static void insertInSortedOrder(Stack<Integer> stack, int element) {
        if (stack.isEmpty() || stack.peek() <= element) {
            stack.push(element);
            return;
        }
        int top = stack.pop();
        insertInSortedOrder(stack, element);
        stack.push(top);
    }

    public static void sortStack(Stack<Integer> stack) {
        if (stack == null || stack.isEmpty()) {
            return;
        }
        int top = stack.pop();
        sortStack(stack);
        insertInSortedOrder(stack, top);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Stack<Integer> stack = new Stack<>();

        System.out.print("Enter number of elements in stack: ");
        int n = scanner.hasNextInt() ? scanner.nextInt() : 0;

        if (n > 0) {
            System.out.println("Enter " + n + " elements (bottom to top):");
            for (int i = 0; i < n; i++) {
                stack.push(scanner.nextInt());
            }
        } else {
            stack.push(30);
            stack.push(-5);
            stack.push(18);
            stack.push(14);
            stack.push(-3);
        }

        System.out.println("Original stack: " + stack);
        sortStack(stack);
        System.out.println("Sorted stack (ascending): " + stack);
    }
}
