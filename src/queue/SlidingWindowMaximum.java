package queue;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.Scanner;

public class SlidingWindowMaximum {
    public static int[] maxSlidingWindow(int[] nums, int k) {
        if (nums == null || nums.length == 0 || k <= 0 || k > nums.length) {
            return new int[0];
        }

        int n = nums.length;
        int[] result = new int[n - k + 1];
        Deque<Integer> deque = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            while (!deque.isEmpty() && deque.peekFirst() <= i - k) {
                deque.pollFirst();
            }

            while (!deque.isEmpty() && nums[deque.peekLast()] <= nums[i]) {
                deque.pollLast();
            }

            deque.offerLast(i);

            if (i >= k - 1) {
                result[i - k + 1] = nums[deque.peekFirst()];
            }
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = scanner.hasNextInt() ? scanner.nextInt() : 0;

        int[] nums;
        int k;
        if (n > 0) {
            nums = new int[n];
            System.out.println("Enter array elements:");
            for (int i = 0; i < n; i++) {
                nums[i] = scanner.nextInt();
            }
            System.out.print("Enter window size k: ");
            k = scanner.nextInt();
        } else {
            nums = new int[]{1, 3, -1, -3, 5, 3, 6, 7};
            k = 3;
        }

        int[] maxValues = maxSlidingWindow(nums, k);
        System.out.println("Input array: " + Arrays.toString(nums));
        System.out.println("Window size: " + k);
        if (maxValues.length == 0) {
            System.out.println("Invalid window size or empty array.");
        } else {
            System.out.println("Sliding window maximums: " + Arrays.toString(maxValues));
        }
    }
}
