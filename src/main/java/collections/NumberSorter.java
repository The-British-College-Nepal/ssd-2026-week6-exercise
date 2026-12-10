
package collections;

import java.util.Stack;

/**
 * A simple number sorter based on two stacks.
 */
public class NumberSorter {

    public void sort(int[] numbers, boolean ascending) {

        // Create two stacks
        Stack<Integer> srcStack = new Stack<>();
        Stack<Integer> destStack = new Stack<>();

        // Push all numbers into the source stack
        for (int number : numbers) {
            srcStack.push(number);
        }

        // Sort using two stacks
        while (!srcStack.isEmpty()) {

            int next = srcStack.pop();

            while (!destStack.isEmpty()
                    && ((ascending && destStack.peek() > next)
                    || (!ascending && destStack.peek() < next))) {

                int temp = destStack.pop();
                srcStack.push(temp);
            }

            destStack.push(next);
        }

        // Print sorted numbers
        System.out.print("Sorted: ");

        boolean first = true;

        for (int number : destStack) {
            if (!first) {
                System.out.print(" ");
            }

            System.out.print(number);
            first = false;
        }

        System.out.println();
    }
}
