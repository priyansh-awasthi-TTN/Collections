import java.util.Stack;

class SpecialStackExample {

    private Stack<Integer> mainStack;
    private Stack<Integer> minStack;
    private int capacity;

    public SpecialStackExample (int capacity) {
        this.capacity = capacity;
        mainStack = new Stack<>();
        minStack = new Stack<>();
    }

    // Push operation
    public void push(int x) {
        if (isFull()) {
            throw new RuntimeException("Stack Overflow");
        }

        mainStack.push(x);

        if (minStack.isEmpty() || x <= minStack.peek()) {
            minStack.push(x);
        } else {
            minStack.push(minStack.peek());
        }
    }

    // Pop operation
    public int pop() {
        if (isEmpty()) {
            throw new RuntimeException("Stack Underflow");
        }

        minStack.pop();
        return mainStack.pop();
    }

    // Get minimum element in O(1)
    public int getMin() {
        if (isEmpty()) {
            throw new RuntimeException("Stack is empty");
        }
        return minStack.peek();
    }

    public boolean isEmpty() {
        return mainStack.isEmpty();
    }

    public boolean isFull() {
        return mainStack.size() == capacity;
    }
}

public class SpecialStack {
    public static void main(String[] args) {

        SpecialStackExample stack = new SpecialStackExample(5);

        stack.push(10);
        stack.push(20);
        stack.push(5);
        stack.push(15);

        System.out.println(stack.getMin());
        stack.pop();
        System.out.println(stack.getMin());
        stack.pop();
        System.out.println(stack.getMin());
    }
}
