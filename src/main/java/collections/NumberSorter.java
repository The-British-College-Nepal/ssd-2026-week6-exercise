
package collections;

import java.util.Stack;

public class NumberSorter {

    public void sort(int[] numbers, boolean ascending) {

        Stack<Integer> stack1 = new Stack<>();
        Stack<Integer> stack2 = new Stack<>();

        for (int number : numbers) {
            stack1.push(number);
        }

        while (!stack1.isEmpty()) {

            int current = stack1.pop();

            while (!stack2.isEmpty() &&
                    (ascending
                            ? stack2.peek() < current
                            : stack2.peek() > current)) {

                stack1.push(stack2.pop());
            }

            stack2.push(current);
        }

        System.out.print("Sorted:");

        while (!stack2.isEmpty()) {
            System.out.print(" " + stack2.pop());
        }

        System.out.println();
    }
}
