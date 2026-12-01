package stack;

import java.util.Scanner;
import java.util.Stack;

public class QueueUsingStacks {
    private Stack<Integer> enqueueStack;
    private Stack<Integer> dequeueStack;

    public QueueUsingStacks() {
        enqueueStack = new Stack<>();
        dequeueStack = new Stack<>();
    }

    public void enqueue(int value) {
        enqueueStack.push(value);
    }

    private void transferIfNeeded() {
        if (dequeueStack.isEmpty()) {
            while (!enqueueStack.isEmpty()) {
                dequeueStack.push(enqueueStack.pop());
            }
        }
    }

    public int dequeue() {
        if (isEmpty()) {
            throw new IllegalStateException("Queue underflow: cannot dequeue from an empty queue.");
        }
        transferIfNeeded();
        return dequeueStack.pop();
    }

    public int peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Queue is empty: cannot peek.");
        }
        transferIfNeeded();
        return dequeueStack.peek();
    }

    public boolean isEmpty() {
        return enqueueStack.isEmpty() && dequeueStack.isEmpty();
    }

    public int size() {
        return enqueueStack.size() + dequeueStack.size();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        QueueUsingStacks queue = new QueueUsingStacks();

        System.out.print("Enter number of elements to enqueue: ");
        int count = scanner.hasNextInt() ? scanner.nextInt() : 0;

        if (count > 0) {
            System.out.println("Enter " + count + " elements:");
            for (int i = 0; i < count; i++) {
                queue.enqueue(scanner.nextInt());
            }
        } else {
            queue.enqueue(10);
            queue.enqueue(20);
            queue.enqueue(30);
        }

        System.out.println("Front element (peek): " + queue.peek());
        System.out.print("Dequeued order: ");
        while (!queue.isEmpty()) {
            System.out.print(queue.dequeue() + " ");
        }
        System.out.println();
    }
}
