
import java.util.*;

class MinStack {

    Stack<Integer> s;
    Stack<Integer> minStack;

    public MinStack() {
        s = new Stack<>();
        minStack = new Stack<>();
    }

    public void push(int value) {

        s.push(value);

        if (minStack.isEmpty() || value <= minStack.peek()) {
            minStack.push(value);
        }
    }

    public void pop() {

        if (s.isEmpty()) {
            return;
        }

        int removed = s.pop();

        if (removed == minStack.peek()) {
            minStack.pop();
        }
    }

    public int top() {

        if (s.isEmpty()) {
            return -1;
        }

        return s.peek();
    }

    public int getMin() {

        if (minStack.isEmpty()) {
            return -1;
        }

        return minStack.peek();
    }
}
