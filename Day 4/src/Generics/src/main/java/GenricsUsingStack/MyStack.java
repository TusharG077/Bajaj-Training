package GenricsUsingStack;

import java.util.ArrayList;

public class MyStack<T> {
    private ArrayList<T> stack;
    private int top;
    private int capacity;

    public MyStack(int size) {
        capacity = size;
        stack = new ArrayList<>(capacity);
        top = -1;
    }

    public void push(T value){
        if(top== capacity-1){
            System.out.println("Stack overflow");
            return;
        }
        stack.add(value);
        top++;
        System.out.println(value+" pushed to the stack");
    }

    public T pop() {
        if (top == -1) {
            System.out.println("Stack Underflow");
            return null;
        }
        T value = stack.remove(top);
        top--;
        return value;
    }

    public T peek() {
        if (top == -1) {
            System.out.println("Stack is empty");
            return null;
        }
        return stack.get(top);
    }


    public void display() {
        if (top == -1) {
            System.out.println("Stack is empty");
            return;
        }
        System.out.println("Stack elements:");
        for (int i = top; i >= 0; i--) {
            System.out.println(stack.get(i));
        }
    }
}

class Mystacks {
    public static void main(String[] args) {
        MyStack<Integer> stack1 = new MyStack<>(5);
        stack1.push(10);
        stack1.push(20);
        stack1.push(30);

        stack1.display();
        System.out.println("Popped: " + stack1.pop());
        System.out.println("Top: " + stack1.peek());

    }
}
